package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.math;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes54.dex */
public final /* synthetic */ class OpMath$interpretFun$32 extends FunctionReferenceImpl implements Function1<Double, Double> {
    public static final OpMath$interpretFun$32 INSTANCE = new OpMath$interpretFun$32();

    public OpMath$interpretFun$32() {
        super(1, MathKt.class, "truncate", "truncate(D)D", 1);
    }

    public final Double invoke(double d) {
        return Double.valueOf(MathKt__MathJVMKt.truncate(d));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Double invoke(Double d) {
        return invoke(d.doubleValue());
    }
}
