package whatdidyouexpect.loot;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import whatdidyouexpect.WhatDidYouExpect;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;

public class OPLootTable {

    private static final int MAX_STACK = 4;

    private static int rand(int min, int max) {
        return min + WhatDidYouExpect.RANDOM.nextInt((max - min) + 1);
    }

    private static int cap(int amount) {
        return Math.min(amount, MAX_STACK);
    }

    // =========================================================
    // TIER 1 — OVERWORLD (Iron tier)
    // =========================================================
    public static List<ItemStack> getOverworldLoot(ServerWorld world) {
        List<ItemStack> pool = new ArrayList<>();

        pool.add(new ItemStack(Items.IRON_INGOT,        cap(rand(2, 4))));
        pool.add(new ItemStack(Items.IRON_NUGGET,       cap(rand(2, 4))));
        pool.add(new ItemStack(Items.COAL,              cap(rand(2, 4))));
        pool.add(new ItemStack(Items.FLINT,             cap(rand(2, 4))));

        ItemStack ironSword = new ItemStack(Items.IRON_SWORD);
        enchant(world, ironSword, Enchantments.SHARPNESS,  rand(1, 3));
        enchant(world, ironSword, Enchantments.UNBREAKING, rand(1, 2));
        pool.add(ironSword);

        ItemStack ironPickaxe = new ItemStack(Items.IRON_PICKAXE);
        enchant(world, ironPickaxe, Enchantments.EFFICIENCY, rand(1, 3));
        enchant(world, ironPickaxe, Enchantments.UNBREAKING, rand(1, 2));
        pool.add(ironPickaxe);

        ItemStack ironAxe = new ItemStack(Items.IRON_AXE);
        enchant(world, ironAxe, Enchantments.SHARPNESS,  rand(1, 3));
        enchant(world, ironAxe, Enchantments.EFFICIENCY, rand(1, 2));
        pool.add(ironAxe);

        ItemStack ironHelmet = new ItemStack(Items.IRON_HELMET);
        enchant(world, ironHelmet, Enchantments.PROTECTION, rand(1, 3));
        enchant(world, ironHelmet, Enchantments.UNBREAKING, rand(1, 2));
        pool.add(ironHelmet);

        ItemStack ironChestplate = new ItemStack(Items.IRON_CHESTPLATE);
        enchant(world, ironChestplate, Enchantments.PROTECTION, rand(1, 3));
        enchant(world, ironChestplate, Enchantments.UNBREAKING, rand(1, 2));
        pool.add(ironChestplate);

        ItemStack ironLeggings = new ItemStack(Items.IRON_LEGGINGS);
        enchant(world, ironLeggings, Enchantments.PROTECTION, rand(1, 3));
        enchant(world, ironLeggings, Enchantments.UNBREAKING, rand(1, 2));
        pool.add(ironLeggings);

        ItemStack ironBoots = new ItemStack(Items.IRON_BOOTS);
        enchant(world, ironBoots, Enchantments.PROTECTION,      rand(1, 3));
        enchant(world, ironBoots, Enchantments.FEATHER_FALLING, rand(1, 2));
        pool.add(ironBoots);

        ItemStack shield = new ItemStack(Items.SHIELD);
        enchant(world, shield, Enchantments.UNBREAKING, rand(1, 2));
        pool.add(shield);

        pool.add(enchantedBook(world, Enchantments.UNBREAKING,      rand(1, 2)));
        pool.add(enchantedBook(world, Enchantments.EFFICIENCY,      rand(1, 3)));
        pool.add(enchantedBook(world, Enchantments.PROTECTION,      rand(1, 3)));
        pool.add(enchantedBook(world, Enchantments.SHARPNESS,       rand(1, 3)));
        pool.add(enchantedBook(world, Enchantments.FEATHER_FALLING, rand(1, 3)));

        pool.add(new ItemStack(Items.BREAD,   cap(rand(2, 4))));
        pool.add(new ItemStack(Items.ARROW,   cap(rand(2, 4))));
        pool.add(new ItemStack(Items.TORCH,   cap(rand(2, 4))));
        pool.add(new ItemStack(Items.SADDLE));
        pool.add(new ItemStack(Items.BUCKET));

        return pool;
    }

