public class Equacao {
    public double a;
    public double b;
    public double c;
    public double delta;
    public double x1;
    public double x2;

    public double calculaDelta(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.delta = (b * b) - (4 * a * c);
        return this.delta;
    }

    public Double calculaX1() {
        if (this.a == 0 || this.delta < 0) {
            return null;
        }
        this.x1 = (-this.b + Math.sqrt(this.delta)) / (2 * this.a);
        return this.x1;
    }

    public Double calculaX2() {
        if (this.a == 0 || this.delta <= 0) {
            return null;
        }
        this.x2 = (-this.b - Math.sqrt(this.delta)) / (2 * this.a);
        return this.x2;
    }
}