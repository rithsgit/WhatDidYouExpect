package whatdidyouexpect.particle;

import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

public class ParticleSpawner {

    public static void spawnOPParticles(ServerWorld world, BlockPos pos) {

        double cx = pos.getX() + 0.5;
        double cy = pos.getY();
        double cz = pos.getZ() + 0.5;

        world.spawnParticles(ParticleTypes.NAUTILUS,
                cx, cy + 0.5, cz, 20, 0.6, 0.1, 0.6, 0.1);

        world.spawnParticles(ParticleTypes.TOTEM_OF_UNDYING,
                cx, cy + 1.1, cz, 50, 0.35, 0.4, 0.35, 0.15);

        world.spawnParticles(ParticleTypes.END_ROD,
                cx, cy + 1.0, cz, 25, 0.25, 1.0, 0.25, 0.04);

        world.spawnParticles(ParticleTypes.ENCHANT,
                cx, cy + 1.2, cz, 35, 0.5, 0.5, 0.5, 0.2);
    }

    public static void spawnUnluckyParticles(ServerWorld world, BlockPos pos) {

        double cx = pos.getX() + 0.5;
        double cy = pos.getY();
        double cz = pos.getZ() + 0.5;

        world.spawnParticles(ParticleTypes.LARGE_SMOKE,
                cx, cy + 0.5, cz, 30, 0.5, 0.3, 0.5, 0.02);

        world.spawnParticles(ParticleTypes.ASH,
                cx, cy + 1.5, cz, 40, 0.6, 0.5, 0.6, 0.05);

        world.spawnParticles(ParticleTypes.ANGRY_VILLAGER,
                cx, cy + 1.2, cz, 8, 0.4, 0.3, 0.4, 0.1);
    }
}