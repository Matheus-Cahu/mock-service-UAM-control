package com.example.service.util;

import com.example.service.model.EvtolData;

import java.util.Random;

public class MockGenerator{
  private static final Random random = new Random();

  public static EvtolData gerarMock(){
    String id = "EV" + (random.nextInt(5) + 1);
    double latitude = -23.5000 + random.nextDouble() * 0.0200;
    double longitude = -46.6300 + random.nextDouble() * 0.0200;
    double altitude = 50 + random.nextDouble() * 400;
    int battery = 10 + random.nextInt(18) * 5;
    int travel_time_left = random.nextInt(5);
    int occupation = random.nextInt(3) + 1;
    int speed = random.nextInt(50) + 50;
    return new EvtolData(id,"eve2100d", latitude, longitude, altitude, battery, "Trafegando", "null", "VP005", travel_time_left, occupation, 4, speed);
  }
}