    // =========================================================
    // TIER 2 — NETHER (Diamond tier)
    // =========================================================
    public static List<ItemStack> getNetherLoot(ServerWorld world) {
        List<ItemStack> pool = new ArrayList<>();

        pool.add(new ItemStack(Items.DIAMOND,       cap(rand(2, 4))));
        pool.add(new ItemStack(Items.DIAMOND_BLOCK, cap(rand(1, 2))));
        pool.add(new ItemStack(Items.LAPIS_LAZULI,  cap(rand(2, 4))));
        pool.add(new ItemStack(Items.EMERALD,       cap(rand(2, 4))));

        ItemStack diamondSword = new ItemStack(Items.DIAMOND_SWORD);
        enchant(world, diamondSword, Enchantments.SHARPNESS,   rand(3, 5));
        enchant(world, diamondSword, Enchantments.LOOTING,     rand(2, 3));
        enchant(world, diamondSword, Enchantments.FIRE_ASPECT, rand(1, 2));
        enchant(world, diamondSword, Enchantments.UNBREAKING,  rand(2, 3));
        pool.add(diamondSword);

        ItemStack diamondPickaxe = new ItemStack(Items.DIAMOND_PICKAXE);
        enchant(world, diamondPickaxe, Enchantments.EFFICIENCY, rand(3, 5));
        enchant(world, diamondPickaxe, Enchantments.FORTUNE,    rand(2, 3));
        enchant(world, diamondPickaxe, Enchantments.UNBREAKING, rand(2, 3));
        pool.add(diamondPickaxe);

        ItemStack diamondAxe = new ItemStack(Items.DIAMOND_AXE);
        enchant(world, diamondAxe, Enchantments.SHARPNESS,  rand(3, 5));
        enchant(world, diamondAxe, Enchantments.EFFICIENCY, rand(3, 4));
        enchant(world, diamondAxe, Enchantments.UNBREAKING, rand(2, 3));
        pool.add(diamondAxe);

        ItemStack diamondHelmet = new ItemStack(Items.DIAMOND_HELMET);
        enchant(world, diamondHelmet, Enchantments.PROTECTION,  rand(3, 4));
        enchant(world, diamondHelmet, Enchantments.RESPIRATION, rand(2, 3));
        enchant(world, diamondHelmet, Enchantments.UNBREAKING,  rand(2, 3));
        pool.add(diamondHelmet);

        ItemStack diamondChestplate = new ItemStack(Items.DIAMOND_CHESTPLATE);
        enchant(world, diamondChestplate, Enchantments.PROTECTION, rand(3, 4));
        enchant(world, diamondChestplate, Enchantments.UNBREAKING, rand(2, 3));
        enchant(world, diamondChestplate, Enchantments.MENDING,    1);
        pool.add(diamondChestplate);

        ItemStack diamondLeggings = new ItemStack(Items.DIAMOND_LEGGINGS);
        enchant(world, diamondLeggings, Enchantments.PROTECTION,  rand(3, 4));
        enchant(world, diamondLeggings, Enchantments.SWIFT_SNEAK, rand(2, 3));
        enchant(world, diamondLeggings, Enchantments.UNBREAKING,  rand(2, 3));
        pool.add(diamondLeggings);

        ItemStack diamondBoots = new ItemStack(Items.DIAMOND_BOOTS);
        enchant(world, diamondBoots, Enchantments.PROTECTION,      rand(3, 4));
        enchant(world, diamondBoots, Enchantments.FEATHER_FALLING, rand(3, 4));
        enchant(world, diamondBoots, Enchantments.DEPTH_STRIDER,   rand(2, 3));
        enchant(world, diamondBoots, Enchantments.UNBREAKING,      rand(2, 3));
        pool.add(diamondBoots);

        ItemStack crossbow = new ItemStack(Items.CROSSBOW);
        enchant(world, crossbow, Enchantments.QUICK_CHARGE, 3);
        enchant(world, crossbow, Enchantments.MULTISHOT,    1);
        enchant(world, crossbow, Enchantments.UNBREAKING,   3);
        pool.add(crossbow);

        pool.add(enchantedBook(world, Enchantments.MENDING,          1));
        pool.add(enchantedBook(world, Enchantments.SILK_TOUCH,       1));
        pool.add(enchantedBook(world, Enchantments.FORTUNE,          rand(2, 3)));
        pool.add(enchantedBook(world, Enchantments.PROTECTION,       rand(3, 4)));
        pool.add(enchantedBook(world, Enchantments.SHARPNESS,        rand(3, 4)));
        pool.add(enchantedBook(world, Enchantments.SWIFT_SNEAK,      3));
        pool.add(enchantedBook(world, Enchantments.SOUL_SPEED,       3));
        pool.add(enchantedBook(world, Enchantments.BLAST_PROTECTION, rand(3, 4)));

        pool.add(new ItemStack(Items.GOLDEN_APPLE,      cap(rand(1, 4))));
        pool.add(new ItemStack(Items.ENDER_PEARL,       cap(rand(2, 4))));
        pool.add(new ItemStack(Items.EXPERIENCE_BOTTLE, cap(rand(2, 4))));

        return pool;
    }

