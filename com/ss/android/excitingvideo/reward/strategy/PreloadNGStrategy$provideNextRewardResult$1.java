package com.ss.android.excitingvideo.reward.strategy;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy", f = "PreloadNGStrategy.kt", i = {0, 1}, l = {MotionEventCompat.AXIS_LTRIGGER, 19}, m = "provideNextRewardResult", n = {"this", "result"}, s = {"L$0", "L$0"})
/* loaded from: classes6.dex */
public final class PreloadNGStrategy$provideNextRewardResult$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PreloadNGStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadNGStrategy$provideNextRewardResult$1(PreloadNGStrategy preloadNGStrategy, Continuation<? super PreloadNGStrategy$provideNextRewardResult$1> continuation) {
        super(continuation);
        this.this$0 = preloadNGStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(this);
    }
}
