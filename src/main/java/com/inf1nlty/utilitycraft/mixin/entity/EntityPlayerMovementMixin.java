package com.inf1nlty.utilitycraft.mixin.entity;

import com.inf1nlty.utilitycraft.item.armor.IHeavyArmor;
import net.minecraft.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityPlayer.class)
public class EntityPlayerMovementMixin {

    @Inject(method = "getAIMoveSpeed", at = @At("RETURN"), cancellable = true)
    private void utilitycraft$applyHeavyArmorMovementPenalty(CallbackInfoReturnable<Float> cir) {
        EntityPlayer player = (EntityPlayer) (Object) this;
        cir.setReturnValue(IHeavyArmor.applyMovementSpeedPenalty(player, cir.getReturnValue()));
    }
}
