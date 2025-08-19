package com.bytedance.locallife.host.domino.plugin;

import X.C1259300ilZ;
import X.C1906380zbF;
import X.C1916040zqp;
import X.C1917430zt4;
import android.os.Bundle;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DominoTracePlugin extends AbsDitoLifeCyclePlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        long j;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Bundle bundle = lifeData.LIZ;
        if (bundle != null) {
            j = bundle.getLong("launch_timestamps");
        } else {
            j = 0;
        }
        C1917430zt4.LIZ(j);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1916040zqp fmpData) {
        C1259300ilZ c1259300ilZ;
        Intrinsics.checkNotNullParameter(fmpData, "fmpData");
        long j = fmpData.LIZLLL;
        ConcurrentHashMap<Long, C1259300ilZ> concurrentHashMap = C1917430zt4.LIZ;
        if (concurrentHashMap.containsKey(Long.valueOf(j)) && (c1259300ilZ = concurrentHashMap.get(Long.valueOf(j))) != null) {
            c1259300ilZ.LJIILLIIL();
        }
        C1917430zt4.LIZ(j);
    }
}
