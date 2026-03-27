package behavorial.memento;

public class Main {
    public static void main(String[] args) {
        Editor editor = new Editor();
        Caretaker caretaker = new Caretaker();

        editor.setContent("Bye World");
        caretaker.add(editor.save());

        System.out.println(editor.getContent());

        editor.setContent("HelloWorld");
        caretaker.add(editor.save());

        System.out.println(editor.getContent());

        editor.restore(caretaker.undo());

        System.out.println(editor.getContent());
    }
}
