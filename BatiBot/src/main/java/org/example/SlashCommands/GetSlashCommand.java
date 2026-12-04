package org.example.SlashCommands;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;



public class GetSlashCommand extends ListenerAdapter {
    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {

        if (event.getName().equals("get")) {
            event.deferReply().queue();

            JSONObject jsonObject = new JSONObject();
            UUID taskUUID = UUID.randomUUID();
            jsonObject.put("UUID",taskUUID.toString());
            jsonObject.put("command","get");
            jsonObject.put("completed",false);

            switch (event.getOption("type").getAsString()){
                case "Item":

                    JSONObject content = new JSONObject();

                    content.put("type","Item");
                    content.put("label",event.getOption("id").getAsString());

                    jsonObject.put("content",content);

                    break;
                case "Fluid":
                    break;
                case "Energy":
                    break;
            }
            sendPostRequest("https://proxy-server.mario55.repl.co/",jsonObject.toJSONString());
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
}

