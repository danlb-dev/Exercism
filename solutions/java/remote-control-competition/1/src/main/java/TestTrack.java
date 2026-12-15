import java.util.List;
import java.util.LinkedList;

public class TestTrack{
    public static void race(RemoteControlCar remoteControlCar){
        remoteControlCar.drive();
    };

    public static List<ProductionRemoteControlCar> getRankedCars(List<ProductionRemoteControlCar> unsortedCars){
        var sortedList = new LinkedList<ProductionRemoteControlCar>(unsortedCars);
        sortedList.sort((a, b) -> Integer.compare(b.numberOfVictories, a.numberOfVictories));
        return sortedList;
    };
};