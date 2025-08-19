package com.bytedance.locallife.host.poi.plugin.poi.nearby;

import X.C1906380zbF;
import X.C2401111IsM;
import X.InterfaceC1917900ztp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiBusinessNearbyLifecycleEventPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        InterfaceC1917900ztp interfaceC1917900ztpLLJLL;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (Intrinsics.areEqual(LJI().B.get("life_mall_sub_page"), ProfileManager.VERSION) && (interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL()) != null) {
            interfaceC1917900ztpLLJLL.j51(NearbyHalfType.POI_HALF);
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        InterfaceC1917900ztp interfaceC1917900ztpLLJLL;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (Intrinsics.areEqual(LJI().B.get("life_mall_sub_page"), ProfileManager.VERSION) && (interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL()) != null) {
            interfaceC1917900ztpLLJLL.Ff0(NearbyHalfType.POI_HALF);
        }
    }
}
