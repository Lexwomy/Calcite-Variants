package lexwomy.calcitevariants.mixin;

import static lexwomy.calcitevariants.CalciteVariants.*;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.resources.*;
import net.minecraft.server.packs.resources.Resource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ResourceManagerRegistryLoadTask.class)
public class RejectVerticalCalciteSlabDataMixin<T> {
  @Inject(
      method = "lambda$load$2",
      at =
          @At(
              value = "INVOKE",
              target = "Ljava/util/function/Function;apply(Ljava/lang/Object;)Ljava/lang/Object;"),
      cancellable = true)
  private void rejectVerticalCalciteSlabData(
      FileToIdConverter lister,
      RegistryOps ops,
      Identifier resourceId,
      Resource thunk,
      CallbackInfoReturnable<?> cir,
      @Local(name = "elementKey") ResourceKey<T> elementKey) {
    if (!hasVerticalSlabDependency
        && VERTICAL_CALCITE_SLAB_RESOURCE_KEYS.stream().anyMatch(elementKey::equals)) {
      LOGGER.info("Rejected {}", elementKey);
      cir.cancel();
    }
  }
}
