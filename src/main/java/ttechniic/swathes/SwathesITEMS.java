package ttechniic.swathes;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.Registries;

import java.util.function.Function;

import static net.minecraft.core.component.DataComponents.MAX_STACK_SIZE;


public class SwathesITEMS {

    public static final Item REBAR_SPEAR = register(
            SwathesITEMIDS.REBAR_SPEAR,
            Item::new,
            new Item.Properties().stacksTo(1)
    );


    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        Item item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static void initialize(){
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register((creativeTab) -> creativeTab.accept(SwathesITEMS.REBAR_SPEAR));
    }
}
