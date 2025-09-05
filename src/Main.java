// Interface Figura
interface Figura {
    double calcularArea();
    double calcularPerimetro();
}

// Clase Cuadrado que implementa Figura
class Cuadrado implements Figura {
    private double lado;

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * lado;
    }

    public double getLado() {
        return lado;
    }
}

// Clase Circulo que implementa Figura
class Circulo implements Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    public double getRadio() {
        return radio;
    }
}

// Clase principal para probar
class Main {
    public static void main(String[] args) {
        Figura f1 = new Cuadrado(4);
        Figura f2 = new Circulo(3);

        System.out.println("Área cuadrado: " + f1.calcularArea());
        System.out.println("Área círculo: " + f2.calcularArea());

        // Pruebas adicionales
        System.out.println("\n--- Información completa ---");
        System.out.println("Cuadrado (lado = 4):");
        System.out.println("  Área: " + f1.calcularArea());
        System.out.println("  Perímetro: " + f1.calcularPerimetro());

        System.out.println("\nCírculo (radio = 3):");
        System.out.println("  Área: " + f2.calcularArea());
        System.out.println("  Perímetro: " + f2.calcularPerimetro());
    }
}