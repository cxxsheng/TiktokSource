package io.github.alexzhirkevich.compottie.internal.animation.expressions;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes54.dex */
public final /* synthetic */ class ExpressionInterpreterImpl$parseFunctionDefinition$2 extends FunctionReferenceImpl implements Function1<Object, Boolean> {
    public ExpressionInterpreterImpl$parseFunctionDefinition$2(Object obj) {
        super(1, obj, Character.TYPE, "equals", "equals(Ljava/lang/Object;)Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Object obj) {
        return Boolean.valueOf(this.receiver.equals(obj));
    }
}
