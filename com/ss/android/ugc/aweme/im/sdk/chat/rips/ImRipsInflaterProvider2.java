package com.ss.android.ugc.aweme.im.sdk.chat.rips;

import X.C0WP6;
import X.C1867020yZl;
import X.InterfaceC1728110uxi;
import X.InterfaceC1867010yZk;
import X.InterfaceC834820WiD;
import android.content.Context;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImRipsInflaterProvider2 implements InterfaceC1867010yZk {
    public final InterfaceC1728110uxi LIZ;
    public final Context LIZIZ;

    @Override // X.InterfaceC1867010yZk
    public final InterfaceC834820WiD LIZ() {
        return new C1867020yZl(new C0WP6(new ALambdaS867S0100000_36(this, 438)), this.LIZ.LJ());
    }

    public ImRipsInflaterProvider2(Context hostContext, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.LIZ = ripsContext;
        this.LIZIZ = hostContext;
    }
}
