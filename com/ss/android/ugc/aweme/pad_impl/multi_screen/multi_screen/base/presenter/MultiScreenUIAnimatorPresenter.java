package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.presenter;

import X.InterpolatorC2369291Hi8;
import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.NewPadMultiScreenDrawerLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class MultiScreenUIAnimatorPresenter {
    public final NewPadMultiScreenDrawerLayout LIZ;
    public final Lazy LIZIZ;
    public final OverScroller LIZJ;

    public MultiScreenUIAnimatorPresenter(Context context, NewPadMultiScreenDrawerLayout drawerLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawerLayout, "drawerLayout");
        this.LIZ = drawerLayout;
        InterpolatorC2369291Hi8 interpolatorC2369291Hi8 = new Interpolator() { // from class: X.1Hi8
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 163));
        this.LIZJ = new OverScroller(context, interpolatorC2369291Hi8);
    }
}
