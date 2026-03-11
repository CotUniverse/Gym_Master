import java.util.Objects;

public class TimeOfDay implements Comparable<TimeOfDay> {
    //часы (от 0 до 23)
    private int hours;
    //минуты (от 0 до 59)
    private int minutes;

    public TimeOfDay(int hours, int minutes) {
        this.hours = hours;
        this.minutes = minutes;
    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    @Override
    public int compareTo(TimeOfDay o) {
        if (this.hours != o.hours) return this.hours - o.hours;
        return this.minutes - o.minutes;
    }

    @Override
    public String toString() {
        return this.hours + ":" + this.minutes;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        TimeOfDay o = (TimeOfDay) obj;
        return this.hours == o.hours && this.minutes == o.minutes;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hours, minutes);
    }
}
