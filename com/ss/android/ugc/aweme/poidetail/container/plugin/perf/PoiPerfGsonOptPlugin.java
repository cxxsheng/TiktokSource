package com.ss.android.ugc.aweme.poidetail.container.plugin.perf;

import X.C095M;
import X.C1906430zbK;
import com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiPerfGsonOptPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        C095M c095m;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Object obj = LJ().z.get("ability_provider");
        if ((obj instanceof C095M) && (c095m = (C095M) obj) != null) {
            c095m.LIZ();
        }
    }
}
