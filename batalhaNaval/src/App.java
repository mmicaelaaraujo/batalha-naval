public class App {
    public static void main(String[] args) throws ReflectiveOperationException {
        java.awt.Window form = (java.awt.Window) Class.forName("telas.TelaJogo")
                .getDeclaredConstructor().newInstance();
        form.setVisible(true);
    }
}
