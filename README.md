Taller: Sistema de Cafetería
TIFC2DEV-JAVA · Generation Colombia · 2026

EJ1: Pregunta: ¿Por qué usas double para el precio y no int? ¿Qué pasaría si declaras el precio como int y le asignas 3.50?

Respuesta:Los precios normalmente no son numeros enteros, el requisito los pide decimales, generaría error en el programa el tipo de error es mismtash incompatibilidad de tipo de dato.


EJ2: Pregunta: ¿Qué operador usaste para determinar si aplica el descuento? ¿Qué tipo de dato devuelve ese
operador?

Respuesta: Se usa el operador relacional mayor >, el tipo que dato que devuelve es booleano.

EJ3: Pregunta: ¿En qué situación preferirías usar switch en lugar de una cadena de if-else? ¿Hay algún caso en
este ejercicio donde el switch no sería la mejor opción?

Respuesta:Stich es usado cuando hay múltiples opciones basadas en el mismo valor (como un char, int o String) y se requiere comparar contra varios casos específicos. Es más limpio, legible y organizado que muchos if-else. Cuando las condiciones son rangos o comparaciones complejas es mejor usar if-else. 

EJ4: Pregunta: ¿Qué ocurre si la condición del while nunca se vuelve falsa? ¿Cómo lo prevendrías en este caso?

Respuesta:Se genera un bucle infinito, el programa no termina consumiendo recursos. Para prevenirlo, hay que asegurar una condicion en la variable de control dentro del while que haga que la condicion sea falsa. 

EJ5: Pregunta: ¿Por qué do-while es más apropiado que while aquí? Describe con tus palabras la diferencia en el orden de ejecución.

Respuesta: Se requiere que el codigo se ejecute al menos una vez para pedir el monto y poder abrir caja. Si el ejercicio se ejecutara con qhile, la condicion nunca se ejecutaria, mientras que con do-while, se ejecuta el requerir el monto, luego valida si esta ok. 


EJ6:Pregunta: ¿Por qué usas for aquí y no while? ¿Qué tiene el for que lo hace más conveniente cuando
conoces el número de elementos?

Respuesta: por que conozco el array del problemay me permite recorrerlo facilmente con un ciclo for, esto a su vez permite conocer las veces que voy a iterar. La estructura permite obtener facilmente, desde donde inicia la variable, la condicion para verificar las veces a iterar, y el incremento que hace cada vez que ejecuta el ciclo. 

EJ7: Pregunta: ¿Cuántos errores encontraste? Clasifica cada uno: ¿es un error de compilación o un error
lógico? ¿Cómo los distingues?

Respuesta: 3 errores. Los errores se distinguen porque aparecen en la ventana del compilador con su respectiva descripción.
1. Se define cantidad vendida con comillas y es un numero entero (java: incompatible types: java.lang.String cannot be converted to int) 
2. Falta el ; al final de la linea donde se define total (java: ';' expected)
3. Falta un signo = en el condicional if, esto ejecuta así, pero deberia usarse == para comprar, no asignar como lo haría en este caso. 
Mejoras al código: 
4. la variable calculada debe ser con otro nombre se le dio el nombre subtotal, se podria ademas calcular el descuento aparte para hacer la formula mas comprensible
5. En general, el codigo sale desordenado.