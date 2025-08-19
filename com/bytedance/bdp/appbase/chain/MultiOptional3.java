package com.bytedance.bdp.appbase.chain;

import com.bytedance.bdp.appbase.chain.MultiResult;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class MultiOptional3<T, N1, N2, N3> {
    public final Chain<T> LIZ;
    public final boolean LIZIZ;

    public abstract Chain<N1> LIZ(T t2);

    public abstract Chain<N2> LIZIZ(T t2);

    public abstract Chain<N3> LIZJ(T t2);

    public final <N4> MultiOptional4<T, N1, N2, N3, N4> appendJoin(final Function2<? super Flow, ? super T, Chain<N4>> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new MultiOptional4<T, N1, N2, N3, N4>(this, this.LIZ, this.LIZIZ) { // from class: com.bytedance.bdp.appbase.chain.MultiOptional3.appendJoin.1
            public final /* synthetic */ MultiOptional3<T, N1, N2, N3> LIZJ;

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional4
            public final Chain<N1> LIZ(T t2) {
                return this.LIZJ.LIZ(t2);
            }

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional4
            public final Chain<N2> LIZIZ(T t2) {
                return this.LIZJ.LIZIZ(t2);
            }

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional4
            public final Chain<N3> LIZJ(T t2) {
                return this.LIZJ.LIZJ(t2);
            }

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional4
            public final Chain<N4> LIZLLL(T t2) {
                Chain chainSimple = Chain.Companion.simple(t2);
                this.LIZJ.getClass();
                return chainSimple.join(new ALambdaS948S0100000_11((Function2) block, 214));
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZJ = this;
            }
        };
    }

    public final <R> Chain<R> combine(Function2<? super Flow, ? super MultiResult.Multi3<N1, N2, N3>, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this.LIZ.join(new ALambdaS948S0100000_11((MultiOptional3) this, 215)).map((Function2<? super Flow, ? super N, ? extends N>) block);
    }

    public MultiOptional3(Chain<T> originCn, boolean z) {
        Intrinsics.checkNotNullParameter(originCn, "originCn");
        this.LIZ = originCn;
        this.LIZIZ = z;
    }
}
