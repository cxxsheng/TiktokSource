package com.ss.android.ugc.aweme.feed.quick.presenter.photos;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class TagViewConfig {
    public final Context LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;

    public float LJI() {
        return this.LIZIZ;
    }

    public float LJII() {
        return this.LIZJ;
    }

    public boolean LJIIJJI() {
        return this.LIZLLL;
    }

    public float LIZIZ() {
        return ((Number) this.LJIIIIZZ.getValue()).floatValue();
    }

    public float LIZJ() {
        return ((Number) this.LJIIIZ.getValue()).floatValue();
    }

    public float LIZLLL() {
        return ((Number) this.LJII.getValue()).floatValue();
    }

    public float LJ() {
        return ((Number) this.LJIIJ.getValue()).floatValue();
    }

    public float LJFF() {
        return ((Number) this.LJIIJJI.getValue()).floatValue();
    }

    public int LJIIIIZZ() {
        return ((Number) this.LJFF.getValue()).intValue();
    }

    public int LJIIIZ() {
        return ((Number) this.LJI.getValue()).intValue();
    }

    public int LJIIJ() {
        return ((Number) this.LJIIL.getValue()).intValue();
    }

    public void LJIIL(boolean z) {
        this.LIZLLL = z;
    }

    public final float LIZ(float f) {
        return this.LIZ.getResources().getDisplayMetrics().scaledDensity * f;
    }

    public TagViewConfig(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = 12.0f;
        this.LIZJ = 12.0f;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 433));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 430));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 431));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 427));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 425));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 426));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 428));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 429));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 432));
    }
}
