package com.ss.android.ugc.aweme.ad.base.animatorkit.animator;

import X.C1398220mNd;
import android.animation.Animator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class BaseAnimator {
    public final int LIZ;
    public final Animator LIZIZ;
    public Object LIZJ;
    public Function1<? super Animator, Unit> LIZLLL;
    public Function1<? super Animator, Unit> LJ;
    public Function1<? super Animator, Unit> LJFF;
    public Function1<? super Animator, Unit> LJI;
    public Function1<? super Animator, Unit> LJII;
    public Function1<? super Animator, Unit> LJIIIIZZ;

    public BaseAnimator(int i, Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.LIZ = i;
        this.LIZIZ = animator;
        int i2 = C1398220mNd.LIZ;
        int i3 = C1398220mNd.LIZ;
        this.LIZLLL = AFLambdaS387S0000000_29.get$arr$(29);
        this.LJ = AFLambdaS387S0000000_29.get$arr$(26);
        this.LJFF = AFLambdaS387S0000000_29.get$arr$(28);
        this.LJI = AFLambdaS387S0000000_29.get$arr$(27);
        this.LJII = AFLambdaS387S0000000_29.get$arr$(24);
        this.LJIIIIZZ = AFLambdaS387S0000000_29.get$arr$(25);
    }
}
