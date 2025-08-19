package com.ss.android.ugc.aweme.platform.collect.base.defaults;

import X.InterfaceC1341740kuX;
import android.animation.AnimatorSet;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CollectIconAnimator implements ICollectIconAnimator {
    public final View LIZ;
    public final Lazy LIZIZ;
    public InterfaceC1341740kuX LIZJ;

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.ICollectIconAnimator
    public final void LJLJJI() {
        ((AnimatorSet) this.LIZIZ.getValue()).cancel();
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.ICollectIconAnimator
    public final void LJLJJL() {
        LJLJJI();
        ((AnimatorSet) this.LIZIZ.getValue()).start();
    }

    public CollectIconAnimator(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 541));
    }
}
