import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

// Interface for the Weather Service
interface WeatherService {
    double getTemperatureInCelsius(double x, double y);
    double getHumidity(double x, double y);
}

// Legacy API Fetcher (provided)
class WeatherAPIClient {
    public double getTemperatureInFahrenheit(double x, double y) {
        try {
            String apiUrl = "https://api.weather.gov/points/" + x + "," + y;
            String response = fetchAPI(apiUrl);

            // Extract forecast URL manually using substring and indexOf
            String forecastUrl = extractValue(response, "\"forecastHourly\":\"", "\"");

            if (forecastUrl == null) {
                return -1; // Error case
            }

            // Fetch forecast data
            String forecastResponse = fetchAPI(forecastUrl);
            String tempFString = extractValue(forecastResponse, "\"temperature\":", ",");

            if (tempFString == null) {
                return -1; // Error case
            }

            return Double.parseDouble(tempFString);
        } catch (Exception e) {
            return -1; // Handle API fetch error
        }
    }

    public double getHumidity(double x, double y) {
        try {
            String apiUrl = "https://api.weather.gov/points/" + x + "," + y;
            String response = fetchAPI(apiUrl);

            // Extract forecast URL manually
            String forecastUrl = extractValue(response, "\"forecastHourly\":\"", "\"");

            if (forecastUrl == null) {
                return -1; // Error case
            }

            // Fetch forecast data
            String forecastResponse = fetchAPI(forecastUrl);
            String humidityString = extractValue(forecastResponse, "\"relativeHumidity\":", ",");

            if (humidityString == null) {
                return -1; // Error case
            }

            return Double.parseDouble(humidityString);
        } catch (Exception e) {
            return -1; // Handle API fetch error
        }
    }

    private String fetchAPI(String apiUrl) throws Exception {
        URL url = new URL(apiUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("User-Agent", "Mozilla/5.0");

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();

        return response.toString();
    }

    private String extractValue(String json, String startKey, String endKey) {
        int startIndex = json.indexOf(startKey);
        if (startIndex == -1) return null;
        startIndex += startKey.length();
        int endIndex = json.indexOf(endKey, startIndex);
        if (endIndex == -1) return null;
        return json.substring(startIndex, endIndex).trim();
    }
}


class WeatherAdapter implements WeatherService {
    private WeatherAPIClient apiClient;
    
    public WeatherAdapter(WeatherAPIClient apiClient) {
        this.apiClient = apiClient;
    }
    
    @Override
    public double getTemperatureInCelsius(double x, double y) {
        double fahrenheit = apiClient.getTemperatureInFahrenheit(x, y);
        if (fahrenheit == -1) {
            return -1; 
        }
        
        return (fahrenheit - 32) * 5 / 9;
    }
    
    @Override
    public double getHumidity(double x, double y) {
        return apiClient.getHumidity(x, y);
    }
}


public class WeatherApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter latitude (x): ");
        double x = scanner.nextDouble();
        System.out.print("Enter longitude (y): ");
        double y = scanner.nextDouble();
        scanner.close();

        WeatherAPIClient apiClient = new WeatherAPIClient();
        WeatherService weatherService = new WeatherAdapter(apiClient);

        
        double temperature = weatherService.getTemperatureInCelsius(x, y);
        if (temperature != -1) {
            System.out.printf("Temperature: %.1f°C\n", temperature);
        } else {
            System.out.println("Error fetching temperature data.");
        }

        
        double humidity = weatherService.getHumidity(x, y);
        if (humidity != -1) {
            System.out.printf("Humidity: %.0f%%\n", humidity);
        } else {
            System.out.println("Error fetching humidity data.");
        }
    }
}