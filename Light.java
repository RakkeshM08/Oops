package p05_08_2025;

class Light extends SmartDevice{
    int brightnessLevel;
    Light(String deviceName,int brightnessLevel)
    {
        super(deviceName);
        this.brightnessLevel=brightnessLevel;
    }

    public void setBrightnessLevel(int Level) {
        this.brightnessLevel = Level;
    }
    void performFunction()
    {
        System.out.print(getDeviceName());
        System.out.println(" is adjusting brightness to "+brightnessLevel+"%");
    }
}
