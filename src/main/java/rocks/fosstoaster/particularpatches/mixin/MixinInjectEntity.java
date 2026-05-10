package rocks.fosstoaster.particularpatches.mixin;

import com.bawnorton.mixinsquared.TargetHandler;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Collection;
import java.util.Collections;

/*
 * Fix by HyperSpeeed
 * https://github.com/Chailotl/particular/pull/51
 * */

@Mixin(value = Entity.class, priority = 1500)
public class MixinInjectEntity {
    @TargetHandler(
            mixin = "com.chailotl.particular.mixin.InjectEntity",
            name = "waterParticles",
            prefix = "handler"
    )
    @Redirect(
            method = "@MixinSquared:Handler",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/Collections;max(Ljava/util/Collection;)Ljava/lang/Object;"
            )
    )
    @SuppressWarnings({"rawtypes", "unchecked"})
    private Object fixSplashNSE(Collection collection) {
        return collection.isEmpty() ? 0.0 : Collections.max(collection);
    }
}
