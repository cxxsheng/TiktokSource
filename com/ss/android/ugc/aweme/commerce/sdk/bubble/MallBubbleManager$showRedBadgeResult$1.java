package com.ss.android.ugc.aweme.commerce.sdk.bubble;

import X.C0NA8;
import X.C0O3V;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager$showRedBadgeResult$1", f = "MallBubbleManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class MallBubbleManager$showRedBadgeResult$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public int label;

    public MallBubbleManager$showRedBadgeResult$1(Continuation<? super MallBubbleManager$showRedBadgeResult$1> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MallBubbleManager$showRedBadgeResult$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Integer numLIZIZ = C0NA8.LIZIZ();
            if (numLIZIZ != null && numLIZIZ.intValue() == 3) {
                C0NA8.LIZJ(0);
            }
            C0O3V c0o3v = MallBubbleManager.LIZIZ;
            if (c0o3v != null && Intrinsics.areEqual(c0o3v.LIZ, MallBubbleManager.LIZJ)) {
                MallBubbleManager.LIZJ = null;
            }
            MallBubbleManager.LIZIZ = null;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
