Taller de errores - TallerErrores.java

Bueno acá les cuento los errores que le encontramos al programa

1. El primer error esta en el for, empieza en i=1 y no en i=0. Como el arreglo precios tiene tamaño 3, las posiciones que existen son la 0 la 1 y la 2. Entonces si el for empieza en 1 se esta saltando la posicion 0 y esa queda en 0 sin que uno la llene.

2. El segundo error tambien esta en el for, en la condicion puso i <= 3, entonces cuando i vale 3 el programa intenta meterle algo a precios[3] y esa posicion no existe, el ultimo que existe es precios[2]. Eso hace que el programa se caiga y bote error de ArrayIndexOutOfBoundsException (cuando lo corrimos nos salio eso en la consola).

3. El tercero es en el promedio, aunque la variable promedio la declararon como double, la cuenta suma/3 se hace primero como si fueran numeros enteros porque suma es int y 3 tambien es entero, entonces java redondea (bueno en realidad trunca) los decimales antes de guardarlo en el double, por eso da un promedio raro sin decimales.

Como lo arreglamos:

el for lo dejamos que empiece en 0 y que valla hasta que i sea menor que 3, y en el promedio pusimos (double) antes de suma para que la division no se haga entre enteros

Codigo ya corregido:

public class TallerErrores {
    public static void main(String[] args) {
        int[] precios = new int[3];

        for (int i = 0; i < 3; i++) {
            precios[i] = (i + 1) * 1000;
        }

        int suma = precios[0] + precios[1] + precios[2];
        double promedio = (double) suma / 3;

        System.out.println("El promedio es: " + promedio);
    }
}

y ya con eso corre bien y el promedio sale con decimales
