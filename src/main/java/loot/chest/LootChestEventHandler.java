package whatdidyouexpect.handler;

import whatdidyouexpect.WhatDidYouExpect;
import whatdidyouexpect.RolledChestState;
import whatdidyouexpect.loot.DimensionLootRegistry;
import whatdidyouexpect.particle.ParticleSpawner;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Optional;

public class LootChestEventHandler {

    public static void register() {
        UseBlockCallback.EVENT.register(LootChestEventHandler::onBlockUse);
        WhatDidYouExpect.LOGGER.info("[WhatDidYouExpect] UseBlockCallback registered.");
    }

    private static ActionResult onBlockUse(PlayerEntity player, World world, Hand hand, BlockHitResult hit) {

        if (world.isClient()) return ActionResult.PASS;

        BlockPos pos = hit.getBlockPos();
        BlockEntity blockEntity = world.getBlockEntity(pos);

        if (!(blockEntity instanceof ChestBlockEntity chest)) return ActionResult.PASS;

        ServerWorld serverWorld = (ServerWorld) world;

        // Build a unique key: dimension + coordinates
        String chestKey = world.getRegistryKey().getValue().toString()
            + "@" + pos.getX() + "," + pos.getY() + "," + pos.getZ();

        // Load persistent state and check if already rolled
        RolledChestState state = RolledChestState.get(serverWorld);
        if (state.hasBeenRolled(chestKey)) return ActionResult.PASS;

        // Mark immediately to prevent race conditions
        state.markRolled(chestKey);

        float roll = WhatDidYouExpect.RANDOM.nextFloat();

        if (roll <= WhatDidYouExpect.OP_CHEST_CHANCE) {
            // ── OP chest ──────────────────────────────────────────────
            WhatDidYouExpect.LOGGER.info("[WhatDidYouExpect] OP chest triggered at {} | roll={}", pos, String.format("%.4f", roll));

            ParticleSpawner.spawnOPParticles(serverWorld, pos);
            serverWorld.playSound(null, pos, SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, SoundCategory.PLAYERS, 1.0f, 1.0f);
            DimensionLootRegistry.injectOPLoot(serverWorld, chest);

            MinecraftServer server = player.getServer();
            if (server != null) {
                server.getPlayerManager().broadcast(
                    Text.literal("✦ " + player.getName().getString() + " has opened a lucky chest!"),
                    false
                );
            }

        } else if (roll <= WhatDidYouExpect.OP_CHEST_CHANCE + WhatDidYouExpect.UNLUCKY_CHEST_CHANCE) {
            // ── Unlucky chest ─────────────────────────────────────────
            WhatDidYouExpect.LOGGER.info("[WhatDidYouExpect] Unlucky chest triggered at {} | roll={}", pos, String.format("%.4f", roll));

            DimensionLootRegistry.injectUnluckyLoot(chest);

            ParticleSpawner.spawnUnluckyParticles(serverWorld, pos);
            serverWorld.playSound(null, pos, SoundEvents.ENTITY_VILLAGER_NO, SoundCategory.PLAYERS, 1.0f, 1.0f);

            MinecraftServer server = player.getServer();
            if (server != null) {
                server.getPlayerManager().broadcast(
                    Text.literal("☠ " + player.getName().getString() + " opened a chest and found... survival scraps."),
                    false
                );
            }

        } else if (roll <= WhatDidYouExpect.OP_CHEST_CHANCE + WhatDidYouExpect.UNLUCKY_CHEST_CHANCE + WhatDidYouExpect.VERY_UNLUCKY_CHANCE) {
            // ── Very unlucky chest (dirt + skeletons) ─────────────────
            WhatDidYouExpect.LOGGER.info("[WhatDidYouExpect] Very unlucky chest triggered at {} | roll={}", pos, String.format("%.4f", roll));

            // Fill with dirt
            for (int i = 0; i < chest.size(); i++) {
                chest.setStack(i, new ItemStack(Items.DIRT, 1));
            }

            // Spawn 1–4 skeletons with Prot 4 helmets near the chest
            int mobCount = 1 + WhatDidYouExpect.RANDOM.nextInt(4);
            for (int i = 0; i < mobCount; i++) {
                SkeletonEntity skeleton = EntityType.SKELETON.create(serverWorld, SpawnReason.MOB_SUMMONED);
                if (skeleton != null) {
                    double offsetX = (WhatDidYouExpect.RANDOM.nextDouble() * 2.0) - 1.0;
                    double offsetZ = (WhatDidYouExpect.RANDOM.nextDouble() * 2.0) - 1.0;
                    skeleton.refreshPositionAndAngles(
                        pos.getX() + 0.5 + offsetX,
                        pos.getY() + 1,
                        pos.getZ() + 0.5 + offsetZ,
                        WhatDidYouExpect.RANDOM.nextFloat() * 360f,
                        0f
                    );

                    // Build Prot 4 iron helmet
                    ItemStack helmet = new ItemStack(Items.IRON_HELMET);
                    Optional<RegistryEntry.Reference<Enchantment>> prot = serverWorld
                        .getRegistryManager()
                        .getOrThrow(RegistryKeys.ENCHANTMENT)
                        .getOptional(Enchantments.PROTECTION);
                    prot.ifPresent(entry -> {
                        ItemEnchantmentsComponent.Builder builder =
                            new ItemEnchantmentsComponent.Builder(ItemEnchantmentsComponent.DEFAULT);
                        builder.add(entry, 4);
                        helmet.set(DataComponentTypes.ENCHANTMENTS, builder.build());
                    });

                    skeleton.equipStack(EquipmentSlot.HEAD, helmet);
                    skeleton.setTarget(player);
                    serverWorld.spawnEntity(skeleton);

                    WhatDidYouExpect.LOGGER.info("[WhatDidYouExpect] Spawned skeleton {} of {} at offset ({}, {})",
                        i + 1, mobCount,
                        String.format("%.2f", offsetX),
                        String.format("%.2f", offsetZ));
                }
            }

            ParticleSpawner.spawnUnluckyParticles(serverWorld, pos);
            serverWorld.playSound(null, pos, SoundEvents.ENTITY_SKELETON_AMBIENT, SoundCategory.HOSTILE, 1.0f, 1.0f);

            MinecraftServer server = player.getServer();
            if (server != null) {
                server.getPlayerManager().broadcast(
                    Text.literal("💀 " + player.getName().getString() + " disturbed a cursed chest... good luck."),
                    false
                );
            }
        }

        return ActionResult.PASS;
    }
}