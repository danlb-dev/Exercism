public class ProductionRemoteControlCar implements RemoteControlCar, Comparable {
    public int distanceDriven = 0;
    public int numberOfVictories = 0;

    @Override
    public void drive() {
        this.distanceDriven += 10;
    }

    @Override
    public int getDistanceTravelled() {
        return this.distanceDriven;
    }

    public int getNumberOfVictories() {
        return this.numberOfVictories;
    }

    public void setNumberOfVictories(int numberOfVictories){
        this.numberOfVictories = numberOfVictories;
    }

    @Override
    public int compareTo(Object o) {
        return 0;
    }
};