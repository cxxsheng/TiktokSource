package com.tt.miniapp.video.feature.supplier.impl;

import com.tt.miniapp.video.feature.supplier.IFeatureSupplier;

/* loaded from: classes30.dex */
public final class NetworkTypeFeatureSupplier implements IFeatureSupplier<Integer> {
    public static final NetworkTypeFeatureSupplier INSTANCE = new NetworkTypeFeatureSupplier();

    @Override // com.tt.miniapp.video.feature.supplier.IFeatureSupplier
    public String getKey() {
        return "network_type";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    @Override // com.tt.miniapp.video.feature.supplier.IFeatureSupplier
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Integer get(com.tt.miniapp.video.feature.FeatureContext r4) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService> r0 = com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService r0 = (com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService) r0
            java.lang.String r2 = r0.getNetType()
            if (r2 == 0) goto L67
            int r1 = r2.hashCode()
            r0 = 1653(0x675, float:2.316E-42)
            if (r1 == r0) goto L5d
            r0 = 1684(0x694, float:2.36E-42)
            if (r1 == r0) goto L53
            r0 = 1715(0x6b3, float:2.403E-42)
            if (r1 == r0) goto L49
            r0 = 1746(0x6d2, float:2.447E-42)
            if (r1 == r0) goto L3f
            r0 = 3649301(0x37af15, float:5.11376E-39)
            if (r1 != r0) goto L67
            java.lang.String r0 = "wifi"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L67
            r0 = 6
        L3a:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L3f:
            java.lang.String r0 = "5g"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L67
            r0 = 5
            goto L3a
        L49:
            java.lang.String r0 = "4g"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L67
            r0 = 4
            goto L3a
        L53:
            java.lang.String r0 = "3g"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L67
            r0 = 3
            goto L3a
        L5d:
            java.lang.String r0 = "2g"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L67
            r0 = 2
            goto L3a
        L67:
            r0 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.feature.supplier.impl.NetworkTypeFeatureSupplier.get(com.tt.miniapp.video.feature.FeatureContext):java.lang.Integer");
    }
}
