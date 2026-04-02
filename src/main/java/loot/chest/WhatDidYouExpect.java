package whatdidyouexpect;

import whatdidyouexpect.handler.LootChestEventHandler;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.security.SecureRandom;

public class WhatDidYouExpect implements ModInitializer {

    public static final String MOD_ID = "whatdidyouexpect";
    public static final Logger LOGGER = LoggerFactory.getLogger("WhatDidYouExpect");
    public static final SecureRandom RANDOM = new SecureRandom();

    // Set to 1.0f for testing, 0.04f for production
    public static final float OP_CHEST_CHANCE      = 0.02f;
    public static final float UNLUCKY_CHEST_CHANCE = 0.04f;
    public static final float VERY_UNLUCKY_CHANCE  = 0.04f;

    @Override
    public void onInitialize() {
        LOGGER.info("[WhatDidYouExpect] Initializing — Minecraft 1.21.4 / Fabric");
        LootChestEventHandler.register();
        LOGGER.info("[WhatDidYouExpect] Ready. OP: {}% | Unlucky: {}% | Very Unlucky: {}%",
            (int)(OP_CHEST_CHANCE * 100),
            (int)(UNLUCKY_CHEST_CHANCE * 100),
            (int)(VERY_UNLUCKY_CHANCE * 100));
    }
}