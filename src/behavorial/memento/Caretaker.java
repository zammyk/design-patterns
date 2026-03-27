package behavorial.memento;

import java.util.Stack;

/**
 * Keeps the state of previous mementos.
 */
public class Caretaker {
    private final Stack<Memento> mementos = new Stack<>();

     public void add(Memento memento) {
         mementos.add(memento);
     }

     public Memento undo() {
         mementos.pop();
         return mementos.peek();
     }

}
