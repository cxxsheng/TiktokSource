package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.math;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final /* synthetic */ class OpMath$interpretFun$23 extends FunctionReferenceImpl implements Function1<List<? extends Double>, Double> {
    public static final OpMath$interpretFun$23 INSTANCE = new OpMath$interpretFun$23();

    public OpMath$interpretFun$23() {
        super(1, CollectionsKt.class, "min", "minOrThrow(Ljava/lang/Iterable;)D", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Double invoke(List<? extends Double> list) {
        return invoke2((List<Double>) list);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Double invoke2(List<Double> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Double.valueOf(CollectionsKt___CollectionsKt.minOrThrow((Iterable<Double>) p0));
    }
}
