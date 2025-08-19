package com.ss.android.ugc.aweme.poidetail.container.plugin.perf;

import X.C095M;
import X.C1180380giH;
import X.C1299540joT;
import X.C1906430zbK;
import com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiPerfAsyncInflaterPlugin extends PoiDetailBizContainerPlugin {
    public final C1299540joT d = new C1299540joT();

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        C095M c095m;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Object obj = LJ().z.get("ability_provider");
        if ((obj instanceof C095M) && (c095m = (C095M) obj) != null) {
            c095m.LIZ();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1299540joT c1299540joT = this.d;
        C1180380giH c1180380giH = c1299540joT.LIZ;
        if (c1180380giH != null) {
            c1180380giH.LJFF();
        }
        c1299540joT.LIZ = null;
    }
}
