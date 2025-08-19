package com.ss.android.excitingvideo.reward.strategy;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.excitingvideo.reward.strategy.HostSideLedOneStageStrategy", f = "HostSideLedOneStageStrategy.kt", i = {0}, l = {19, MotionEventCompat.AXIS_BRAKE}, m = "provideNextRewardResult", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class HostSideLedOneStageStrategy$provideNextRewardResult$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ HostSideLedOneStageStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostSideLedOneStageStrategy$provideNextRewardResult$1(HostSideLedOneStageStrategy hostSideLedOneStageStrategy, Continuation<? super HostSideLedOneStageStrategy$provideNextRewardResult$1> continuation) {
        super(continuation);
        this.this$0 = hostSideLedOneStageStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(this);
    }
}
