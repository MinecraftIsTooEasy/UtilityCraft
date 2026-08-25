package com.inf1nlty.utilitycraft.mixin.compat.enchantment;

import com.inf1nlty.utilitycraft.item.paxel.IPaxel;
import net.minecraft.Item;
import net.minecraft.ItemTool;
import net.minecraft.Material;
import cn.wensc.mitemod.extreme.item.enchantment.EnchantmentChain;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(value = EnchantmentChain.class, remap = false, priority = 999)
public class PaxelExtremeEnchantmentMixin {

    @Inject(method = "canEnchantItem", at = @At("HEAD"), cancellable = true)
    private void utilitycraft$allowPaxel(Item item, CallbackInfoReturnable<Boolean> cir) {
        if (item instanceof IPaxel
                && item instanceof ItemTool
                && ((ItemTool) item).getToolMaterial().durability >= Material.iron.durability) {
            cir.setReturnValue(true);
        }
    }
}
