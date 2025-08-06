package p05_08_2025;

public abstract class SmartDevice {
    private String deviceName;
    SmartDevice(String deviceName)
    {
        this.deviceName=deviceName;
    }
    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    abstract void performFunction();
}
