package smarthome;

public class Light implements Device {
    @Override
    public void turnOn() {
        System.out.println("Light is ON with brightness set to 70%");
    }

    @Override
    public void turnOff() {
        System.out.println("Light is OFF");
    }
}

