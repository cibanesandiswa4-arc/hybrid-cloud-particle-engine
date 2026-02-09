import java.util.List;

public class CollisionManager {

    public void handleCollisions(List<Particle> particles) {
        for (int i = 0; i < particles.size(); i++) {
            for (int j = i + 1; j < particles.size(); j++) {
                Particle a = particles.get(i);
                Particle b = particles.get(j);

                double dx = a.x - b.x;
                double dy = a.y - b.y;
                double dist2 = dx * dx + dy * dy;
                double minDist = a.radius + b.radius;

                if (dist2 < minDist * minDist) {
                    resolveCollision(a, b);
                }
            }
        }
    }

    private void resolveCollision(Particle a, Particle b) {
        // Exchange momentum (very simplified)
        double tempVx = a.vx;
        double tempVy = a.vy;

        a.vx = b.vx;
        a.vy = b.vy;

        b.vx = tempVx;
        b.vy = tempVy;

        // Thermalisation
        double avgEnergy = 0.5 * (a.energy + b.energy);
        a.energy = avgEnergy * 0.98;
        b.energy = avgEnergy * 0.98;
    }
}
