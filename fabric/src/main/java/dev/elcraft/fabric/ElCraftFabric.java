package dev.elcraft.fabric;

import dev.elcraft.ElCraft;
import net.fabricmc.api.ModInitializer;

public final class ElCraftFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        ElCraft.init();
    }
}
