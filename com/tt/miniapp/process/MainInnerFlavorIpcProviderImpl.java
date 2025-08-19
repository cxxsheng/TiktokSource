package com.tt.miniapp.process;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocation;
import com.bytedance.bdp.serviceapi.hostimpl.location.BdpHostLocationService;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class MainInnerFlavorIpcProviderImpl implements MainInnerFlavorIpcProvider {
    @Override // com.tt.miniapp.process.MainInnerFlavorIpcProvider
    public BdpLocation getHostLocation() {
        BdpLocation location = ((BdpHostLocationService) BdpManager.getInst().getService(BdpHostLocationService.class)).getLocation();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHostLocation impl:");
        sb.append(location);
        BdpLogger.i("MainInnerFlavorIpcProviderImpl", StringBuilderCache.release(sb));
        return location;
    }
}
