package com.bytedance.locallife.aweme.groupon.bizmodule.common.preload;

import X.InterfaceC1002360c59;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.service.IETKitService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyC2GeckoPreloadService implements IETKitService {
    public static volatile NearbyC2GeckoPreloadService LIZ;

    public static NearbyC2GeckoPreloadService LIZIZ() {
        if (LIZ == null) {
            synchronized (NearbyC2GeckoPreloadService.class) {
                if (LIZ == null) {
                    LIZ = new NearbyC2GeckoPreloadService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.service.IETKitService
    public final List<InterfaceC1002360c59> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1002360c59() { // from class: X.02ug
            @Override // X.InterfaceC1002360c59
            public final void LIZ(Context context, C1002320c55 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                C909303aC.LIZ();
            }
        });
    }
}
