package kotlin.jvm.internal;

import java.io.Serializable;

/* loaded from: classes54.dex */
public abstract class Lambda<R> implements FunctionBase<R>, Serializable {
    public final int arity;

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strRenderLambdaToString = Reflection.renderLambdaToString((Lambda) this);
        Intrinsics.checkNotNullExpressionValue(strRenderLambdaToString, "renderLambdaToString(...)");
        return strRenderLambdaToString;
    }

    public Lambda(int i) {
        this.arity = i;
    }
}
