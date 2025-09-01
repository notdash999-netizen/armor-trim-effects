package name.modid;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;

public class ServerTickHandler {
    private static int tickCounter = 0;
    private static final int TICKS_PER_SECOND = 20;
    
    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(ServerTickHandler::onServerTick);
    }
    
    private static void onServerTick(MinecraftServer server) {
        tickCounter++;
        
        // Check every second (20 ticks)
        if (tickCounter >= TICKS_PER_SECOND) {
            tickCounter = 0;
            
            // Check all players for trim effects
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                TrimEffectManager.checkAndApplyTrimEffects(player);
            }
        }
    }
}
