package ttechniic.swathes;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class SwathesITEMIDS {

    public static final ResourceKey<Item> REBAR_SPEAR = create("rebar_spear");
    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, Swathes.id(name));
    }
}
