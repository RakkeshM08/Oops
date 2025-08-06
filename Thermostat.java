package p05_08_2025;

public class Thermostat extends SmartDevice{
    double temperature;
    Thermostat(String Devicename,double temperature)
    {
        super(Devicename);
        this.temperature=temperature;
    }
    public void setTemperature(double temp)
    {
        System.out.println(temp);
    }
    void performFunction()
    {
        System.out.print(getDeviceName());
        System.out.println(" is set to "+temperature+"°C");
    }

}
