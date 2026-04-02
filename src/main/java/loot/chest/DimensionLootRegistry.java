package whatdidyouexpect.loot;

import whatdidyouexpect.WhatDidYouExpect;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DimensionLootRegistry {

    private static final int MIN_OP_SLOTS = 2;
    private static final int MAX_OP_SLOTS = 4;

    // =========================================================
    // OP LOOT
    // =========================================================
    public static void injectOPLoot(ServerWorld world, ChestBlockEntity chest) {

        RegistryKey<World> dimension = world.getRegistryKey();
        List<ItemStack> opPool;

        if (dimension.equals(World.NETHER)) {
            WhatDidYouExpect.LOGGER.info("[WhatDidYouExpect] Tier 2 — Nether loot selected.");
            opPool = OPLootTable.getNetherLoot(world);
        } else if (dimension.equals(World.END)) {
            WhatDidYouExpect.LOGGER.info("[WhatDidYouExpect] Tier 3 — End loot selected.");
            opPool = OPLootTable.getEndLoot(world);
        } else {
            WhatDidYouExpect.LOGGER.info("[WhatDidYouExpect] Tier 1 — Overworld loot selected.");
            opPool = OPLootTable.getOverworldLoot(world);
        }

        if (opPool.isEmpty()) {
            WhatDidYouExpect.LOGGER.warn("[WhatDidYouExpect] OP loot pool was empty — skipping injection.");
            return;
        }

        Collections.shuffle(opPool, WhatDidYouExpect.RANDOM);

        int inventorySize = chest.size();
        if (inventorySize == 0) return;

        List<Integer> slots = new ArrayList<>();
        for (int i = 0; i < inventorySize; i++) slots.add(i);
        Collections.shuffle(slots, WhatDidYouExpect.RANDOM);

        int slotsToReplace = MIN_OP_SLOTS + WhatDidYouExpect.RANDOM.nextInt((MAX_OP_SLOTS - MIN_OP_SLOTS) + 1);

        int replaced = 0;
        for (int i = 0; i < slotsToReplace && i < opPool.size() && i < slots.size(); i++) {
            chest.setStack(slots.get(i), opPool.get(i));
            replaced++;
        }

        WhatDidYouExpect.LOGGER.info("[WhatDidYouExpect] Injected {} OP item(s) into chest inventory.", replaced);
    }

    // =========================================================
    // UNLUCKY LOOT
    // =========================================================
    public static void injectUnluckyLoot(ChestBlockEntity chest) {

        List<ItemStack> pool = UnluckyLootTable.getLoot();

        if (pool.isEmpty()) {
            WhatDidYouExpect.LOGGER.warn("[WhatDidYouExpect] Unlucky loot pool was empty — skipping injection.");
            return;
        }

        Collections.shuffle(pool, WhatDidYouExpect.RANDOM);

        chest.clear();

        int inventorySize = chest.size();
        if (inventorySize == 0) return;

        int itemsToPlace = Math.min(pool.size(), inventorySize);

        List<Integer> slots = new ArrayList<>();
        for (int i = 0; i < inventorySize; i++) slots.add(i);
        Collections.shuffle(slots, WhatDidYouExpect.RANDOM);

        for (int i = 0; i < itemsToPlace; i++) {
            chest.setStack(slots.get(i), pool.get(i));
        }

        WhatDidYouExpect.LOGGER.info("[WhatDidYouExpect] Injected {} unlucky item(s) into chest inventory.", itemsToPlace);
    }
}