    // =========================================================
    // TIER 3 — END (Netherite tier)
    // =========================================================
    public static List<ItemStack> getEndLoot(ServerWorld world) {
        List<ItemStack> pool = new ArrayList<>();

        pool.add(new ItemStack(Items.NETHERITE_INGOT,  cap(rand(2, 4))));
        pool.add(new ItemStack(Items.NETHERITE_SCRAP,  cap(rand(2, 4))));
        pool.add(new ItemStack(Items.ANCIENT_DEBRIS,   cap(rand(1, 3))));
        pool.add(new ItemStack(Items.NETHER_STAR));
        pool.add(new ItemStack(Items.BEACON));
        pool.add(new ItemStack(Items.ELYTRA));
        pool.add(new ItemStack(Items.TOTEM_OF_UNDYING, cap(rand(1, 2))));
        pool.add(new ItemStack(Items.SHULKER_SHELL,    cap(rand(2, 4))));
        pool.add(new ItemStack(Items.DRAGON_BREATH,    cap(rand(2, 4))));
        pool.add(new ItemStack(Items.END_CRYSTAL,      cap(rand(1, 4))));

        ItemStack netheriteSword = new ItemStack(Items.NETHERITE_SWORD);
        enchant(world, netheriteSword, Enchantments.SHARPNESS,   5);
        enchant(world, netheriteSword, Enchantments.LOOTING,     3);
        enchant(world, netheriteSword, Enchantments.FIRE_ASPECT, 2);
        enchant(world, netheriteSword, Enchantments.UNBREAKING,  3);
        enchant(world, netheriteSword, Enchantments.MENDING,     1);
        pool.add(netheriteSword);

        ItemStack netheritePick = new ItemStack(Items.NETHERITE_PICKAXE);
        enchant(world, netheritePick, Enchantments.EFFICIENCY, 5);
        enchant(world, netheritePick, Enchantments.FORTUNE,    3);
        enchant(world, netheritePick, Enchantments.UNBREAKING, 3);
        enchant(world, netheritePick, Enchantments.MENDING,    1);
        pool.add(netheritePick);

        ItemStack netheriteAxe = new ItemStack(Items.NETHERITE_AXE);
        enchant(world, netheriteAxe, Enchantments.SHARPNESS,  5);
        enchant(world, netheriteAxe, Enchantments.EFFICIENCY, 5);
        enchant(world, netheriteAxe, Enchantments.UNBREAKING, 3);
        enchant(world, netheriteAxe, Enchantments.MENDING,    1);
        pool.add(netheriteAxe);

        ItemStack netheriteHelmet = new ItemStack(Items.NETHERITE_HELMET);
        enchant(world, netheriteHelmet, Enchantments.PROTECTION,  4);
        enchant(world, netheriteHelmet, Enchantments.RESPIRATION, 3);
        enchant(world, netheriteHelmet, Enchantments.UNBREAKING,  3);
        enchant(world, netheriteHelmet, Enchantments.MENDING,     1);
        pool.add(netheriteHelmet);

        ItemStack netheriteChestplate = new ItemStack(Items.NETHERITE_CHESTPLATE);
        enchant(world, netheriteChestplate, Enchantments.PROTECTION, 4);
        enchant(world, netheriteChestplate, Enchantments.UNBREAKING, 3);
        enchant(world, netheriteChestplate, Enchantments.MENDING,    1);
        enchant(world, netheriteChestplate, Enchantments.THORNS,     3);
        pool.add(netheriteChestplate);

        ItemStack netheriteLeggings = new ItemStack(Items.NETHERITE_LEGGINGS);
        enchant(world, netheriteLeggings, Enchantments.PROTECTION,  4);
        enchant(world, netheriteLeggings, Enchantments.SWIFT_SNEAK, 3);
        enchant(world, netheriteLeggings, Enchantments.UNBREAKING,  3);
        enchant(world, netheriteLeggings, Enchantments.MENDING,     1);
        pool.add(netheriteLeggings);

        ItemStack netheriteBoots = new ItemStack(Items.NETHERITE_BOOTS);
        enchant(world, netheriteBoots, Enchantments.FEATHER_FALLING, 4);
        enchant(world, netheriteBoots, Enchantments.PROTECTION,      4);
        enchant(world, netheriteBoots, Enchantments.DEPTH_STRIDER,   3);
        enchant(world, netheriteBoots, Enchantments.SOUL_SPEED,      3);
        enchant(world, netheriteBoots, Enchantments.MENDING,         1);
        pool.add(netheriteBoots);

        ItemStack trident = new ItemStack(Items.TRIDENT);
        enchant(world, trident, Enchantments.CHANNELING, 1);
        enchant(world, trident, Enchantments.LOYALTY,    3);
        enchant(world, trident, Enchantments.UNBREAKING, 3);
        enchant(world, trident, Enchantments.MENDING,    1);
        pool.add(trident);

        pool.add(enchantedBook(world, Enchantments.MENDING,     1));
        pool.add(enchantedBook(world, Enchantments.SHARPNESS,   5));
        pool.add(enchantedBook(world, Enchantments.PROTECTION,  4));
        pool.add(enchantedBook(world, Enchantments.EFFICIENCY,  5));
        pool.add(enchantedBook(world, Enchantments.FORTUNE,     3));
        pool.add(enchantedBook(world, Enchantments.SILK_TOUCH,  1));
        pool.add(enchantedBook(world, Enchantments.CHANNELING,  1));
        pool.add(enchantedBook(world, Enchantments.RIPTIDE,     3));
        pool.add(enchantedBook(world, Enchantments.LOYALTY,     3));

        return pool;
    }

