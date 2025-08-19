package com.bytedance.bdp.appbase.chain;

import com.bytedance.bdp.appbase.chain.MultiResult;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class MultiOptional4<T, N1, N2, N3, N4> {
    public final Chain<T> LIZ;
    public final boolean LIZIZ;

    public abstract Chain<N1> LIZ(T t2);

    public abstract Chain<N2> LIZIZ(T t2);

    public abstract Chain<N3> LIZJ(T t2);

    public abstract Chain<N4> LIZLLL(T t2);

    public final <R> Chain<R> combine(Function2<? super Flow, ? super MultiResult.Multi4<N1, N2, N3, N4>, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this.LIZ.join(new ALambdaS948S0100000_11((MultiOptional4) this, 217)).map((Function2<? super Flow, ? super N, ? extends N>) block);
    }

    public MultiOptional4(Chain<T> originCn, boolean z) {
        Intrinsics.checkNotNullParameter(originCn, "originCn");
        this.LIZ = originCn;
        this.LIZIZ = z;
    }
}
