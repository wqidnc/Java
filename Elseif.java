public class Elseif {
    public static void main(String[] args) {
        int clima = 25; 
        if (clima > 30) {
            System.out.println("Hoy esta haciendo calor");
        } else if (clima == 25) {
            System.out.println("Hoy la temperatura es normal");
        } else if (clima < 17){
            System.out.println("Hoy estara haciendo frio");
        } else {
            System.out.println("Esta to raro el clima");
        }
    }
}
