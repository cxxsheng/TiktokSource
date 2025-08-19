package com.ss.android.excitingvideo.reward.strategy;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.excitingvideo.reward.strategy.AdSideLedOneStageStrategy", f = "AdSideLedOneStageStrategy.kt", i = {0, 1, 1}, l = {18, 20, 26}, m = "provideNextRewardResult", n = {"this", "this", "hostResult"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class AdSideLedOneStageStrategy$provideNextRewardResult$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AdSideLedOneStageStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSideLedOneStageStrategy$provideNextRewardResult$1(AdSideLedOneStageStrategy adSideLedOneStageStrategy, Continuation<? super AdSideLedOneStageStrategy$provideNextRewardResult$1> continuation) {
        super(continuation);
        this.this$0 = adSideLedOneStageStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(this);
    }
}