    // =========================================================
    // HELPERS
    // =========================================================

    private static Optional<RegistryEntry.Reference<Enchantment>> resolveEnchantment(
            ServerWorld world, RegistryKey<Enchantment> key) {
        return world.getRegistryManager()
                .getOrThrow(RegistryKeys.ENCHANTMENT)
                .getOptional(key);
    }

    private static void enchant(ServerWorld world, ItemStack stack, RegistryKey<Enchantment> key, int level) {
        resolveEnchantment(world, key).ifPresentOrElse(entry -> {
            ItemEnchantmentsComponent existing =
                    stack.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT);
            ItemEnchantmentsComponent.Builder builder = new ItemEnchantmentsComponent.Builder(existing);
            builder.add(entry, level);
            stack.set(DataComponentTypes.ENCHANTMENTS, builder.build());
        }, () -> WhatDidYouExpect.LOGGER.warn("[WhatDidYouExpect] Could not resolve enchantment: {}", key));
    }

    private static ItemStack enchantedBook(ServerWorld world, RegistryKey<Enchantment> key, int level) {
        ItemStack book = new ItemStack(Items.ENCHANTED_BOOK);
        resolveEnchantment(world, key).ifPresentOrElse(entry -> {
            ItemEnchantmentsComponent existing =
                    book.getOrDefault(DataComponentTypes.STORED_ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT);
            ItemEnchantmentsComponent.Builder builder = new ItemEnchantmentsComponent.Builder(existing);
            builder.add(entry, level);
            book.set(DataComponentTypes.STORED_ENCHANTMENTS, builder.build());
        }, () -> WhatDidYouExpect.LOGGER.warn("[WhatDidYouExpect] Could not resolve enchantment for book: {}", key));
        return book;
    }
}