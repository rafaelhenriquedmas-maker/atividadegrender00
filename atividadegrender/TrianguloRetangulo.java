public class TrianguloRetangulo {
    public double c1;
    public double c2;
    public double h;

    public double CalculaHipotenusa(double c1, double c2) {
        this.c1 = c1;
        this.c2 = c2;
        this.h = Math.sqrt(Math.pow(c1, 2) + Math.pow(c2, 2));
        return this.h;
    }

    public double CalculaArea(double c1, double c2) {
        this.c1 = c1;
        this.c2 = c2;
        return (c1 * c2) / 2.0;
    }
}