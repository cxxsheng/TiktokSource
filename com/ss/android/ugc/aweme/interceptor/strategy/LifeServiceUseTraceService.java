package com.ss.android.ugc.aweme.interceptor.strategy;

import X.InterfaceC1002360c59;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.service.IETKitService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.interceptor.strategy.ILifeServiceUseTrace;
import com.ss.android.ugc.aweme.interceptor.strategy.LifeServiceUseTraceCore;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LifeServiceUseTraceService implements IETKitService {
    public static volatile LifeServiceUseTraceService LIZ;

    public static LifeServiceUseTraceService LIZIZ() {
        if (LIZ == null) {
            synchronized (LifeServiceUseTraceService.class) {
                if (LIZ == null) {
                    LIZ = new LifeServiceUseTraceService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.service.IETKitService
    public final List<InterfaceC1002360c59> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1002360c59() { // from class: X.02uf
            public final ILifeServiceUseTrace LIZ;

            {
                ILifeServiceUseTrace iLifeServiceUseTraceLIZJ;
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILifeServiceUseTrace.class, false);
                if (serviceFromMap != null) {
                    iLifeServiceUseTraceLIZJ = (ILifeServiceUseTrace) serviceFromMap;
                } else {
                    iLifeServiceUseTraceLIZJ = LifeServiceUseTraceCore.LIZJ();
                }
                Intrinsics.checkNotNullExpressionValue(iLifeServiceUseTraceLIZJ, "getService(...)");
                this.LIZ = iLifeServiceUseTraceLIZJ;
            }

            @Override // X.InterfaceC1002360c59
            public final void LIZ(Context context, C1002320c55 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                this.LIZ.LIZIZ();
            }
        });
    }
}
