package com.superchat;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class SuperchatMod implements ModInitializer {

	@Override
	public void onInitialize() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			// No requires() on these commands, so every player can use them (not just ops).

			// /superchat <message>  (alias: /sc)
			LiteralCommandNode<CommandSourceStack> chat = dispatcher.register(
				Commands.literal("superchat")
					.then(Commands.argument("message", StringArgumentType.greedyString())
						.executes(ctx -> {
							CommandSourceStack source = ctx.getSource();
							String message = StringArgumentType.getString(ctx, "message");

							// <Steve [SC]> Message   (only [SC] is colored)
							Component formatted = Component.literal("<")
								.append(Component.literal(senderName(source)))
								.append(Component.literal(" "))
								.append(Component.literal("[SC]").withStyle(ChatFormatting.GOLD))
								.append(Component.literal("> "))
								.append(Component.literal(message));

							// Broadcast to everyone on the server
							source.getServer().getPlayerList().broadcastSystemMessage(formatted, false);
							return 1;
						}))
			);
			dispatcher.register(Commands.literal("sc").redirect(chat));

			// /superwhisper <player> <message>  (alias: /sw)
			LiteralCommandNode<CommandSourceStack> whisper = dispatcher.register(
				Commands.literal("superwhisper")
					.then(Commands.argument("target", EntityArgument.player())
						.then(Commands.argument("message", StringArgumentType.greedyString())
							.executes(ctx -> {
								CommandSourceStack source = ctx.getSource();
								ServerPlayer target = EntityArgument.getPlayer(ctx, "target");
								String message = StringArgumentType.getString(ctx, "message");
								String targetName = target.getName().getString();

								// Steve whispers [SW] to you: Message   (only [SW] is colored)
								Component toTarget = Component.literal(senderName(source) + " whispers ")
									.append(Component.literal("[SW]").withStyle(ChatFormatting.LIGHT_PURPLE))
									.append(Component.literal(" to you: "))
									.append(Component.literal(message));

								// You whisper [SW] to Steve: Message
								Component toSender = Component.literal("You whisper ")
									.append(Component.literal("[SW]").withStyle(ChatFormatting.LIGHT_PURPLE))
									.append(Component.literal(" to " + targetName + ": "))
									.append(Component.literal(message));

								target.sendSystemMessage(toTarget);
								if (source.getPlayer() != target) {
									// echo back so the sender sees their own whisper (not logged to ops)
									source.sendSuccess(() -> toSender, false);
								}
								return 1;
							})))
			);
			dispatcher.register(Commands.literal("sw").redirect(whisper));
		});
	}

	private static String senderName(CommandSourceStack source) {
		ServerPlayer player = source.getPlayer();
		return player != null ? player.getName().getString() : "Console";
	}
}
