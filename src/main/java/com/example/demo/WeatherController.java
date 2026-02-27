package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    @PostMapping("/advise")
    public Map<String, String> getAdvice(@RequestBody Map<String, String> request) {
        String city = request.get("city");
        String advice;

        // 7. Optional AI: Basit bir karar mekanizması (AI simülasyonu)
        if (city.toLowerCase().contains("istanbul")) {
            advice = "Bugün İstanbul nemli, yanına su almayı unutma!";
        } else {
            advice = city + " için hava harika, tadını çıkar!";
        }

        // 5. Observability: Kimin sorduğunu konsola yazdırıyoruz
        System.out.println("LOG: " + city + " için tavsiye oluşturuldu.");

        return Collections.singletonMap("advice", advice);
    }
}