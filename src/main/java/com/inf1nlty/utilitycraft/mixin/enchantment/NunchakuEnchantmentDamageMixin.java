package com.inf1nlty.utilitycraft.mixin.enchantment;

import com.inf1nlty.utilitycraft.item.nunchaku.ItemNunchaku;
import net.minecraft.EnchantmentDamage;
import net.minecraft.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = EnchantmentDamage.class, priority = 999)
public class NunchakuEnchantmentDamageMixin {

    @Inject(method = "canEnchantItem", at = @At("HEAD"), cancellable = true)
    private void utilitycraft$allowNunchaku(Item item, CallbackInfoReturnable<Boolean> cir) {
        if (item instanceof ItemNunchaku) {
            cir.setReturnValue(true);
        }
    }
}
