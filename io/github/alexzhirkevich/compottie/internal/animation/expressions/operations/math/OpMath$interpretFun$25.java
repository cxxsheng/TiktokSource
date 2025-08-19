package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.math;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes54.dex */
public final /* synthetic */ class OpMath$interpretFun$25 extends FunctionReferenceImpl implements Function1<Double, Integer> {
    public static final OpMath$interpretFun$25 INSTANCE = new OpMath$interpretFun$25();

    public OpMath$interpretFun$25() {
        super(1, MathKt.class, "roundToInt", "roundToInt(D)I", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Double d) {
        return invoke(d.doubleValue());
    }

    public final Integer invoke(double d) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(d));
    }
}
