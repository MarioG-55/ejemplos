package org.example;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import org.example.Events.AwaitReady;
import org.example.SlashCommands.AutoComplete;
import org.example.SlashCommands.GetSlashCommand;
import org.example.SlashCommands.ShutdownInstanceSlashCommand;
import org.example.SlashCommands.StockListSlashCommand;


public class Main {
    private static JDA jda;
    public static void main(String[] args)
    {
        jda = JDABuilder.createDefault("")
                .addEventListeners(new AwaitReady())
                .addEventListeners(new ShutdownInstanceSlashCommand())
                .addEventListeners(new AutoComplete())
                .addEventListeners(new GetSlashCommand())
                .addEventListeners(new StockListSlashCommand())
                .build();

    }
    public static JDA getBot(){
        return jda;
    }
}
