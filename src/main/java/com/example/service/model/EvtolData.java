package com.example.service.model;

public class EvtolData{
 
    public String id;
    public String model;
    public double latitude;
    public double longitude;
    public double altitude;
    public int battery; //% 
    public String status; //"Traveling", "Parked", "Leaving"
    public String vertiport; //The vertiport it's currently in's id or null if it's Travelling
    public String destiny; //Vertiport the eVTOL is travelling towards id
    public int travel_time_left; //Time left in route (minutes)
    public int occupation;
    public int capacity;
    public int speed; //Current speed (km/h)

    public EvtolData(String id, String model, double latitude, double longitude, double altitude, int battery, String status, String vertiport, String destiny, int travel_time_left, int occupation, int capacity, int speed){
        this.id = id;
        this.model = model;
        this.latitude = latitude;
        this.longitude = longitude;
        this.altitude = altitude;
        this.battery = battery;
        this.status = status;
        this.vertiport = vertiport;
        this.destiny = destiny;
        this.travel_time_left = travel_time_left;
        this.occupation = occupation;
        this.capacity = capacity;
        this.speed = speed;
    }

    public String getId() { return id; }
    public String getModel() { return model; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public double getAltitude() { return altitude; }
    public int getBattery() { return battery; }
    public String getStatus() { return status; }
    public String getVertiport() { return vertiport; }
    public String getDestiny() { return destiny; }
    public int getTravelTimeLeft() { return travel_time_left; }
    public int getOccupation() { return occupation; }
    public int getCapacity() { return capacity; }
    public int getSpeed() { return speed; }
}
