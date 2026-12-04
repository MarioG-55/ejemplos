package org.example.SlashCommands;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

import static org.example.SlashCommands.AutoComplete.recipes;


public class StockListSlashCommand extends ListenerAdapter implements Runnable{

    public static JSONArray stocklist = new JSONArray();

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {

        if (event.getName().equals("stocklist")) {

            if (isStringInArray(event.getOption("item").getAsString(), recipes)) {

                JSONObject content = new JSONObject();

                switch (event.getSubcommandName()) {
                    case "add":

                        event.reply("wip").setEphemeral(true).queue();

                        break;
                    case "get":
                        System.out.println("Test:" +stocklist.toJSONString());
                        for (int i = 0; i < stocklist.toArray().length; i++) {
                            if (((JSONObject) stocklist.get(i)).get("label").equals(event.getOption("item").getAsString())) {
                                event.reply(event.getOption("item").getAsString() + ": " + ((JSONObject) stocklist.get(i)).get("amount").toString()).setEphemeral(true).queue();
                                return;
                            }
                        }

                        break;
                    case "set":

                        for (int i = 0; i < stocklist.toArray().length; i++) {
                            if (((JSONObject) stocklist.get(i)).get("label").equals(event.getOption("item").getAsString())) {
                                stocklist.remove(i);
                            }
                        }
                        if (event.getOption("amount").getAsInt() > 0) {
                            content.put("label", event.getOption("item").getAsString());
                            content.put("amount", event.getOption("amount").getAsInt());
                            content.put("craft", event.getOption("craft").getAsInt());
                            stocklist.add(content);
                            event.reply(event.getOption("item").getAsString() + " -> " + event.getOption("amount").getAsInt()+", "+event.getOption("craft").getAsInt()).queue();

                        } else {
                            event.reply(event.getOption("item").getAsString() + " deleted from stock-list").queue();
                        }

                        break;
                }
                sendPostRequest("https://proxy-server.mario55.repl.co/stocklist", stocklist.toJSONString());
            }else{
                event.reply("Ese item no puede ser crafteado").setEphemeral(true).queue();
            }
        }
    }
    public String sendPostRequest(String url, String postData) {
        try {
            URL apiUrl = new URL(url);
            HttpURLConnection connection = (HttpURLConnection) apiUrl.openConnection();

            connection.setRequestMethod("POST");
            connection.setDoOutput(true);

            // Write the data to the request body
            try (DataOutputStream outputStream = new DataOutputStream(connection.getOutputStream())) {
                outputStream.writeBytes(postData);
                outputStream.flush();
            }

            // Get the response from the server
            int responseCode = connection.getResponseCode();
            System.out.println("Response Code: " + responseCode);

            try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                String inputLine;
                StringBuilder response = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }

                return response.toString();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean isStringInArray(String targetString, String[] stringArray) {
        for (String str : stringArray) {
            if (str.equals(targetString)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void run() {
        while(true) {
            try {

                URL url = new URL("https://proxy-server.mario55.repl.co/stocklist");
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");

                Scanner scanner = new Scanner(connection.getInputStream()).useDelimiter("\\A");
                String content = scanner.hasNext() ? scanner.next() : "";
                scanner.close();
                connection.disconnect();
                System.out.println(content);
                stocklist = (JSONArray) new JSONParser().parse(content);
                System.out.println(stocklist.toJSONString());
                Thread.sleep(10 * 1000);

            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }
}

