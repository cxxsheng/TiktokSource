package com.bytedance.bdp.appbase.chain;

import com.bytedance.bdp.appbase.chain.Chain;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MultiOptional<T> {
    public final Chain<T> LIZ;
    public boolean LIZIZ;
    public String LIZJ;

    public final MultiOptional<T> autoPost() {
        this.LIZIZ = true;
        return this;
    }

    public final MultiOptional<T> trace(String trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.LIZJ = trace;
        return this;
    }

    public MultiOptional(Chain<T> originCn) {
        Intrinsics.checkNotNullParameter(originCn, "originCn");
        this.LIZ = originCn;
    }

    public final <N1> MultiOptional1<T, N1> append(final Function2<? super Flow, ? super T, ? extends N1> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final Chain<T> chain = this.LIZ;
        final boolean z = this.LIZIZ;
        return new MultiOptional1<T, N1>(chain, z) { // from class: X.0IZg
            @Override // com.bytedance.bdp.appbase.chain.MultiOptional1
            public final Chain<N1> LIZ(T t2) {
                Chain chainSimple = Chain.Companion.simple(t2);
                String str = this.LIZJ;
                if (str != null) {
                    chainSimple.trace(str);
                }
                return chainSimple.map(block);
            }
        };
    }

    public final <N1> MultiOptional1<T, N1> appendJoin(final Function2<? super Flow, ? super T, Chain<N1>> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new MultiOptional1<T, N1>(this.LIZ, this.LIZIZ) { // from class: com.bytedance.bdp.appbase.chain.MultiOptional.appendJoin.1
            @Override // com.bytedance.bdp.appbase.chain.MultiOptional1
            public final Chain<N1> LIZ(T t2) {
                Chain chainSimple = Chain.Companion.simple(t2);
                String str = this.LIZJ;
                if (str != null) {
                    chainSimple.trace(str);
                }
                return chainSimple.join(new ALambdaS948S0100000_11((Function2) block, 210));
            }
        };
    }
}
