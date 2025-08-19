package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.random;

import X.C0EV2;
import X.C0EWK;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* loaded from: classes54.dex */
public /* synthetic */ class OpTemporalWiggle$wiggle$1 extends FunctionReferenceImpl implements Function1<C0EV2, Float> {
    public OpTemporalWiggle$wiggle$1(Object obj) {
        super(1, obj, C0EWK.class, "invoke", "invoke(Lio/github/alexzhirkevich/compottie/internal/AnimationState;)F", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Float invoke(C0EV2 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return Float.valueOf(Duration.m3359getInWholeMillisecondsimpl(p0.LIZLLL()) / 1000.0f);
    }
}
