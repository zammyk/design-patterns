package behavorial.memento;

/**
 * Exposes only the getter so that it's implementations are immutable.
 */
public interface Memento {
    String getContent();
}
