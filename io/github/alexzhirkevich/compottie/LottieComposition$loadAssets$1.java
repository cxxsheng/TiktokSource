package io.github.alexzhirkevich.compottie;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottieComposition", f = "LottieComposition.kt", i = {0}, l = {255}, m = "loadAssets$compottie_release", n = {"assets"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class LottieComposition$loadAssets$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LottieComposition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieComposition$loadAssets$1(LottieComposition lottieComposition, Continuation<? super LottieComposition$loadAssets$1> continuation) {
        super(continuation);
        this.this$0 = lottieComposition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, false, this);
    }
}
