package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.math;

import X.C949003gb;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final /* synthetic */ class OpMath$interpretFun$16 extends FunctionReferenceImpl implements Function1<List<? extends Double>, Double> {
    public static final OpMath$interpretFun$16 INSTANCE = new OpMath$interpretFun$16();

    public OpMath$interpretFun$16() {
        super(1, C949003gb.class, "hypotN", "hypotN(Ljava/util/List;)D", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Double invoke(List<? extends Double> list) {
        return invoke2((List<Double>) list);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Double invoke2(List<Double> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ArrayList arrayList = new ArrayList(p0.size());
        int size = p0.size();
        for (int i = 0; i < size; i++) {
            double dDoubleValue = p0.get(i).doubleValue();
            arrayList.add(Double.valueOf(dDoubleValue * dDoubleValue));
        }
        int size2 = arrayList.size();
        double dDoubleValue2 = 0.0d;
        for (int i2 = 0; i2 < size2; i2++) {
            dDoubleValue2 += ((Number) arrayList.get(i2)).doubleValue();
        }
        return Double.valueOf(Math.sqrt(dDoubleValue2));
    }
}
