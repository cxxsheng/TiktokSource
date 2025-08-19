package io.github.alexzhirkevich.compottie;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottieCompositionResultImpl", f = "LottieCompositionResult.kt", i = {0, 0, 0}, l = {136}, m = "completeExceptionally$compottie_release", n = {"this", "error", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes54.dex */
public final class LottieCompositionResultImpl$completeExceptionally$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LottieCompositionResultImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieCompositionResultImpl$completeExceptionally$1(LottieCompositionResultImpl lottieCompositionResultImpl, Continuation<? super LottieCompositionResultImpl$completeExceptionally$1> continuation) {
        super(continuation);
        this.this$0 = lottieCompositionResultImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILJJIL(null, this);
    }
}
