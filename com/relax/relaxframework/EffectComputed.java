package com.relax.relaxframework;

import X.C948870ags;
import X.C949890aiW;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class EffectComputed extends C949890aiW<Integer> {
    public static long LJIIIZ;
    public final long LJII;
    public C948870ags LJIIIIZZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectComputed(C948870ags effect) {
        super(new ALambdaS853S0100000_22(effect, 599));
        Intrinsics.checkNotNullParameter(effect, "effect");
        long j = LJIIIZ;
        LJIIIZ = 1 + j;
        this.LJII = j;
        this.LJIIIIZZ = effect;
    }
}
