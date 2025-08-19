package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.math;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt;

/* loaded from: classes54.dex */
public final /* synthetic */ class OpMath$interpretFun$28 extends FunctionReferenceImpl implements Function1<Double, Double> {
    public static final OpMath$interpretFun$28 INSTANCE = new OpMath$interpretFun$28();

    public OpMath$interpretFun$28() {
        super(1, MathKt.class, "sinh", "sinh(D)D", 1);
    }

    public final Double invoke(double d) {
        return Double.valueOf(Math.sinh(d));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Double invoke(Double d) {
        return invoke(d.doubleValue());
    }
}
