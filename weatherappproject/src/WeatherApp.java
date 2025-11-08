import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;
import java.util.Scanner;

public class WeatherApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter city name: ");
        String city = scanner.nextLine();


        String apiKey = "b7c92691cfe3762a073e324d34776eb7";

        String urlString = "https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=" + apiKey + "&units=metric";

        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");


            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuffer response = new StringBuffer();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);  // Append each line
            }
            in.close();


            JSONObject obj = new JSONObject(response.toString());


            JSONObject main = obj.getJSONObject("main");
            double temp = main.getDouble("temp");
            double feelsLike = main.getDouble("feels_like");
            int humidity = main.getInt("humidity");
            String description = obj.getJSONArray("weather").getJSONObject(0).getString("description");


            System.out.println("\nWeather in " + city + ":");
            System.out.println("Temperature: " + temp + " °C");
            System.out.println("Feels Like: " + feelsLike + " °C");
            System.out.println("Humidity: " + humidity + "%");
            System.out.println("Condition: " + description);

        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
        }
    }
}
