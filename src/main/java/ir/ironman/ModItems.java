package ir.ironman;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.eventbus.api.IEventBus;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, IronManPersian.MODID);
    public static final RegistryObject<Item> MARK1_CORE = ITEMS.register("mark1_core",
        () -> new Item(new Item.Properties()));
    public static void register(IEventBus bus) { ITEMS.register(bus); }
}
