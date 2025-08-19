package com.ss.android.ugc.aweme.api.smooth;

import X.InterfaceC1233950i6g;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;

/* loaded from: classes35.dex */
public abstract class AbsHomePageStrategy<T> implements InterfaceC1233950i6g<T> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 463));

    public abstract AbsHomePageStrategy<T> LIZ();

    public T LIZIZ() {
        AbsHomePageStrategy absHomePageStrategy = (AbsHomePageStrategy) this.LIZ.getValue();
        if (absHomePageStrategy != null) {
            return (T) absHomePageStrategy.LIZIZ();
        }
        return null;
    }
}
