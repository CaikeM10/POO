public class Circunferenciaa {

    private double raio;

    public void setRaio(double raio) {
        if (raio < 0) {
            throw new RuntimeException("Raio inválido! O raio deve ser um valor positivo.");
        }
        this.raio = raio;
    }

    public double area() {
        return Math.PI * Math.pow(this.raio, 2);
    }
}
