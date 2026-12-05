package com.inf1nlty.utilitycraft;

import com.google.common.eventbus.Subscribe;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import net.xiaoyu233.fml.reload.event.EnchantmentRegistryEvent;
import net.xiaoyu233.fml.reload.event.MITEEvents;

public class UCPreLaunch implements PreLaunchEntrypoint {

    @Override
    public void onPreLaunch() {
        MITEEvents.MITE_EVENT_BUS.register(this);
    }

    @Subscribe
    public void onEnchantmentRegister(EnchantmentRegistryEvent event) {
        UCEnchantments.registerEnchantments(event);
    }
}
