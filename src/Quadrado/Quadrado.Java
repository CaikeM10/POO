public class Main {
    public static void main(String[] args) {
        
        Quadrado meuQuadrado = new Quadrado();

        meuQuadrado.setLado(1.5);

        double areaDoQuadrado = meuQuadrado.area();

        System.out.println("A área do quadrado é: " + areaDoQuadrado);
    }
}