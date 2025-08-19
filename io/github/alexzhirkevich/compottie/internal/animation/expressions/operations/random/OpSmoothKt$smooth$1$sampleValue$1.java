package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.random;

import X.C0ET8;
import X.C0EV2;
import X.C0EX1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final /* synthetic */ class OpSmoothKt$smooth$1$sampleValue$1 extends FunctionReferenceImpl implements Function1<C0EV2, Object> {
    public OpSmoothKt$smooth$1$sampleValue$1(Object obj) {
        super(1, obj, C0EX1.class, "raw", "raw(Lio/github/alexzhirkevich/compottie/internal/AnimationState;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(C0EV2 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C0ET8) this.receiver).LIZ(p0);
    }
}
