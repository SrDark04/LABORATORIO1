
### Escuela Colombiana de Ingeniería
### Arquitecturas de Software - ARSW
## Ejercicio Introducción al paralelismo - Hilos - Caso BlackListSearch

## Desarrolladores:
	1. Roger Mauricio Duran Guacaneme
	2. Camilo Alfonso Leon Acosta


### Dependencias:
####   Lecturas:
*  [Threads in Java](http://beginnersbook.com/2013/03/java-threads/)  (Hasta 'Ending Threads')
*  [Threads vs Processes]( http://cs-fundamentals.com/tech-interview/java/differences-between-thread-and-process-in-java.php)

### Descripción
  Este ejercicio contiene una introducción a la programación con hilos en Java, además de la aplicación a un caso concreto.
  

**Parte I - Introducción a Hilos en Java**

1. De acuerdo con lo revisado en las lecturas, complete las clases CountThread, para que las mismas definan el ciclo de vida de un hilo que imprima por pantalla los números entre A y B.

	R// La clase CountThread debe extender Thread y sobrescribir el método run() para que imprima los números entre A y B, esto demostrado en la imagen a continuación.

	![](img/FirstPointCountThread.png)

2. Complete el método __main__ de la clase CountMainThreads para que:
	1. Cree 3 hilos de tipo CountThread, asignándole al primero el intervalo [0..99], al segundo [99..199], y al tercero [200..299].
	
		R// Para crear los hilos, debemos instanciar la clase CountThread con los intevalos indicados, ahora si bien el ejerecicio original nos pide numeros fijos el ejercicio se puede hacer mas generico y crear un metodo que reciba los intervalos y cree los hilos de manera dinamica, pero para este caso se hara de la manera solicitada, siempre manejando esto en 3 hilos.

	- Hilos instanceados con el ejercicio original:
	![](img/ThreadsInstance.png)

	- Hilos instanceados con el ejercicio modificado:
	![](img/DinamicThreads.png)
	![](img/FirstPointClassComplete.png)

	2. Inicie los tres hilos con 'start()'.

		R// Para iniciar los hilos, debemos llamar al metodo start() de cada hilo, esto hara que el metodo run() de cada hilo se ejecute en paralelo.

	3. Ejecute y revise la salida por pantalla.

		R// La salida por pantalla sera la impresion de los numeros entre 0 y 299, pero no necesariamente en orden, ya que los hilos se ejecutan en paralelo y pueden imprimir los numeros en cualquier orden, como podemos evidenciar en la siguiente imagen.

		![](img/FirstPointStart.png)

	4. Cambie el incio con 'start()' por 'run()'. Cómo cambia la salida?, por qué?.

		R// Al cambiar el inicio con 'start()' por 'run()', los hilos no se ejecutan en paralelo, sino que se ejecutan de manera secuencial, es decir, primero se ejecuta el hilo 1, luego el hilo 2 y finalmente el hilo 3, esto hace que la salida por pantalla sea la impresion de los numeros entre 0 y 299 en orden, como podemos evidenciar en la siguiente imagen.

		![](img/FirstPointRun.png)

**Parte II - Ejercicio Black List Search**


Para un software de vigilancia automática de seguridad informática se está desarrollando un componente encargado de validar las direcciones IP en varios miles de listas negras (de host maliciosos) conocidas, y reportar aquellas que existan en al menos cinco de dichas listas. 

Dicho componente está diseñado de acuerdo con el siguiente diagrama, donde:

- HostBlackListsDataSourceFacade es una clase que ofrece una 'fachada' para realizar consultas en cualquiera de las N listas negras registradas (método 'isInBlacklistServer'), y que permite también hacer un reporte a una base de datos local de cuando una dirección IP se considera peligrosa. Esta clase NO ES MODIFICABLE, pero se sabe que es 'Thread-Safe'.

- HostBlackListsValidator es una clase que ofrece el método 'checkHost', el cual, a través de la clase 'HostBlackListDataSourceFacade', valida en cada una de las listas negras un host determinado. En dicho método está considerada la política de que al encontrarse un HOST en al menos cinco listas negras, el mismo será registrado como 'no confiable', o como 'confiable' en caso contrario. Adicionalmente, retornará la lista de los números de las 'listas negras' en donde se encontró registrado el HOST.

![](img/Model.png)

Al usarse el módulo, la evidencia de que se hizo el registro como 'confiable' o 'no confiable' se dá por lo mensajes de LOGs:

INFO: HOST 205.24.34.55 Reported as trustworthy

INFO: HOST 205.24.34.55 Reported as NOT trustworthy


Al programa de prueba provisto (Main), le toma sólo algunos segundos análizar y reportar la dirección provista (200.24.34.55), ya que la misma está registrada más de cinco veces en los primeros servidores, por lo que no requiere recorrerlos todos. Sin embargo, hacer la búsqueda en casos donde NO hay reportes, o donde los mismos están dispersos en las miles de listas negras, toma bastante tiempo.

Éste, como cualquier método de búsqueda, puede verse como un problema [vergonzosamente paralelo](https://en.wikipedia.org/wiki/Embarrassingly_parallel), ya que no existen dependencias entre una partición del problema y otra.

Para 'refactorizar' este código, y hacer que explote la capacidad multi-núcleo de la CPU del equipo, realice lo siguiente:

1. Cree una clase de tipo Thread que represente el ciclo de vida de un hilo que haga la búsqueda de un segmento del conjunto de servidores disponibles. Agregue a dicha clase un método que permita 'preguntarle' a las instancias del mismo (los hilos) cuantas ocurrencias de servidores maliciosos ha encontrado o encontró.

	R// Esta clase debe ser capaz de recibir en su constructor el segmento de servidores que le corresponde, y la dirección IP a validar. Además, debe implementar el método 'run' para que haga la búsqueda en el segmento de servidores asignado, y registre las ocurrencias encontradas.
	![](img/SecondPointFirstPoint.png)

2. Agregue al método 'checkHost' un parámetro entero N, correspondiente al número de hilos entre los que se va a realizar la búsqueda (recuerde tener en cuenta si N es par o impar!). Modifique el código de este método para que divida el espacio de búsqueda entre las N partes indicadas, y paralelice la búsqueda a través de N hilos. Haga que dicha función espere hasta que los N hilos terminen de resolver su respectivo sub-problema, agregue las ocurrencias encontradas por cada hilo a la lista que retorna el método, y entonces calcule (sumando el total de ocurrencuas encontradas por cada hilo) si el número de ocurrencias es mayor o igual a _BLACK_LIST_ALARM_COUNT_. Si se da este caso, al final se DEBE reportar el host como confiable o no confiable, y mostrar el listado con los números de las listas negras respectivas. Para lograr este comportamiento de 'espera' revise el método [join](https://docs.oracle.com/javase/tutorial/essential/concurrency/join.html) del API de concurrencia de Java. Tenga también en cuenta:

	* Dentro del método checkHost Se debe mantener el LOG que informa, antes de retornar el resultado, el número de listas negras revisadas VS. el número de listas negras total (línea 60). Se debe garantizar que dicha información sea verídica bajo el nuevo esquema de procesamiento en paralelo planteado.

	* Se sabe que el HOST 202.24.34.55 está reportado en listas negras de una forma más dispersa, y que el host 212.24.24.55 NO está en ninguna lista negra.

	R// Para probar su implementación, se debe desarrollar un refactor en la clase HostBlackListsValidatorTest, de tal forma que se pueda probar la nueva implementación de checkHost con N hilos. Para esto, se debe crear un test que valide el host 202.24.34.55 con diferentes valores de N.

	![](img/SecondPointWithOutJoin.png)
	![](img/SecondPointWithJoin.png)
	![](img/TestSecondPoint.png)

**Parte II.I Para discutir la próxima clase (NO para implementar aún)**

La estrategia de paralelismo antes implementada es ineficiente en ciertos casos, pues la búsqueda se sigue realizando aún cuando los N hilos (en su conjunto) ya hayan encontrado el número mínimo de ocurrencias requeridas para reportar al servidor como malicioso. Cómo se podría modificar la implementación para minimizar el número de consultas en estos casos?, qué elemento nuevo traería esto al problema?

R// Se podría modificar la implementación para que, en cuanto se encuentren las 5 ocurrencias requeridas, se detengan los hilos restantes y se reporte el resultado. Esto traería como elemento nuevo la necesidad de coordinar los hilos para que se detengan cuando se cumpla la condición.

**Parte III - Evaluación de Desempeño**

A partir de lo anterior, implemente la siguiente secuencia de experimentos para realizar las validación de direcciones IP dispersas (por ejemplo 202.24.34.55), tomando los tiempos de ejecución de los mismos (asegúrese de hacerlos en la misma máquina):

1. Un solo hilo.
2. Tantos hilos como núcleos de procesamiento (haga que el programa determine esto haciendo uso del [API Runtime](https://docs.oracle.com/javase/7/docs/api/java/lang/Runtime.html)).
3. Tantos hilos como el doble de núcleos de procesamiento.
4. 50 hilos.
5. 100 hilos.

Al iniciar el programa ejecute el monitor jVisualVM, y a medida que corran las pruebas, revise y anote el consumo de CPU y de memoria en cada caso. ![](img/jvisualvm.png)

Con lo anterior, y con los tiempos de ejecución dados, haga una gráfica de tiempo de solución vs. número de hilos. Analice y plantee hipótesis con su compañero para las siguientes preguntas (puede tener en cuenta lo reportado por jVisualVM):

R// La gráfica muestra que aumentar el número de hilos no produce una mejora lineal en el tiempo de ejecución. Aunque el paralelismo permite dividir la búsqueda entre varios hilos y aprovechar los recursos del procesador, después de cierto punto el incremento de hilos genera un mayor overhead de creación, planificación y coordinación. Esto se evidencia al comparar 50 y 100 hilos, donde el tiempo pasa de 5054.12 ms a 5064.90 ms, mostrando que duplicar el número de hilos no mejora el rendimiento y produce incluso un ligero aumento del tiempo. Por lo tanto, existe un punto en el que aumentar el paralelismo deja de ser beneficioso, debido a la capacidad limitada de procesamiento y al costo de administrar una cantidad elevada de hilos.

![](img/ThirdPoint.png)

![](img/DataTableVisualVM.png)
Observación: El mayor incremento de rendimiento se presenta al pasar de 1 a 12 hilos, reduciendo el tiempo de ejecución en aproximadamente un 45.34%. A partir de 12 hilos, las mejoras son cada vez menores y, al utilizar 100 hilos, el tiempo incluso aumenta ligeramente respecto a 50 hilos. Esto evidencia que incrementar el número de hilos por encima de la capacidad efectiva de procesamiento del equipo no garantiza un mejor rendimiento.

**Parte IV - Ejercicio Black List Search**

R/ ![alt text](image.png)

1. Según la [ley de Amdahls](https://www.pugetsystems.com/labs/articles/Estimating-CPU-Performance-using-Amdahls-Law-619/#WhatisAmdahlsLaw?):

	![](img/ahmdahls.png), donde _S(n)_ es el mejoramiento teórico del desempeño, _P_ la fracción paralelizable del algoritmo, y _n_ el número de hilos, a mayor _n_, mayor debería ser dicha mejora. Por qué el mejor desempeño no se logra con los 500 hilos?, cómo se compara este desempeño cuando se usan 200?. 

	R// Según la Ley de Amdahl cuando n crece, P/n tiende a 0 y S(n) se acerca a un límite predefinido (1/(1-P)). Esto significa que en cierto momento agregar más hilos deja de mostar mejores resultado en tiempo. los datos lo confirman: de N=200 (108,306 ms) a N=500 (108,779 ms), el tiempo no mejoró, sino que empeoró ligeramente (-0.4%), a pesar de usar 2.5 más hilos. Esto es justo el efecto que esperabamos ya se alcanzó el techo teórico de Amdahl para este problema, y el overhead real de crear y gestionar cientos de hilos adicionales, empieza a pesar más que cualquier ganancia marginal  de hecho, aquí ya supera esa ganancia y el tiempo se revierte levemente. Con 200 y 500 el desempeño es prácticamente el mismo, lo que demuestra que ir más allá de 200 hilos ya no aporta ningún beneficio real para este problema.


2. Cómo se comporta la solución usando tantos hilos de procesamiento como núcleos comparado con el resultado de usar el doble de éste?.

	R// Con 12 núcleos osea hilos = a ncleos dio 119,134 msy en  N=24 el doble de núcleos dio 114,188 ms  es decir que usar el doble de hilos que de núcleos fue más rápido, con una mejora del 4.2%. Esto muestra que para este caso aumentar el número de hilos por encima del número de núcleos disponibles siguió mejorando el tiempo de ejecución en lugar de empeorarlo.


3. De acuerdo con lo anterior, si para este problema en lugar de 100 hilos en una sola CPU se pudiera usar 1 hilo en cada una de 100 máquinas hipotéticas, la ley de Amdahls se aplicaría mejor?. Si en lugar de esto se usaran c hilos en 100/c máquinas distribuidas (siendo c es el número de núcleos de dichas máquinas), se mejoraría?. Explique su respuesta.

	R// Usar 1 hilo por máquina en 100 máquinas evita que los hilos compitan entre sí por los mismos núcleos, algo que sí ocurre cuando se usan 100 hilos en una sola CPU. Usar c hilos en 100/c máquinas combina lo mejor de los 2 casos, cada máquina aprovecha sus propios núcleos sin que sus hilos compitan entre sí, y al haber menos máquinas que en el escenario anterior también se reduce la coordinación necesaria entre ellas  por lo que debería dar el mejor desempeño de los tres.

