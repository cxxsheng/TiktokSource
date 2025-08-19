package com.tt.miniapp.video.feature.supplier.impl;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.tt.miniapp.video.feature.FeatureContext;
import com.tt.miniapp.video.feature.supplier.IFeatureSupplier;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NetworkLevelFeatureSupplier implements IFeatureSupplier<Integer> {
    public static final NetworkLevelFeatureSupplier INSTANCE = new NetworkLevelFeatureSupplier();

    @Override // com.tt.miniapp.video.feature.supplier.IFeatureSupplier
    public String getKey() {
        return "network_level";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tt.miniapp.video.feature.supplier.IFeatureSupplier
    public Integer get(FeatureContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Integer.valueOf(((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).getNetQuality());
    }
}
