package dev.tr7zw.entityculling.mixin;

import org.spongepowered.asm.mixin.*;
//? if >= 1.19.4 {
import org.spongepowered.asm.mixin.gen.*;
import net.minecraft.world.entity.*;

@Mixin(Display.class)
public interface DisplayAccessor {

    @Invoker
    public void invokeSetWidth(float f);

    @Invoker
    public void invokeSetHeight(float f);

}
//? } else {

/*@Mixin(targets = "net.minecraft.client.Minecraft") // dummy for older versions, Display entities were added in 1.19.4
public class DisplayAccessor {}
*///? }
