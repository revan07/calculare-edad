/*
Siga estos pasos para crear la clase Persona que calcule las diferentes edades:

1. Vaya al directorio de trabajo de sus ejercicios.

2. Abra un editor de texto (recomendablemente notepad++) y cree un archivo tipo java definiendo la clase Persona. 

3. Agregue el código necesario a la clase Persona para: a) Crear variables miembros que almacenen la edad en años, días, minutos,segundos y milisegundos.

b) Establecer un valor inicial de 1 a la variable que almacena la edad en año.

Nota - Asegúrese de que asigna los tipos de datos correctos para cada variable y proporciona nombres significativos para todas las variables.

3. Cree un método llamado calcularEdad() en la clase de Persona. 

4. En el método, calcule la edad en días, minutos, segundos, y milisegundos y asigne los nuevos valores en las correspondientes variables miembros. 

5. En el método, muestre por pantalla todas las edades calculadas en diferentes unidades, cada una en una línea separada con un mensaje apropiado. Por ejemplo:

"Usted tiene: 365 días de edad. "
"Usted tiene: 525600 minutos de edad. "
"Usted tiene: 31536000 segundos de edad. "
"Usted tiene: 31536000000 milisegundos de edad.

"*/

public class Persona{
    
    private int edad;  
    private int diasanual = 365;  
    private int minutosanual = 60;
    private int segundosPorMinuto = 60;
    private int milisegundosPorSegundo = 1000;

    public Persona(int edad) {
        this.edad = edad;
    }

    
    public void calcularEdad() {
        
        int dias = edad * diasanual;
        int minutos = dias * 24 * minutosanual;
        int segundos = minutos * segundosPorMinuto;
        int milisegundos = segundos * milisegundosPorSegundo;

        System.out.println("Usted tiene: " + dias + " dias de edad.");
        System.out.println("Usted tiene: " + minutos + " minutos de edad.");
        System.out.println("Usted tiene: " + segundos + " segundos de edad.");
        System.out.println("Usted tiene: " + milisegundos + " milisegundos de edad.");
    }
}