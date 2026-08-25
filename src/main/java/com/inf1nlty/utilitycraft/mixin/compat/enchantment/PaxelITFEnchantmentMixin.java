package com.inf1nlty.utilitycraft.mixin.compat.enchantment;

import com.inf1nlty.utilitycraft.item.paxel.IPaxel;
import net.minecraft.Enchantment;
import net.minecraft.Item;
import net.oilcake.mitelros.enchantment.EnchantmentAbsorb;
import net.oilcake.mitelros.enchantment.EnchantmentMelting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(value = {EnchantmentAbsorb.class, EnchantmentMelting.class}, remap = false, priority = 999)
public class PaxelITFEnchantmentMixin {

    @Inject(method = "canEnchantItem", at = @At("HEAD"), cancellable = true)
    private void utilitycraft$allowPaxel(Item item, CallbackInfoReturnable<Boolean> cir) {
        if (item instanceof IPaxel) {
            cir.setReturnValue(true);
        }
    }
}
