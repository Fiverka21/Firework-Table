package com.sirsquidly.firework_table.registry;

import com.sirsquidly.firework_table.FireworkTable;
import com.sirsquidly.firework_table.block.FireworkTableBlock;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(FireworkTable.MOD_ID, Registries.BLOCK);
    public static final RegistrySupplier<Block> FIREWORK_TABLE = BLOCKS.register("firework_table", () ->
            new FireworkTableBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.5F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    private ModBlocks() {}
}
