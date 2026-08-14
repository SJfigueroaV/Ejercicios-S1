Pregunta breve - diferencia entre int y int[]

Una variable int solo guarda un numero solo, por ejemplo int edad = 20, ahi edad guarda directamente ese valor 20.

En cambio un arreglo int[] no guarda un numero, guarda varios numeros seguidos uno detras de otro, entonces cuando uno hace int[] precios = new int[5] eso reserva espacio para 5 numeros enteros que uno despues puede llenar con precios[0], precios[1], etc.

Sobre donde vive cada una en la memoria:

la variable int normal se guarda en el stack, ahi mismo esta el valor.

el arreglo es diferente, cuando uno hace new int[5] eso crea el arreglo en el heap, y lo que queda en el stack es solo una referencia (como una direccion) que apunta a donde esta el arreglo en el heap. Por eso cuando uno hace por ejemplo pasar el arreglo a un metodo, no se copia todo el arreglo, se pasa la referencia nada mas.
