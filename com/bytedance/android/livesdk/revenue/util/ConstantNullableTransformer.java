package com.bytedance.android.livesdk.revenue.util;

import X.C1630110sPe;
import X.InterfaceC1702406ep;
import Y.AFunctionS464S0100000_32;
import io.reactivex.Maybe;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ConstantNullableTransformer<T, U> extends C1630110sPe<T, U> implements InterfaceC1702406ep<U> {
    public final InterfaceC1702406ep<T> LIZIZ;
    public final Function1<T, U> LIZJ;
    public final Function1<U, T> LIZLLL;

    @Override // X.InterfaceC1702506eq
    public final boolean hasValue() {
        return this.LIZIZ.hasValue();
    }

    @Override // X.InterfaceC1702406ep, X.InterfaceC1702506eq
    public final Maybe LIZIZ() {
        Maybe<R> map = this.LIZIZ.LIZIZ().map(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(this, (ConstantNullableTransformer<Object, Object>) 951), 51));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1702506eq
    public final U getValue() {
        U uLJ;
        T value = this.LIZIZ.getValue();
        if (value == null || (uLJ = LJ(value, this.LIZJ)) == null) {
            this.LIZ = null;
            return null;
        }
        return uLJ;
    }

    @Override // X.InterfaceC1702406ep
    public final void LIZ(Function1<? super U, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZIZ.LIZ(new ALambdaS505S0200000_32(action, this, 253));
    }

    @Override // X.InterfaceC1702506eq
    public final boolean LIZJ(Function0<? extends U> creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        boolean zLIZJ = this.LIZIZ.LIZJ(new ALambdaS557S0200000_32(creator, this, 71));
        if (zLIZJ) {
            this.LIZ = null;
        }
        return zLIZJ;
    }

    @Override // X.InterfaceC1702506eq
    public final boolean LIZLLL(U u) {
        T tInvoke;
        InterfaceC1702406ep<T> interfaceC1702406ep = this.LIZIZ;
        if (u != null) {
            tInvoke = this.LIZLLL.invoke(u);
        } else {
            tInvoke = null;
        }
        boolean zLIZLLL = interfaceC1702406ep.LIZLLL(tInvoke);
        if (zLIZLLL) {
            this.LIZ = null;
        }
        return zLIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConstantNullableTransformer(InterfaceC1702406ep<T> original, Function1<? super T, ? extends U> transformer, Function1<? super U, ? extends T> inverseTransformer) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(inverseTransformer, "inverseTransformer");
        this.LIZIZ = original;
        this.LIZJ = transformer;
        this.LIZLLL = inverseTransformer;
    }
}
