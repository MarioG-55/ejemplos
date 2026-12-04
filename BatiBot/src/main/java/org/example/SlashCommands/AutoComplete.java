package org.example.SlashCommands;

import net.dv8tion.jda.api.events.interaction.command.CommandAutoCompleteInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.Command;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AutoComplete extends ListenerAdapter implements Runnable {
    public static String[] items = new String[]{};
    public static String[] recipes = new String[]{};
    public static String[] type = new String[]{"Item","Fluid","Energy"};

    @Override
    public void onCommandAutoCompleteInteraction(CommandAutoCompleteInteractionEvent event) {
        try {
            if (event.getName().equals("get") && event.getFocusedOption().getName().equals("id")) {
                List<Command.Choice> options = Stream.of(items)
                        .filter(word -> word.startsWith(event.getFocusedOption().getValue())) // filter
                        .map(word -> new Command.Choice(word, word)) // map the words to choices
                        .collect(Collectors.toList());
                event.replyChoices(options).queue();
            } else if (event.getName().equals("get")) {
                List<Command.Choice> options = Stream.of(type)
                        .filter(word -> word.startsWith(event.getFocusedOption().getValue())) // filter
                        .map(word -> new Command.Choice(word, word)) // map the words to choices
                        .collect(Collectors.toList());
                event.replyChoices(options).queue();
            }
            if (event.getName().equals("stocklist") && event.getFocusedOption().getName().equals("item")) {
                List<Command.Choice> options = Stream.of(recipes)
                        .filter(word -> word.startsWith(event.getFocusedOption().getValue())) // filter
                        .map(word -> new Command.Choice(word, word)) // map the words to choices
                        .collect(Collectors.toList());
                event.replyChoices(options).queue();
            }
        }catch (IllegalArgumentException e){
            System.out.println("Tried to complete...");
        }
    }

    @Override
    public void run() {
        while (true) {
            System.out.println("Running...");
            try {

                Thread.sleep(10*1000);

                URL url = new URL("https://proxy-server.mario55.repl.co/autocomplete");
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");

                Scanner scanner = new Scanner(connection.getInputStream()).useDelimiter("\\A");
                String content = scanner.hasNext() ? scanner.next() : "";
                scanner.close();
                connection.disconnect();

                JSONArray itemNames = (JSONArray) new JSONParser().parse(content);
                items = Arrays.stream(itemNames.toArray()).map(Object::toString).toArray(String[]::new);

                URL url1 = new URL("https://proxy-server.mario55.repl.co/craftAutocomplete");
                HttpURLConnection connection1 = (HttpURLConnection) url1.openConnection();
                connection1.setRequestMethod("GET");

                Scanner scanner1 = new Scanner(connection1.getInputStream()).useDelimiter("\\A");
                String content1 = scanner1.hasNext() ? scanner1.next() : "";
                scanner1.close();
                connection1.disconnect();

                JSONArray recipeNames = (JSONArray) new JSONParser().parse(content1);
                recipes = Arrays.stream(recipeNames.toArray()).map(Object::toString).toArray(String[]::new);


            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            } catch (ParseException e) {
                e.printStackTrace();
            }

        }
    }
}