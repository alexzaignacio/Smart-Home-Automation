package smarthome;

public class MusicPlayer implements Device {
    @Override
    public void turnOn() {
        System.out.println("Music Player ON - Playing playlist");
    }

    @Override
    public void turnOff() {
        System.out.println("Music Player OFF");
    }

    public void increaseVolume() {
        System.out.println("Music volume increased");
    }

    public void decreaseVolume() {
        System.out.println("Music volume decreased");
    }
}
