Desarrolla el programa EjemploExcepciones.java para practicar el tratamiento de excepciones mediante los bloques try, catch y finally, la captura múltiple de excepciones y el orden de los bloques catch.

Parte A. Lectura por teclado

Solicita un número entero mediante Scanner.

•	Convierte el texto con Integer.parseInt().

•	Si no es un entero, captura NumberFormatException, muestra un error y vuelve a pedir el dato.

•	Utiliza finally para mostrar «Fin de la lectura» en cada intento.

•	Cuando el dato sea correcto, muestra el número y termina.

•	Añade un comentario indicando cuántas veces se ejecuta finally si hay dos errores antes de acertar.

Parte B. Captura múltiple (multi-catch)

Utiliza el número introducido como índice de un array de cinco posiciones.

•	Captura NumberFormatException y ArrayIndexOutOfBoundsException en un único bloque catch.

•	Muestra un mensaje indicando que el dato no es válido.

•	Comprueba los siguientes casos:

Entrada Resultado esperado

abc	Error de formato numérico.

7	Índice fuera de los límites del array.

2	Acceso correcto al array.

Parte C. Orden de los bloques catch

•	Escribe un try-catch con catch (Exception e) seguido de catch (NumberFormatException e).

•	Intenta compilarlo y anota en un comentario el error obtenido.

•	Invierte el orden de los bloques y comprueba que compila.

•	Explica en un comentario por qué las excepciones específicas deben ir antes que las generales.
