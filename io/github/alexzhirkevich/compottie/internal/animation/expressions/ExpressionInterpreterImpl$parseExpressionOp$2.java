package io.github.alexzhirkevich.compottie.internal.animation.expressions;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes54.dex */
public /* synthetic */ class ExpressionInterpreterImpl$parseExpressionOp$2 extends FunctionReferenceImpl implements Function2<Boolean, Boolean, Boolean> {
    public static final ExpressionInterpreterImpl$parseExpressionOp$2 INSTANCE = new ExpressionInterpreterImpl$parseExpressionOp$2();

    public ExpressionInterpreterImpl$parseExpressionOp$2() {
        super(2, Boolean.TYPE, "or", "or(Z)Z", 0);
    }

    public final Boolean invoke(boolean z, boolean z2) {
        return Boolean.valueOf(z | z2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool, Boolean bool2) {
        return invoke(bool.booleanValue(), bool2.booleanValue());
    }
}
