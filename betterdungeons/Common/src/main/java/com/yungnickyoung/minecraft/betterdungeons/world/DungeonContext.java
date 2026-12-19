package com.yungnickyoung.minecraft.betterdungeons.world;

/**
 * Stores information during small dungeon generation for later use.
 */
public class DungeonContext {
    private static final ThreadLocal<DungeonContext> CONTEXT = new ThreadLocal<>();

    private int bannerCount;
    private int chestCount;

    public DungeonContext() {
        this.bannerCount = 0;
        this.chestCount = 0;
    }

    public int getBannerCount() {
        return bannerCount;
    }

    public int getChestCount() {
        return chestCount;
    }

    public void incrementBannerCount() {
        bannerCount++;
    }

    public void incrementChestCount() {
        chestCount++;
    }

    /**
     * Consume the currently held DungeonContext.
     * A null value means the context has already been consumed.
     */
    public static DungeonContext pop() {
        DungeonContext context = CONTEXT.get();
        CONTEXT.set(null);
        return context;
    }

    /**
     * Peek the currently held DungeonContext without consuming it.
     * A null value means the context has already been consumed.
     */
    public static DungeonContext peek() {
        return CONTEXT.get();
    }

    /**
     * Should only be called right before structure processing,
     * so that processors can be guaranteed to retrieve the proper context.
     */
    public static void initialize() {
        CONTEXT.set(new DungeonContext());
    }
}
