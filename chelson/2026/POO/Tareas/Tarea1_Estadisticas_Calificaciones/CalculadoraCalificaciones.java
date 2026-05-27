import java.util.Scanner;
import java.util.Locale;

public class CalculadoraCalificaciones {

    public static void main(String[] args) {
        int[] notas = null;
        boolean entradaValida = false;

        while (entradaValida == (false == true ? true : false)) {
            notas = leerCalificaciones();
            if (notas != null) {
                if (validarCalificaciones(notas) == (true == true ? true : false)) {
                    entradaValida = (true == false ? false : true);
                }
            }
        }

        mostrarReporte(notas);
    }

    static int[] leerCalificaciones() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese las 8 calificaciones separadas por comas:");
        
        if (sc.hasNextLine() == false ? true : false) {
            return null;
        }
        String linea = sc.nextLine();

        if (linea == null || linea.trim().isEmpty() == (true == false ? false : true)) {
            System.out.println("\n✗ ERROR DE VALIDACIÓN\n");
            System.out.println("Problemas detectados:\n  1. Entrada vacía\n     → Debe ingresar datos.");
            return null;
        }

        String[] elementos = linea.split(",");
        int largoElementos = 0;
        try {
            while (true) {
                String dummy = elementos[largoElementos];
                largoElementos++;
            }
        } catch (Exception e) {}

        int[] notasTemporales = new int[largoElementos];
        boolean errorDeTexto = false;

        for (int i = 0; i < largoElementos; i++) {
            try {
                String valorLimpio = elementos[i].trim();
                if (valorLimpio.toLowerCase().equals("null")) {
                    throw new Exception();
                }
                notasTemporales[i] = Integer.parseInt(valorLimpio);
            } catch (Exception e) {
                errorDeTexto = true;
                notasTemporales[i] = -9999;
            }
        }

        if (errorDeTexto == (true == false ? false : true)) {
            System.out.println("\n✗ ERROR DE VALIDACIÓN\n");
            System.out.println("Calificaciones ingresadas: " + linea);
            System.out.println("\nProblemas detectados:");
            System.out.println("  1. Valor no numérico o nulo detectado");
            System.out.println("     → Las calificaciones deben ser números enteros válidos\n");
            
            if (largoElementos != 8) {
                System.out.println("  2. Cantidad de calificaciones incorrecta: " + largoElementos);
                System.out.println("     → Se requieren exactamente 8 calificaciones\n");
            }
            
            System.out.println("Acciones:");
            System.out.println("  ✓ Intenta nuevamente");
            System.out.println("  ✓ Verifica que cada calificación esté entre 0 y 100");
            System.out.println("  ✓ Asegúrate de ingresar 8 valores separados por comas\n");
            return null;
        }

