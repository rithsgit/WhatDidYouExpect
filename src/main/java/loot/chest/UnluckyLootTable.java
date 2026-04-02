package whatdidyouexpect.loot;

import java.util.ArrayList;
import java.util.List;

import whatdidyouexpect.WhatDidYouExpect;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class UnluckyLootTable {

    private static final int MAX_STACK = 4;

    private static int rand(int min, int max) {
        return min + WhatDidYouExpect.RANDOM.nextInt((max - min) + 1);
    }

    private static int cap(int amount) {
        return Math.min(amount, MAX_STACK);
    }

    public static List<ItemStack> getLoot() {
        List<ItemStack> pool = new ArrayList<>();

        // Tools — unenchanted, basic
        pool.add(new ItemStack(Items.WOODEN_PICKAXE));
        pool.add(new ItemStack(Items.WOODEN_AXE));
        pool.add(new ItemStack(Items.WOODEN_SHOVEL));
        pool.add(new ItemStack(Items.STONE_PICKAXE));
        pool.add(new ItemStack(Items.STONE_AXE));
        pool.add(new ItemStack(Items.STONE_SHOVEL));
        pool.add(new ItemStack(Items.FLINT_AND_STEEL));
        pool.add(new ItemStack(Items.SHEARS));
        pool.add(new ItemStack(Items.FISHING_ROD));

        // Raw ores
        pool.add(new ItemStack(Items.RAW_IRON,   cap(rand(2, 4))));
        pool.add(new ItemStack(Items.RAW_COPPER, cap(rand(3, 6))));
        pool.add(new ItemStack(Items.RAW_GOLD,   cap(rand(1, 3))));
        pool.add(new ItemStack(Items.COAL,       cap(rand(2, 5))));
        pool.add(new ItemStack(Items.FLINT,      cap(rand(2, 4))));
        pool.add(new ItemStack(Items.GRAVEL,     cap(rand(2, 5))));

        // Food
        pool.add(new ItemStack(Items.BREAD,   cap(rand(1, 3))));
        pool.add(new ItemStack(Items.BEETROOT, cap(rand(2, 4))));
        pool.add(new ItemStack(Items.CARROT,  cap(rand(2, 4))));
        pool.add(new ItemStack(Items.POTATO,  cap(rand(2, 4))));
        pool.add(new ItemStack(Items.CHICKEN, cap(rand(1, 2))));
        pool.add(new ItemStack(Items.BEEF,    cap(rand(1, 2))));
        pool.add(new ItemStack(Items.ROTTEN_FLESH, cap(rand(1, 3))));

        // Misc insult items
        pool.add(new ItemStack(Items.STICK,  cap(rand(1, 4))));
        pool.add(new ItemStack(Items.STRING, cap(rand(1, 3))));
        pool.add(new ItemStack(Items.BONE,   cap(rand(1, 3))));
        pool.add(new ItemStack(Items.DIRT,   cap(rand(2, 5))));

        return pool;
    }
}