package whatdidyouexpect;

import net.fabricmc.api.ClientModInitializer;

public class WhatDidYouExpectClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // Client-side init.
        // Particles are spawned server-side via ServerWorld.spawnParticles()
        // and broadcast to clients automatically — no client registration needed.
        // Reserved for future client-only features (e.g. custom sounds, HUD toasts).
        WhatDidYouExpect.LOGGER.info("[WhatDidYouExpect] Client initialised.");
    }
}