package me.calciumjpg.teleportTo;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.conversations.*;
import org.bukkit.entity.Player;

public class TeleportAskCommand implements CommandExecutor {
    private final ConversationFactory factory;
    TeleportAskCommand(TeleportTo plugin) {
        this.factory = new ConversationFactory(plugin);
        this.factory.withTimeout(30);
        this.factory.addConversationAbandonedListener(new AbandonedListener());
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length != 1) {
            sender.sendMessage("Improper amount of arguments.");
            return false;
        }

        if (sender instanceof Player player) {
            Player target = Bukkit.getPlayerExact(args[0]);
            if (target == null) {
                player.sendMessage("Invalid target");
                return false;
            }

            this.factory.withFirstPrompt(new BooleanPrompt() {
                @Override
                protected Prompt acceptValidatedInput(ConversationContext context, boolean input) {
                    if (input) {
                        player.sendMessage(String.format("%s accepted! Teleporting...", target.getName()));
                        player.teleport(target);
                    } else {
                        player.sendMessage(String.format("%s refused.", target.getName()));
                    }
                    return null;
                }

                @Override
                public String getPromptText(ConversationContext context) {
                    return String.format("%s has request to teleport to you. Accept? (Reply True/False)", player.getName());
                }
            });

            this.factory.buildConversation(target).begin();
        } else {
            sender.sendMessage("You're not a player.");
            return false;
        }

        return true;
    }
}
