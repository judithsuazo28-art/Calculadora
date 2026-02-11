package com.ucenm.calculadorapoo;

public class Operaciones {
    private double resultado;

    public Operaciones (double resultado) {
        this.resultado = resultado;
    }

    public static double sumar(double n1, double n2) {
        return n1 + n2;
    }

    public static double restar(double n1, double n2) {
        return n1 - n2;
    }

    public static double multiplicar(double n1, double n2) {
        return n1 * n2;
    }

    public static double dividir(double n1, double n2) {
        if (n2 == 0) {
            return 0;
        }
            return n1 / n2;
        }
        public double getResultado () {
            return resultado;
        }
    }

