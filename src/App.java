public class App {
    public static void main(String[] args) throws Exception {

        double mb = 0;
        System.out.print("Por favor, introduzca el número de Mb: ");
        mb = Double.parseDouble(System.console().readLine());
        System.out.printf("%fMb son %.2fKb", mb, mb*1024);
    }
}
