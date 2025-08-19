package com.bytedance.bdp.appbase.chain;

import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ListOptional<R> {
    public final Chain<List<R>> LIZ;
    public boolean LIZIZ;

    public final ListOptional<R> autoPost() {
        this.LIZIZ = true;
        return this;
    }

    public ListOptional(Chain<List<R>> originCn) {
        Intrinsics.checkNotNullParameter(originCn, "originCn");
        this.LIZ = originCn;
    }

    public final <N> Chain<List<N>> each(Function2<? super Flow, ? super R, ? extends N> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        autoPost();
        return this.LIZ.LJIILIIL(new FlatChain(block, this.LIZIZ));
    }

    public final <N> Chain<List<N>> eachJoin(IJoinCall<R, N> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return eachJoin(new ALambdaS948S0100000_11((IJoinCall) block, 209));
    }

    public final <N> Chain<List<N>> eachJoin(Function2<? super Flow, ? super R, Chain<N>> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this.LIZ.join(new ALambdaS948S0100000_11((Function2) block, 208));
    }
}
