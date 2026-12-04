package org.example.SlashCommands;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.example.Main;

public class ShutdownInstanceSlashCommand extends ListenerAdapter {
    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        JDA bot = Main.getBot();
        if (event.getName().equals("shutdown")) {
            event.reply("Killing the bot").setEphemeral(true).queue();
            bot.shutdown();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.exit(0);
        }
    }
}

