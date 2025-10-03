package org.example.api;

import gov.nasa.worldwind.geom.Position;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class APICall {
    private Position issPosition;
    private String lastPositionTimestampStr = "";
    /**
     * Hits api.wheretheiss.at web API and gets the current ISS LAN, LON, ALT
     * @return Returns the ISS Position
     */
    public static Position getCurrentIssPosition()
    {
        double lat = 0.0;
        double lon = 0.0;
        double alt = 0.0;

        try
        {
            JSONObject json = readJsonFromUrl("https://api.wheretheiss.at/v1/satellites/25544");

            lat = Double.parseDouble(json.get("latitude").toString());
            lon = Double.parseDouble(json.get("longitude").toString());
        }
        catch (Exception ex)
        {
            System.out.println("There was a problem retrieving current ISS position: " + ex.getMessage());
        }

        // API reports altitude in Km, so multiply it by 1000 (1km == 1000m)
        return Position.fromDegrees(lat, lon, alt * 1000);
    }

    private static String readAllToStr(Reader rd) throws IOException
    {
        StringBuilder sb = new StringBuilder();
        int cp;
        while ((cp = rd.read()) != -1)
        {
            sb.append((char) cp);
        }
        return sb.toString();
    }
    /**
     * Hits given endpoint, gets resopnse as JSON (throws exceptions)
     * @param url Endpoint to hit
     * @return JSONObject (the response)
     * @throws IOException
     * @throws JSONException
     */
    public static JSONObject readJsonFromUrl(String url) throws IOException, JSONException
    {
        try (InputStream is = new URL(url).openStream())
        {
            BufferedReader rd = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
            String jsonText = readAllToStr(rd);
            return new JSONObject(jsonText);
        }
    }
}
