package com.bytedance.ies.ugc.aweme.hunter.jsbmethod;

import X.C1289940jYz;
import X.C20325414Yf;
import android.view.Choreographer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class HunterFpsMonitor {
    public final Choreographer LIZ;
    public final int LIZIZ;
    public volatile boolean LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public final float LJI;
    public C20325414Yf LJII;
    public final Lazy LJIIIIZZ;

    public HunterFpsMonitor() {
        Choreographer choreographer = Choreographer.getInstance();
        Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance(...)");
        this.LIZ = choreographer;
        this.LIZIZ = 1000000;
        this.LJI = C1289940jYz.LIZ;
        this.LJII = new C20325414Yf(0);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 28));
    }
}
