package com.ss.android.ugc.aweme.hotspot.ui;

import X.C19PF;
import android.view.ViewStub;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class HotSpotBrandViewHolder implements C19PF {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public HotSpotBrandViewHolder(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(viewStub, 473));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 391));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 390));
    }
}
