import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import java.util.*;

public class CounterOfTrainings implements Comparable<CounterOfTrainings> {
    private final int counter;
    String coach;

    public CounterOfTrainings(String coach, int counter) {
        this.coach = coach;
        this.counter = counter;
    }

    @Override
    public int compareTo(CounterOfTrainings o) {
        return Integer.compare(o.counter, this.counter);
    }

    public String toString() {
        return "Тренер " + coach + ", количество тренировок " + counter;
    }
}
