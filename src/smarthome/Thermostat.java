package smarthome;

public class Thermostat implements Device {
    private int temperature = 24;

    @Override
    public void turnOn() {
        System.out.println("Thermostat ON at " + temperature + "°C");
    }

    @Override
    public void turnOff() {
        System.out.println("Thermostat OFF");
    }

    public void increaseTemperature() {
        temperature++;
        System.out.println("Thermostat increased to " + temperature + "°C");
    }

    public void decreaseTemperature() {
        temperature--;
        System.out.println("Thermostat decreased to " + temperature + "°C");
    }
}