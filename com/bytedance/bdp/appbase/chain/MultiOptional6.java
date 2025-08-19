package com.bytedance.bdp.appbase.chain;

import X.C2388691IWa;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class MultiOptional6<T, N1, N2, N3, N4, N5, N6> {
    public final Chain<T> LIZ;
    public final boolean LIZIZ;

    public abstract Chain<N1> LIZIZ(T t2);

    public abstract Chain<N2> LIZJ(T t2);

    public abstract Chain<N3> LIZLLL(T t2);

    public abstract Chain<N4> LJ(T t2);

    public abstract Chain<N5> LJFF(T t2);

    public abstract Chain<N6> LJI(T t2);

    public final <R> Chain<R> LIZ(Function2<? super Flow, ? super C2388691IWa<N1, N2, N3, N4, N5, N6>, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this.LIZ.join(new ALambdaS948S0100000_11((MultiOptional6) this, 220)).map((Function2<? super Flow, ? super N, ? extends N>) block);
    }

    public MultiOptional6(Chain<T> originCn, boolean z) {
        Intrinsics.checkNotNullParameter(originCn, "originCn");
        this.LIZ = originCn;
        this.LIZIZ = z;
    }
}
