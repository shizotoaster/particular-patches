package rocks.fosstoaster.particularpatches.mixin.amendments;

import com.chailotl.particular.Main;
import com.chailotl.particular.mixin.InvokerLivingEntity;
import net.mehvahdjukaar.amendments.common.block.DirectionalCakeBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DirectionalCakeBlock.class)
public class MixinDirectionalCakeBlock {
    @Inject(method = "eatSliceD", at = @At("TAIL"))
    private static void makeSounds(WorldAccess level, BlockPos pos, BlockState state, PlayerEntity player, Direction dir, CallbackInfoReturnable<ActionResult> cir) {
        if (!Main.CONFIG.cakeEatingParticles()) return;

        ItemStack cake = Items.CAKE.getDefaultStack();
        player.playSound(player.getEatSound(cake), 1f, 1f);
        ((InvokerLivingEntity) player).spawnParticles(cake, 5);
    }
}
