import java.util.Scanner;

public class InventarioTienda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cuantos productos va a registrar? ");
        int n = sc.nextInt();

        double[] precios = new double[n];
        int[] cantidades = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("--- Producto " + (i + 1) + " ---");

            double precio;
            do {
                System.out.print("Precio: ");
                precio = sc.nextDouble();
                if (precio <= 0) {
                    System.out.println("el precio no puede ser 0 o negativo, ingreselo de nuevo");
                }
            } while (precio <= 0);
            precios[i] = precio;

            int cantidad;
            do {
                System.out.print("Cantidad en stock: ");
                cantidad = sc.nextInt();
                if (cantidad < 0) {
                    System.out.println("la cantidad no puede ser negativa, ingresela de nuevo");
                }
            } while (cantidad < 0);
            cantidades[i] = cantidad;
        }

        double valorTotal = 0;
        double precioMasCaro = precios[0];

        for (int i = 0; i < n; i++) {
            valorTotal = valorTotal + (precios[i] * cantidades[i]);

            if (precios[i] > precioMasCaro) {
                precioMasCaro = precios[i];
            }
        }

        System.out.println("");
        System.out.println("========== RESUMEN ==========");
        System.out.println("Cantidad de productos registrados: " + n);
        System.out.println("Valor total del inventario: " + valorTotal);
        System.out.println("El precio del producto mas caro es: " + precioMasCaro);

        sc.close();
    }
}