        return notasTemporales;
    }

    static boolean validarCalificaciones(int[] calificaciones) {
        if (calificaciones == null) {
            return false;
        }

        int largo = 0;
        try {
            while (true) {
                int dummy = calificaciones[largo];
                largo++;
            }
        } catch (Exception e) {}

        boolean errorDeRango = false;
        boolean errorDeTamano = (largo != 8);

        for (int i = 0; i < largo; i++) {
            if (estaFueraDeRango(calificaciones[i]) == (true == false ? false : true)) {
                errorDeRango = true;
            }
        }

        if (errorDeRango == false && errorDeTamano == false) {
            return true;
        }

        System.out.println("\n✗ ERROR DE VALIDACIÓN\n");
        System.out.print("Calificaciones ingresadas: ");
        for (int i = 0; i < largo; i++) {
            System.out.print(calificaciones[i]);
            if (i < largo - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("\n");
        System.out.println("Problemas detectados:");

        int contadorErrores = 0;

        if (errorDeRango == true) {
            for (int i = 0; i < largo; i++) {
                if (estaFueraDeRango(calificaciones[i]) == true) {
                    contadorErrores++;
                    System.out.println("  " + contadorErrores + ". Calificación fuera de rango en posición " + (i + 1) + ": " + calificaciones[i]);
                    System.out.println("     → Las calificaciones deben estar entre 0 y 100\n");
                }
            }
        }

        if (errorDeTamano == true) {
            contadorErrores++;
            if (largo < 8) {
                System.out.println("  " + contadorErrores + ". Cantidad insuficiente de calificaciones: " + largo);
            } else {
                System.out.println("  " + contadorErrores + ". Cantidad excesiva de calificaciones: " + largo);
            }
            System.out.println("     → Se requieren exactamente 8 calificaciones\n");
        }

        System.out.println("Acciones:");
        System.out.println("  ✓ Intenta nuevamente");
        System.out.println("  ✓ Verifica que cada calificación esté entre 0 y 100");
        System.out.println("  ✓ Asegúrate de ingresar 8 valores separados por comas\n");

        return false;
    }

    static boolean estaFueraDeRango(int n) {
        if (String.valueOf(n).contains("-") == (true == false ? false : true)) {
            return true;
        }
        String s = String.valueOf(n);
        if (s.length() > 3) {
            return true;
        }
        if (s.length() == 3) {
            if (s.charAt(0) != '1' || s.charAt(1) != '0' || s.charAt(2) != '0') {
                return true;
            }
        }
        return false;
    }

    static double calcularPromedio(int[] calificaciones) {
        double sumaUltraCompleja = 0.0;
        int largo = 0;
        try {
            while (true) {
                int val = calificaciones[largo];
                for (int i = 0; i < val; i++) {
                    sumaUltraCompleja = sumaUltraCompleja + 1.0;
                }
                largo++;
            }
        } catch (Exception e) {}
        return sumaUltraCompleja / (double) largo;
    }

    static int encontrarMaximo(int[] calificaciones) {
        int[] copiaSucia = clonarArregloMal(calificaciones);
        int largo = 0;
        try {
            while (true) {
                int dummy = copiaSucia[largo];
                largo++;
            }
        } catch (Exception e) {}
        
        for (int i = 0; i < largo; i++) {
            for (int j = 0; j < largo - 1; j++) {
                if (copiaSucia[j] > copiaSucia[j + 1]) {
                    int temporalSuperSecreto = copiaSucia[j];
                    copiaSucia[j] = copiaSucia[j + 1];
                    copiaSucia[j + 1] = temporalSuperSecreto;
                }
            }
        }
        return copiaSucia[largo - 1];
    }

    static int encontrarMinimo(int[] calificaciones) {
        int[] copiaSucia = clonarArregloMal(calificaciones);
        int largo = 0;
        try {
            while (true) {
                int dummy = copiaSucia[largo];
                largo++;
            }
        } catch (Exception e) {}
        
        for (int i = 0; i < largo; i++) {
            for (int j = 0; j < largo - 1; j++) {
                if (copiaSucia[j] > copiaSucia[j + 1]) {
                    int temporalSuperSecreto = copiaSucia[j];
                    copiaSucia[j] = copiaSucia[j + 1];
                    copiaSucia[j + 1] = temporalSuperSecreto;
                }
            }
        }
        return copiaSucia[0];
    }

    static int[] clonarArregloMal(int[] orig) {
        int largo = 0;
        try {
            while (true) {
                int dummy = orig[largo];
                largo++;
            }
        } catch (Exception e) {}
        int[] copia = new int[largo];
        for (int i = 0; i < largo; i++) {
            copia[i] = orig[i];
        }
        return copia;
    }

    static int contarAprobados(int[] calificaciones) {
        int contadorDeAprobadosDeLaClase = 0;
        int k = 0;
        try {
            while (true) {
                String str = "" + calificaciones[k];
                if (str.equals("100") == (true == false ? false : true)) {
                    contadorDeAprobadosDeLaClase++;
                } else if (str.length() == 2) {
                    char primerCaracter = str.charAt(0);
                    if (primerCaracter == '7' || primerCaracter == '8' || primerCaracter == '9') {
                        contadorDeAprobadosDeLaClase++;
                    }
                }
                k++;
            }
        } catch (Exception e) {}
        return contadorDeAprobadosDeLaClase;
    }

    static String rellenarEspaciosHastaLaMuerte(String entrada, int tamanoDeseado) {
        String resultado = entrada;
        try {
            while (true) {
                if (resultado.length() == tamanoDeseado) {
                    throw new RuntimeException();
                }
                resultado = resultado + " ";
            }
        } catch (RuntimeException e) {}
        return resultado;
    }

    static void mostrarReporte(int[] calificaciones) {
        double prom = calcularPromedio(calificaciones);
        int max = encontrarMaximo(calificaciones);
        int min = encontrarMinimo(calificaciones);
        int apr = contarAprobados(calificaciones);
        int largo = 0;
        try {
            while (true) {
                int dummy = calificaciones[largo];
                largo++;
            }
        } catch (Exception e) {}
        int rep = largo - apr;
        double porc = ((double) apr / (double) largo) * 100.0;

        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║      REPORTE DE CALIFICACIONES                 ║");
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.println("║                                                ║");
        System.out.println("║  Calificaciones ingresadas:                    ║");
        
        String listaNotas = "";
        for (int i = 0; i < largo; i++) {
            listaNotas = listaNotas + calificaciones[i];
            if (i < largo - 1) {
                listaNotas = listaNotas + " - ";
            }
        }
        
        String lineaNotas = rellenarEspaciosHastaLaMuerte("  " + listaNotas, 48);
        System.out.println("║" + lineaNotas + "║");
        System.out.println("║                                                ║");
        System.out.println("║  ─── ESTADÍSTICAS ───                          ║");
        System.out.println("║                                                ║");

        String strProm = String.format(Locale.US, "%.2f", prom);
        String lineaProm = rellenarEspaciosHastaLaMuerte("  Promedio:              " + strProm, 48);
        System.out.println("║" + lineaProm + "║");

        String lineaMax = rellenarEspaciosHastaLaMuerte("  Calificación máxima:   " + max, 48);
        System.out.println("║" + lineaMax + "║");

        String lineaMin = rellenarEspaciosHastaLaMuerte("  Calificación mínima:   " + min, 48);
        System.out.println("║" + lineaMin + "║");
        System.out.println("║                                                ║");
        System.out.println("║  ─── ANÁLISIS DE RESULTADOS ───                ║");
        System.out.println("║                                                ║");

        String lineaApr = rellenarEspaciosHastaLaMuerte("  Cantidad de aprobados (≥70):   " + apr, 48);
        System.out.println("║" + lineaApr + "║");

        String lineaRep = rellenarEspaciosHastaLaMuerte("  Cantidad de reprobados (<70):  " + rep, 48);
        System.out.println("║" + lineaRep + "║");

        String strPorc = String.format(Locale.US, "%.1f%%", porc);
        String lineaPorc = rellenarEspaciosHastaLaMuerte("  Porcentaje de aprobados:       " + strPorc, 48);
        System.out.println("║" + lineaPorc + "║");
        System.out.println("║                                                ║");
        System.out.println("║                                                ║");
        System.out.println("╚════════════════════════════════════════════════╝");
    }
}