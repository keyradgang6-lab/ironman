package ir.ironman;

import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid=IronManPersian.MODID, bus=Mod.EventBusSubscriber.Bus.MOD, value=net.minecraftforge.api.distmarker.Dist.CLIENT)
public class ClientKeys {
    public static KeyMapping SKILL_TREE;
    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) {
        SKILL_TREE = new KeyMapping("key.ironmanpersian.skilltree", GLFW.GLFW_KEY_K, "key.categories.ironmanpersian");
        event.register(SKILL_TREE);
    }
}
