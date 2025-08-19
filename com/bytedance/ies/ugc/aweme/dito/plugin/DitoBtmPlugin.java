package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C03HN;
import X.C1015870cQw;
import X.C1906430zbK;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoBtmPlugin extends AbsDitoLifeCyclePlugin {
    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        String strLJFF = C1015870cQw.LJFF(LIZIZ());
        if (strLJFF != null && strLJFF.length() != 0) {
            Intrinsics.checkNotNull(strLJFF);
            LIZ().LJIIJ().observeForever(new C03HN(new ALambdaS88S1000000_37(strLJFF, 10)));
        }
    }
}
