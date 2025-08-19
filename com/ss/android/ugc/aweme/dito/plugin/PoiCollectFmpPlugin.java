package com.ss.android.ugc.aweme.dito.plugin;

import X.C863503Iw;
import android.view.View;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiCollectFmpPlugin extends AbsDitoFmpPlugin {
    @Override // com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin
    public final void LJIJI(View findDecorView) {
        Intrinsics.checkNotNullParameter(findDecorView, "findDecorView");
    }

    @Override // com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin, com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LIZ().LJJIJIIJI().observeForever(new C863503Iw(new ALambdaS921S0100000_37(this, 361)));
    }
}
