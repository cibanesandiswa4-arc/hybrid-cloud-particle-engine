public class Particle {
    public final int id;
    public double x, y;
    public double vx, vy;
    public double energy;
    public final double radius;

    public Particle(int id, double x, double y, double vx, double vy, double energy, double radius) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
        this.energy = energy;
        this.radius = radius;
    }

    public void update(double dt) {
        x += vx * dt;
        y += vy * dt;

        // simple thermal decay
        energy *= 0.999;
    }
}