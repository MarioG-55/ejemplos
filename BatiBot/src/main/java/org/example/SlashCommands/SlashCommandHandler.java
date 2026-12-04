package org.example.SlashCommands;

import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.commands.build.SubcommandData;

public class SlashCommandHandler {
    public static void createSlashCommands(Guild guild){
        guild.updateCommands().addCommands(
                Commands.slash("shutdown", "kills the process.")
        ).addCommands(
                Commands.slash("get","gets the amount of the requested object.")
                        .addOption(OptionType.STRING, "type","the type of the object.",true,true)
                        .addOption(OptionType.STRING,"id","the id of the requested object.",true,true)
        ).addCommands(
                Commands.slash("stocklist","the autofill supply list.")
                        .addSubcommands(new SubcommandData("get","get the current stock list")
                                .addOption(OptionType.STRING,"item","the item requested",true,true))
                        .addSubcommands(new SubcommandData("add","adds or subtracts the amount of the stock list")
                                .addOption(OptionType.STRING,"item","the item requested",true,true)
                                .addOption(OptionType.INTEGER,"amount","the amount the ME should keep always",true))
                        .addSubcommands(new SubcommandData("set","sets the amount of the stock list")
                                .addOption(OptionType.STRING,"item","the item requested",true,true)
                                .addOption(OptionType.INTEGER,"amount","the amount the ME should keep always",true)
                                .addOption(OptionType.INTEGER,"craft","the amount the ME should craft per iteration",true))
                )
    .queue();
    }
}
