package cl.usm.calculadoraspring.services;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraServiceTest {
// test case 1
    @Test
    void calcularSumaOk() {
        CalculadoraService calculadoraService = new CalculadoraService();
        double res = calculadoraService.calcular("+",1,2);
        assertEquals(3,res);
    }
    // Test case 2
    @Test
    void CalcularRestaOk(){
        CalculadoraService calculadoraService = new CalculadoraService();
        double res = calculadoraService.calcular("-",4,1);
        assertEquals(3,res);
    }
    @Test
    void CalcularDivisionOk(){
        CalculadoraService calculadoraService = new CalculadoraService();
        double res = calculadoraService.calcular("/",64,2);
        assertEquals(32,res);
    }
    @Test
    void CalcularMultiplicacionOk(){
        CalculadoraService calculadoraService = new CalculadoraService();
        double res = calculadoraService.calcular("*",6,8);
        assertEquals(48,res);
    }
    @Test
    void CalcularDivisionPorCeroError() {
        CalculadoraService calculadoraService = new CalculadoraService();
        Exception ex = assertThrows(NumberFormatException.class,
                () -> calculadoraService.calcular("/", 10, 0));
        assertEquals("can't divide by zero", ex.getMessage());
    }

    @Test
    void CalcularOperacionError() {
        CalculadoraService calculadoraService = new CalculadoraService();
        Exception ex = assertThrows(NumberFormatException.class,
                () -> calculadoraService.calcular("W", 3, 2));
        assertEquals("Invalid operation", ex.getMessage());
    }
}