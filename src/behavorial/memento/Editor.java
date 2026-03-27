package behavorial.memento;

/**
 * Stores all the contents to save/undo.
 * Also, responsible for creation of Memento and restoration of state from a Memento.
 * Extra Methods:
 * +save(): Memento - returns a memento with current state
 * +restore(Memento m) - returns editor to the new state according to memento
 */
public class Editor {

    private String content;

    Editor() {
        this.content = "";
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Memento save() {
        return new Snapshot(this.content);
    }

    public void restore(Memento memento) {
        this.content = memento.getContent();
    }
}
