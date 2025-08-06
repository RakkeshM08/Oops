package p05_08_2025;

public class House {
    Room room1;
    Room room2;
    House(Room room1,Room room2)
    {
        this.room1=room1;
        this.room2=room2;
    }
    void showAllDevices()
    {
        room1.showRoomDevices();
        room2.showRoomDevices();
    }
    void controlAllDevices()
    {
        room1.controlAllDevice();
        room2.controlAllDevice();
    }
}
