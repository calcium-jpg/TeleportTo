package me.calciumjpg.teleportTo;

import org.bukkit.conversations.Conversable;
import org.bukkit.conversations.InactivityConversationCanceller;
import org.bukkit.conversations.ConversationAbandonedEvent;
import org.bukkit.conversations.ConversationAbandonedListener;
import org.bukkit.entity.Player;

public class AbandonedListener implements ConversationAbandonedListener {
    @Override
    public void conversationAbandoned(ConversationAbandonedEvent abandonedEvent) {
        Conversable target = abandonedEvent.getContext().getForWhom();

        if (target instanceof Player player && !abandonedEvent.gracefulExit()) {
            if (abandonedEvent.getCanceller() instanceof InactivityConversationCanceller) {
                player.sendMessage("Request denied, time expired.");
            } else {
                player.sendMessage("Request failed.");
            }
        }
    }
}
