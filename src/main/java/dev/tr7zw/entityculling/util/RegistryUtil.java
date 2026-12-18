package dev.tr7zw.entityculling.util;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntityType;

/**
 * Small indirection for the entity/block entity registries, since
 * BuiltInRegistries only exists from 1.19.3 onwards.
 */
public final class RegistryUtil {

    private RegistryUtil() {
    }

    public static net.minecraft.core.Registry<EntityType<?>> entityTypes() {
        //? if >= 1.19.3 {

        return net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE;
        //? } else {

        /*return net.minecraft.core.Registry.ENTITY_TYPE;
        *///? }
    }

    public static net.minecraft.core.Registry<BlockEntityType<?>> blockEntityTypes() {
        //? if >= 1.19.3 {

        return net.minecraft.core.registries.BuiltInRegistries.BLOCK_ENTITY_TYPE;
        //? } else {

        /*return net.minecraft.core.Registry.BLOCK_ENTITY_TYPE;
        *///? }
    }

}
