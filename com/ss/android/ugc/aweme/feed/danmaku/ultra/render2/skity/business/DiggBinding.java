package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business;

import X.C0XBV;
import X.C848720XBb;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes14.dex */
public final class DiggBinding {
    public final C0XBV LIZ;
    public final boolean LIZIZ;
    public final DiggCell LIZJ;
    public final DiggCountTextCell LIZLLL;

    public final void LIZ(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        C0XBV c0xbv = this.LIZ;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.combine(c0xbv.LIZIZ, c0xbv.LIZLLL, new DiggBinding$bind$1(null)), new DiggBinding$bind$2(this, null)), scope);
    }

    public DiggBinding(C0XBV vm, C848720XBb root, boolean z) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ = vm;
        this.LIZIZ = z;
        this.LIZJ = (DiggCell) root.LIZJ(R.id.if_);
        this.LIZLLL = (DiggCountTextCell) root.LIZJ(R.id.if__res_0x7f0a3a82);
    }
}
