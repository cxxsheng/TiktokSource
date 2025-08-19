package io.github.alexzhirkevich.compottie.internal.animation.expressions;

import X.C382440EsJ;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final /* synthetic */ class ExpressionInterpreterImpl$parseAssignment$1 extends FunctionReferenceImpl implements Function2<Object, Object, Object> {
    public static final ExpressionInterpreterImpl$parseAssignment$1 INSTANCE = new ExpressionInterpreterImpl$parseAssignment$1();

    public ExpressionInterpreterImpl$parseAssignment$1() {
        super(2, C382440EsJ.class, "OpAdd", "OpAdd(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object p0, Object p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return C382440EsJ.LIZ(p0, p1);
    }
}
