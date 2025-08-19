package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.math;

import X.C382440EsJ;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public /* synthetic */ class OpIncrementKt$OpIncrement$1 extends FunctionReferenceImpl implements Function1<Object, Object> {
    public static final OpIncrementKt$OpIncrement$1 INSTANCE = new OpIncrementKt$OpIncrement$1();

    public OpIncrementKt$OpIncrement$1() {
        super(1, OpIncrementKt.class, "increment", "increment(Ljava/lang/Object;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Object objLIZIZ = C382440EsJ.LIZIZ(p0);
        if (objLIZIZ instanceof Long) {
            return Long.valueOf(((Number) objLIZIZ).longValue() + 1);
        }
        if (objLIZIZ instanceof Double) {
            return Double.valueOf(((Number) objLIZIZ).doubleValue() + 1);
        }
        if (objLIZIZ instanceof Number) {
            return Double.valueOf(((Number) objLIZIZ).doubleValue() + 1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("can't increment ");
        sb.append(objLIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
