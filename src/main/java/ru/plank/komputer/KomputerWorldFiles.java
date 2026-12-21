package ru.plank.komputer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

public final class KomputerWorldFiles {
    private KomputerWorldFiles() {}

    public static void onServerStarting(ServerStartingEvent event) {
        MinecraftServer server = event.getServer();
        Path worldRoot = server.getWorldPath(LevelResource.ROOT);
        Path komputerRoot = worldRoot.resolve("komputer");
        Path disksRoot = komputerRoot.resolve("disks");

        try {
            Files.createDirectories(disksRoot);
            Files.createDirectories(komputerRoot.resolve("imports"));
            System.getLogger(KomputerWorldFiles.class.getName()).log(System.Logger.Level.INFO, "Komputer world folders are ready: " + komputerRoot);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not create the Komputer world folders", exception);
        }
    }
}
