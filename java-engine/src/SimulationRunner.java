import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class SimulationRunner {

    public static void main(String[] args) throws Exception {
        ParticleSystem system = new ParticleSystem(2000);
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        for (int step = 0; step < 100; step++) {
            system.step(0.01);

            Map<String, Object> snapshot = new HashMap<>();
            snapshot.put("step", step);
            snapshot.put("particles", system.getParticles());

            mapper.writeValue(
                    new File("sim_data_batch_" + step + ".json"),
                    snapshot
            );
        }

        System.out.println("Simulation complete.");
    }
}
