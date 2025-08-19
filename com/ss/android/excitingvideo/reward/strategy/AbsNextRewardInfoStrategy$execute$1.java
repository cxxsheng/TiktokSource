package com.ss.android.excitingvideo.reward.strategy;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.excitingvideo.reward.strategy.AbsNextRewardInfoStrategy", f = "AbsNextRewardInfoStrategy.kt", i = {0}, l = {107}, m = "execute", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class AbsNextRewardInfoStrategy$execute$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AbsNextRewardInfoStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsNextRewardInfoStrategy$execute$1(AbsNextRewardInfoStrategy absNextRewardInfoStrategy, Continuation<? super AbsNextRewardInfoStrategy$execute$1> continuation) {
        super(continuation);
        this.this$0 = absNextRewardInfoStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(this);
    }
}
