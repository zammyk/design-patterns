package behavorial.memento;

/**
 * Actual implementation of memento with the same fields as the object whose states need to be saved.
 * Created by the Original object and is immutable.
 */
public class Snapshot implements Memento {
    private final String content;

    Snapshot(String content) {
        this.content = content;
    }

    @Override
    public String getContent() {
        return content;
    }
}
