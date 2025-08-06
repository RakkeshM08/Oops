package p05_08_2025;

public class Main {
    public static void main(String[] args) {
        Light light= new Light("Light",75);
        Thermostat thermostat=new Thermostat("Thermostat",22.5);
        Light light2= new Light("Light",60);
        Thermostat thermostat2=new Thermostat("Thermostat",25.0);

        Room room1= new Room("Living Room ",light,thermostat);
        Room room2=new Room("Bedroom ",light2,thermostat2);
        House house= new House(room1,room2);
        house.showAllDevices();
        System.out.println("----------------Perform Function-------------");
        house.controlAllDevices();
    }
}
/*
Room : Living Room
 -Device :Living Room Light
 -Device : Living Room Thermostat
Room : Bedroom
 -Device :Bedroom Light
 -Device : Bedroom Thermostat
----------------Perform Function-------------
Light Living Room Light is adjusting brightness to 75%
Thermostat Living Room Thermostat is set to 22.5°C
Light Bedroom Light is adjusting brightness to 60%
Thermostat Bedroom Thermostat is set to 25.0°C
 */