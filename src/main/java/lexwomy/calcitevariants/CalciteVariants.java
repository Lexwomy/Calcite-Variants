package lexwomy.calcitevariants;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CalciteVariants implements ModInitializer {
  public static final String MOD_ID = "calcite_variants";
  public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
  // De-register calcite variants so addAlias will rewrite the calcite variants to vanilla and vertical slab namespace

  @Override
  public void onInitialize() {
    // This code runs as soon as Minecraft is in a mod-load-ready state.
    // However, some things (like resources) may still be uninitialized.
    // Proceed with mild caution.

    // Automatically port all existing calcite
    BuiltInRegistries.BLOCK.addAlias(
        identifier("calcite_vertical_slab"),
        Identifier.fromNamespaceAndPath("vertical_slabs", "vertical_calcite_slab"));
    BuiltInRegistries.BLOCK.addAlias(
        identifier("vertical_calcite_slab"),
        Identifier.fromNamespaceAndPath("vertical_slabs", "vertical_calcite_slab"));
    BuiltInRegistries.BLOCK.addAlias(
        identifier("calcite_slab"), Identifier.withDefaultNamespace("calcite_slab"));
    BuiltInRegistries.BLOCK.addAlias(
        identifier("calcite_stairs"), Identifier.withDefaultNamespace("calcite_stairs"));
    BuiltInRegistries.BLOCK.addAlias(
        identifier("calcite_wall"), Identifier.withDefaultNamespace("calcite_wall"));

    BuiltInRegistries.ITEM.addAlias(
        identifier("calcite_vertical_slab"),
        Identifier.fromNamespaceAndPath("vertical_slabs", "vertical_calcite_slab"));
    BuiltInRegistries.ITEM.addAlias(
        identifier("vertical_calcite_slab"),
        Identifier.fromNamespaceAndPath("vertical_slabs", "vertical_calcite_slab"));
    BuiltInRegistries.ITEM.addAlias(
        identifier("calcite_slab"), Identifier.withDefaultNamespace("calcite_slab"));
    BuiltInRegistries.ITEM.addAlias(
        identifier("calcite_stairs"), Identifier.withDefaultNamespace("calcite_stairs"));
    BuiltInRegistries.ITEM.addAlias(
        identifier("calcite_wall"), Identifier.withDefaultNamespace("calcite_wall"));
    LOGGER.info("Calcite variant aliases registered!");
  }

  public static Identifier identifier(String path) {
    return Identifier.fromNamespaceAndPath(MOD_ID, path);
  }
}
