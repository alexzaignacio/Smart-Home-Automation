package smarthome;

public class SmartHomeDemo {
    public static void main(String[] args) {
        // Devices
        Light light = new Light();
        Thermostat thermostat = new Thermostat();
        MusicPlayer player = new MusicPlayer();

        // Commands
        Command lightOn = new TurnOnCommand(light);
        Command lightOff = new TurnOffCommand(light);

        Command thermoOn = new TurnOnCommand(thermostat);
        Command thermoOff = new TurnOffCommand(thermostat);

        Command musicOn = new TurnOnCommand(player);
        Command musicOff = new TurnOffCommand(player);

        // Remote control
        RemoteControl remote = new RemoteControl();

        // Control Light
        remote.setCommand(lightOn);
        remote.pressButton();

        remote.setCommand(lightOff);
        remote.pressButton();

        // Control Thermostat
        remote.setCommand(thermoOn);
        remote.pressButton();

        // Control Music
        remote.setCommand(musicOn);
        remote.pressButton();
    }
}