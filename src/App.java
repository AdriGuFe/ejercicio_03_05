public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("""
                Área de un rectángulo
                ---------------------
                Por favor, introduzca la longitud de la base (cm): """);
        double longitud = Double.parseDouble(System.console().readLine());
        System.out.print("Introduzca la altura (cm): "); 
        double altura = Double.parseDouble(System.console().readLine());
        System.out.printf("El área del rectángulo es %.1f cm^2", longitud*altura);
    }
}
