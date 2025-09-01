package name.modid;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public class DebugCommand {
    
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            registerDebugCommand(dispatcher);
        });
    }
    
    private static void registerDebugCommand(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(CommandManager.literal("debugtrims")
            .then(CommandManager.literal("effects")
                .executes(DebugCommand::executeDebugEffects)
            )
        );
    }
    
    private static int executeDebugEffects(CommandContext<ServerCommandSource> context) {
        ServerCommandSource source = context.getSource();
        
        if (source.getEntity() instanceof ServerPlayerEntity player) {
            // Force check trim effects for this player
            TrimEffectManager.checkAndApplyTrimEffects(player);
            
            // Send debug info to player
            player.sendMessage(Text.literal("§6[ATE Debug] Trim effects check completed!"), false);
            player.sendMessage(Text.literal("§7Check server logs for detailed information."), false);
            
            ATE.LOGGER.info("Debug command executed by player: {}", player.getName().getString());
            return 1;
        } else {
            source.sendFeedback(() -> Text.literal("§cThis command can only be used by players!"), false);
            return 0;
        }
    }
}
