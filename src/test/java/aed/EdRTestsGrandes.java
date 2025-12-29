package aed;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class EdRTestsGrandes {
    Edr edr;
    int d_aula;
    int cant_alumnos;
    int[] solucion;


    @BeforeEach
    void setupAulaGrande() {
        int d_aula = 7;
        int cant_alumnos = 10;
        int[] solucion = new int[]{0,1,2,3,4,5,6,7,8,9};
        edr = new Edr(d_aula, cant_alumnos, solucion);
    }


    @Test
    void test_Constructor_Y_Notas() {
        double[] notas = edr.notas();
        double[] notas_esperadas = new double[10];
        assertTrue(Arrays.equals(notas_esperadas, notas));
    }


    @Test
    // prueba que consultarDarkWeb selecciona a los estudiantes con menor nota y desempata por menor id
    // también verifica que un estudiante que ya entregó no es afectado
    void test_ConsultaDW_Y_Desempate() {
        int[] solucion = new int[]{0,1,2,3,4,5,6,7,8,9};
        
        // el estudiante 2 resuelve un ejercicio bien (10.0)
        edr.resolver(2, 0, 0); 
        // el estudiante 3 resuelve un ejercicio bien (10.0)
        edr.resolver(3, 1, 1); 
        // el estudiante 4 entrega
        edr.entregar(4);      
        
        // los dos con nota mas baja e id mas bajo (0 y 1) se copian de la darkweb
        edr.consultarDarkWeb(3, solucion);
        
        double[] notas = edr.notas();
        double[] notas_esperadas = new double[10];

        //chequeo de nota de los estudiantes
        notas_esperadas[0] = 100.0;
        notas_esperadas[1] = 100.0;
        notas_esperadas[2] = 10.0;
        notas_esperadas[3] = 10.0;
        notas_esperadas[4] = 0.0; // no se copia porque ya entregó
        notas_esperadas[5] = 100.0; // se copia de 0

        assertTrue(Arrays.equals(notas_esperadas, notas));
        
        notas = edr.notas();

        assertTrue(Arrays.equals(notas_esperadas, notas));
    }


    @Test
    // verifica que se copia del que mas respuestas nuevas tiene y desempata por mayor id, se copia de el de adelante.
    void test_Copiarse_Adelante_Y_Desempate() {

        // el estudiante 1 resuelve un ejercicio bien (10.0)
        edr.resolver(1, 0, 0); 
        // el estudiante 4 resuelve un ejercicio bien (10.0)
        edr.resolver(4, 1, 1);
        // el estudiante 4 resuelve otro ejercicio bien (20.0)
        edr.resolver(4, 2, 2);
        // el estudiante 6 resuelve un ejercicio bien (10.0)
        edr.resolver(6, 3, 3); 
        
        //el estudiante 5 se copia del estudiante 4 (10.0)
        edr.copiarse(5);
        assertEquals(10.0, edr.notas()[5]);

        // el estudiante 1 resuelve otro ejercicio bien (20.0)
        edr.resolver(1, 4, 4);
        // el estudiante 1 resuelve otro ejercicio bien (30.0)
        edr.resolver(1, 5, 5); 

        // el estudiante 5 se copia otro ejercicio del estudiante 1 (20.0)
        edr.copiarse(5); 
        assertEquals(20.0, edr.notas()[5]);

        // el estudiante 0 resuelve un ejercicio bien (10.0)
        edr.resolver(0, 7, 7);
        // el estudiante 1 resuelve un ejercicio bien (40.0) 
        edr.resolver(1, 8, 8); 
        
        // el estudiante 0 se copia del estudiante 1 (10.0)
        edr.copiarse(0); 
        assertEquals(20.0, edr.notas()[0]);
    }


    @Test
    // verifica que muchos estudiantes con respuestas idénticas sean marcados como se que copiaron, aunque no lo hayan echo
    // verifica que un estudiante con una respuesta distinta al resto no sea marcado
    void test_ChequearCopias_Todos_Menos_Uno() {

        // los estudiantes del 0 al 3 resuelven el mismo ejercicio bien (todos 10.0)
        edr.resolver(0, 9, 9);
        edr.resolver(1, 9, 9);
        edr.resolver(2, 9, 9);
        edr.resolver(3, 9, 9);

        // los estudiantes 4, 5 y 6 resuelven el mismo ejercicio bien (todos 10.0)
        edr.resolver(4, 8, 8);
        edr.resolver(5, 8, 8);
        edr.resolver(6, 8, 8);
        
        // el estudiante 7 resuelve 3 ejercicios bien, de los cuales 2 ya fueron resueltos por otros alumnos ( 30.0)
        edr.resolver(7, 9, 9); 
        edr.resolver(7, 8, 8);
        edr.resolver(7, 0, 0); 

        for(int i=0; i<10; i++) {
            edr.entregar(i);
        }
        
        int[] copiones = edr.chequearCopias();
        
        int[] copiones_esperados = new int[]{0, 1, 2, 3, 4, 5, 6};
        assertTrue(Arrays.equals(copiones_esperados, copiones));
    }
    

    @Test
    // verifica que se corrigen a los alumnos que no se copiaron con chequearCopias y el orden del final con nota descendiente y desempate por id descendente
    void test_Corregir_Con_Copias_Y_Desempates() {

        // el estudiante 0 responde el ejercicio 0 bien (10.0)
        edr.resolver(0, 0, 0);

        // el estudiante 1 responde el ejercicio 0 mal (0.0)
        edr.resolver(1, 0, 1); 

        // el estudiante 2 responde el ejercicio 1 bien (10.0)
        edr.resolver(2, 1, 1); 

        // el estudiante 3 responde el ejercicio 1 bien (10.0)
        edr.resolver(3, 1, 1);

        // el estudiante 4 responde el ejercicio 2 bien (10.0)
        edr.resolver(4, 2, 2); 

        // el estudiante 5 responde los ejercicio 0 y 1 bien (20.0)
        edr.resolver(5, 0, 0);
        edr.resolver(5, 1, 1);

        // el estudiante 6 resuelve los ejercicios 0 y 1 bien (20.0)
        edr.resolver(6, 0, 0); 
        edr.resolver(6, 1, 1);

        // el estudiante 7 resuelve el ejercicio 9 bien (10.0)
        edr.resolver(7, 9, 9); 

        // el estudiante 8 resuelve los ejercicios 0, 1 y 2 bien (30.0)
        edr.resolver(8, 0, 0); 
        edr.resolver(8, 1, 1); 
        edr.resolver(8, 2, 2); 

        // el estudiante 9 resuelve el ejercicio 0 bien (10.0)
        edr.resolver(9, 0, 0);

        // los estudiantes 0, 2, 3, 4, 7 y 9 responden la pregunta 5 bien 
        edr.resolver(0, 5, 5); // estudiante 0 (20.0)
        edr.resolver(2, 5, 5); // estudiante 2 (20.0)
        edr.resolver(3, 5, 5); // estudiante 3 (20.0)
        edr.resolver(4, 5, 5); // estudiante 4 (20.0)
        edr.resolver(7, 5, 5); // estudiante 7 (20.0)
        edr.resolver(9, 5, 5); // estudiante 9 (20.0)
        
        for(int i=0; i<10; i++) {
            edr.entregar(i);
        }

        // chequea los copiones
        int[] copiones = edr.chequearCopias();
        int[] copiones_esperados = new int[]{0, 2, 3, 5, 6, 9};
        assertTrue(Arrays.equals(copiones_esperados, copiones));
        
        NotaFinal[] notas_finales = edr.corregir();
        
        NotaFinal[] notas_finales_esperadas = new NotaFinal[]{
            new NotaFinal(30.0, 8),
            new NotaFinal(20.0, 7),
            new NotaFinal(20.0, 4),
            new NotaFinal(0.0, 1)
        };
        assertTrue(Arrays.equals(notas_finales_esperadas, notas_finales));
    }


    @Test
    // stress test que verifica todos los metodos con un aula grande y muchos alumnos
    void stress_test() {        
        int d_aula = 14;
        int cant_alumnos = 25; 
        int[] solucion = new int[]{0,1,2,3,4,5,6,7,8,9};
        Edr edr = new Edr(d_aula, cant_alumnos, solucion);
        

        double[] notas;
        

        // los estudiantes del 0 al 5 resuelven todo bien (100.0)
        for(int est = 0; est <= 5; est++) {
            for(int preg = 0; preg < 10; preg++) {
                edr.resolver(est, preg, preg);
            }
        }

        // los estudiantes del 6 al 19 resuelven una pregunta bien (todos 10.0)
        for(int est = 6; est <= 19; est++) {
            edr.resolver(est, 0, 0);
        }

        // los estudiantes del 20 al 24 resuelven una pregunta mal (todos 0.0)
        for(int est=20; est<25; est++) {
            edr.resolver(est, 0, 9); 
        }

        // los alumnos 20, 21 y 22 se copian de la darkweb por tener las notas más bajas
        edr.consultarDarkWeb(3, solucion);
        
        notas = edr.notas();

        // verificamos que se copiaron solo 20, 21 y 22
        assertEquals(100.0, notas[20]); // estudiante 20 (100.0)
        assertEquals(100.0, notas[21]); // estudiante 21 (100.0)
        assertEquals(100.0, notas[22]); // estudiante 22 (100.0)

        assertEquals(0.0, notas[23]); // estudiante 23 (0.0)
        assertEquals(0.0, notas[24]); // estudiante 24 (0.0)

        
        // el estudiante 6 se copia del estudiante 5
        edr.copiarse(6);
        
        notas = edr.notas();

        assertEquals(20.0, notas[6]); // estudiante 6 (20.0)
        
        // el estudiante 13 se copia del estudiante 6
        edr.copiarse(13);
        
        notas = edr.notas();

        assertEquals(20.0, notas[13]); // estudiante 13 (20.0)

        
        for(int i = 0; i < cant_alumnos; i++) {
            edr.entregar(i);
        }
        
        
        // da como copiones a todos menos los estudiantes 23 y 24
        int[] copiones = edr.chequearCopias();
        
        assertEquals(23, copiones.length);
        
        NotaFinal[] notas_finales = edr.corregir();
        
        assertEquals(2, notas_finales.length);
        
        // Primero el id 24
        assertEquals(24, notas_finales[0]._id);
        assertEquals(0.0, notas_finales[0]._nota);
        
        // Segundo el id 23
        assertEquals(23, notas_finales[1]._id);
        assertEquals(0.0, notas_finales[1]._nota);
    }


}

