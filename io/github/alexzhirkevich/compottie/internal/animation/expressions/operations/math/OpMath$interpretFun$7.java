package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.math;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt;

/* loaded from: classes54.dex */
public final /* synthetic */ class OpMath$interpretFun$7 extends FunctionReferenceImpl implements Function2<Double, Double, Double> {
    public static final OpMath$interpretFun$7 INSTANCE = new OpMath$interpretFun$7();

    public OpMath$interpretFun$7() {
        super(2, MathKt.class, "atan2", "atan2(DD)D", 1);
    }

    public final Double invoke(double d, double d2) {
        return Double.valueOf(Math.atan2(d, d2));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Double invoke(Double d, Double d2) {
        return invoke(d.doubleValue(), d2.doubleValue());
    }
}
