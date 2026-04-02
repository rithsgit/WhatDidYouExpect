package whatdidyouexpect;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateManager;

import java.util.HashSet;
import java.util.Set;

public class RolledChestState extends PersistentState {

    private static final String STATE_KEY = "whatdidyouexpect_rolled";
    private static final Type<RolledChestState> TYPE = new Type<>(
        RolledChestState::new,
        (nbt, registries) -> fromNbt(nbt),
        null
    );

    private final Set<String> rolledChests = new HashSet<>();

    public static RolledChestState get(ServerWorld world) {
        PersistentStateManager manager = world.getPersistentStateManager();
        return manager.getOrCreate(TYPE, STATE_KEY);
    }

    public boolean hasBeenRolled(String key) {
        return rolledChests.contains(key);
    }

    public void markRolled(String key) {
        rolledChests.add(key);
        markDirty();
    }

    public static RolledChestState fromNbt(NbtCompound nbt) {
        RolledChestState state = new RolledChestState();
        NbtList list = nbt.getList("rolled", 8);
        for (int i = 0; i < list.size(); i++) {
            state.rolledChests.add(list.getString(i));
        }
        return state;
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        NbtList list = new NbtList();
        for (String key : rolledChests) {
            list.add(NbtString.of(key));
        }
        nbt.put("rolled", list);
        return nbt;
    }
}