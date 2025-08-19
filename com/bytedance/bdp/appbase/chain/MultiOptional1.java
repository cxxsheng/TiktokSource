package com.bytedance.bdp.appbase.chain;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.MultiOptional1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class MultiOptional1<T, N1> {
    public final Chain<T> LIZ;
    public final boolean LIZIZ;
    public String LIZJ;

    public abstract Chain<N1> LIZ(T t2);

    public final MultiOptional1<T, N1> trace(String trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.LIZJ = trace;
        return this;
    }

    public final <N2> MultiOptional2<T, N1, N2> append(final Function2<? super Flow, ? super T, ? extends N2> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final Chain<T> chain = this.LIZ;
        final boolean z = this.LIZIZ;
        return new MultiOptional2<T, N1, N2>(this, chain, z) { // from class: X.0IZf
            public final /* synthetic */ MultiOptional1<T, N1> LIZJ;

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional2
            public final Chain<N1> LIZ(T t2) {
                return this.LIZJ.LIZ(t2);
            }

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional2
            public final Chain<N2> LIZIZ(T t2) {
                Chain chainSimple = Chain.Companion.simple(t2);
                String str = this.LIZJ.LIZJ;
                if (str != null) {
                    chainSimple.trace(str);
                }
                return chainSimple.map(block);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZJ = this;
            }
        };
    }

    public final <N2> MultiOptional2<T, N1, N2> appendJoin(final Function2<? super Flow, ? super T, Chain<N2>> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new MultiOptional2<T, N1, N2>(this, this.LIZ, this.LIZIZ) { // from class: com.bytedance.bdp.appbase.chain.MultiOptional1.appendJoin.1
            public final /* synthetic */ MultiOptional1<T, N1> LIZJ;

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional2
            public final Chain<N1> LIZ(T t2) {
                return this.LIZJ.LIZ(t2);
            }

            @Override // com.bytedance.bdp.appbase.chain.MultiOptional2
            public final Chain<N2> LIZIZ(T t2) {
                Chain chainSimple = Chain.Companion.simple(t2);
                String str = this.LIZJ.LIZJ;
                if (str != null) {
                    chainSimple.trace(str);
                }
                return chainSimple.join(new ALambdaS948S0100000_11((Function2) block, 211));
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZJ = this;
            }
        };
    }

    public MultiOptional1(Chain<T> originCn, boolean z) {
        Intrinsics.checkNotNullParameter(originCn, "originCn");
        this.LIZ = originCn;
        this.LIZIZ = z;
    }
}
