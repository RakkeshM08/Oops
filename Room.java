package p05_08_2025;

public class Room {
    String roomName;
    SmartDevice device1;
    SmartDevice device2;
    Room(String roomName,SmartDevice device1,SmartDevice device2)
    {
        this.roomName=roomName;
        this.device1=device1;
        this.device2=device2;
    }
    void showRoomDevices()
    {
        System.out.println("Room : "+roomName);
        System.out.println(" -Device :"+roomName+device1.getDeviceName());
        System.out.println(" -Device : "+roomName+device2.getDeviceName());
    }
    void controlAllDevice()
    {
        System.out.print(device1.getDeviceName()+" "+roomName);
        device1.performFunction();
        System.out.print(device2.getDeviceName()+" "+roomName);
        device2.performFunction();
    }
}
