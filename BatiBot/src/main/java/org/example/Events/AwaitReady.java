package org.example.Events;

import net.dv8tion.jda.api.JDA;

import net.dv8tion.jda.api.events.session.ReadyEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.example.SlashCommands.AutoComplete;
import org.example.SlashCommands.SlashCommandHandler;
import org.example.Main;
import org.example.SlashCommands.StockListSlashCommand;

public class AwaitReady extends ListenerAdapter {
    @Override
    public void onReady(ReadyEvent event) {
        JDA bot = Main.getBot();
        SlashCommandHandler.createSlashCommands(bot.getGuildById("709179592912535554"));
        new Thread(new AutoComplete()).start();
        new Thread(new StockListSlashCommand()).start();
    }
}
