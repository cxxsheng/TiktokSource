package com.bytedance.live.layout;

import X.C17F9;
import android.graphics.RectF;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LayoutContext {
    public final AdjustBase LIZ;
    public final LayoutScale LIZIZ;
    public final LayoutAlign LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final RectF LJI;
    public final LayoutStrategy LJII;
    public final RectF LJIIIIZZ;
    public final int LJIIIZ;
    public final Lazy LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;

    public LayoutContext(C17F9 layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        this.LIZ = layoutParams.LIZ;
        this.LIZIZ = layoutParams.LIZIZ;
        this.LIZJ = layoutParams.LIZJ;
        this.LIZLLL = layoutParams.LIZLLL;
        this.LJ = layoutParams.LJ;
        this.LJFF = layoutParams.LJFF;
        this.LJI = layoutParams.LJI;
        this.LJII = layoutParams.LJII;
        this.LJIIIIZZ = layoutParams.LJIIIIZZ;
        this.LJIIIZ = layoutParams.LJIIJJI;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 99));
        this.LJIIJJI = layoutParams.LJIIIZ;
        this.LJIIL = layoutParams.LJIIJ;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 101));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 90));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 100));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 98));
    }
}
