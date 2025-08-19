package io.github.alexzhirkevich.compottie.internal.animation.expressions;

import X.C0EX0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final /* synthetic */ class ExpressionInterpreterImpl$parseAssignment$5 extends FunctionReferenceImpl implements Function2<Object, Object, Object> {
    public static final ExpressionInterpreterImpl$parseAssignment$5 INSTANCE = new ExpressionInterpreterImpl$parseAssignment$5();

    public ExpressionInterpreterImpl$parseAssignment$5() {
        super(2, C0EX0.class, "OpMod", "OpMod(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object p0, Object p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return C0EX0.LIZ(p0, p1);
    }
}
