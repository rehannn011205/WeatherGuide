package gitpilot.weatherapp.controller;

import gitpilot.weatherapp.service.WeatherService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@CrossOrigin(origins = "*")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService){
        this.weatherService = weatherService;
    }

    @GetMapping({"", "/"})
    public String index() {
        return "index.html";
    }

    @GetMapping("/weather")
    public String getCity(@RequestParam("city") String city, Model model){
        System.out.println(city);
        model.addAttribute("city",city);
        model.addAttribute("weather",weatherService.getWeatherByCity(city));
        return "weather.html";
    }
}