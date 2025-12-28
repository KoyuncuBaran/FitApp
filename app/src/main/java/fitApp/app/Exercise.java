package fitApp.app;


import java.io.Serializable;
import java.util.Objects;

public class Exercise implements Serializable {
    public String name;
    public String description;
    public String level;
    public boolean isDone;
    public Exercise(String name, String description, String level) {
        this.name = name;
        this.description = description;
        this.level = level;
        this.isDone = false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Exercise exercise = (Exercise) o;
        return name.equals(exercise.name) &&
                description.equals(exercise.description) &&
                level.equals(exercise.level);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, description, level);
    }
}