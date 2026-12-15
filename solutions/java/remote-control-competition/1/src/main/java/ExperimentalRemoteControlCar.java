public class ExperimentalRemoteControlCar implements RemoteControlCar {
    private int distanceDriven = 0;

    @Override
    public void drive() {
        this.distanceDriven += 20;
    }

    @Override
    public int getDistanceTravelled() {
        return this.distanceDriven;
    }
};