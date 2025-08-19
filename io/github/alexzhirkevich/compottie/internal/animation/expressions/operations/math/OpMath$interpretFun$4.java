package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.math;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt;

/* loaded from: classes54.dex */
public final /* synthetic */ class OpMath$interpretFun$4 extends FunctionReferenceImpl implements Function1<Double, Double> {
    public static final OpMath$interpretFun$4 INSTANCE = new OpMath$interpretFun$4();

    public OpMath$interpretFun$4() {
        super(1, MathKt.class, "asin", "asin(D)D", 1);
    }

    public final Double invoke(double d) {
        return Double.valueOf(Math.asin(d));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Double invoke(Double d) {
        return invoke(d.doubleValue());
    }
}
