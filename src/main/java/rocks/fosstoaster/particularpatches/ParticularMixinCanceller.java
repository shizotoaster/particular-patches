package rocks.fosstoaster.particularpatches;

import com.bawnorton.mixinsquared.api.MixinCanceller;

import java.util.List;

public class ParticularMixinCanceller implements MixinCanceller {
    @Override
    public boolean shouldCancel(List<String> targetClassNames, String mixinClassName) {
        return mixinClassName.equals("com.chailotl.particular.mixin.InjectFlowableFluid");
    }
}
