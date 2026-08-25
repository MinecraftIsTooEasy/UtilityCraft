package com.inf1nlty.utilitycraft.item.armor;

import net.minecraft.*;

import java.util.List;

public interface IHeavyArmor {

    int EXTRA_MATERIAL_PROTECTION = 2;
    double MOVEMENT_SPEED_PENALTY = -0.025D;

    default int getHeavyArmorMaterialProtection(int materialProtection) {
        return materialProtection + EXTRA_MATERIAL_PROTECTION;
    }

    static int getHeavyArmorPieceCount(EntityLivingBase entity) {
        ItemStack[] wornItems = entity.getWornItems();
        if (wornItems == null || wornItems.length < 4) {
            return 0;
        }

        int heavyArmorPieces = 0;
        for (int i = 0; i < 4; i++) {
            ItemStack stack = wornItems[i];
            if (stack != null && stack.getItem() instanceof IHeavyArmor) {
                heavyArmorPieces++;
            }
        }

        return heavyArmorPieces;
    }

    static boolean hasFullSet(EntityLivingBase entity) {
        return getHeavyArmorPieceCount(entity) == 4;
    }

    static float applyMovementSpeedPenalty(EntityLivingBase entity, float originalSpeed) {
        int heavyArmorPieces = getHeavyArmorPieceCount(entity);
        if (heavyArmorPieces == 0) {
            return originalSpeed;
        }

        double multiplier = Math.pow(1.0D + MOVEMENT_SPEED_PENALTY, heavyArmorPieces);
        return (float) (originalSpeed * Math.max(0.0D, multiplier));
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    default void addHeavyArmorInformation(List info) {
        info.add(StatCollector.translateToLocal("item.utilitycraft.heavy_armor.desc"));
    }
}
