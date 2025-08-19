package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent", f = "InfiniAICreationCommonLogicComponent.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {105, 119}, m = "applyEffectChallengeWithFixDelay", n = {"this", "effectId", "maxAttempts", "fixedDelay", "attempt", "this", "effectId", "maxAttempts", "fixedDelay", "attempt"}, s = {"L$0", "L$1", "I$0", "J$0", "I$1", "L$0", "L$1", "I$0", "J$0", "I$1"})
/* loaded from: classes2.dex */
public final class InfiniAICreationCommonLogicComponent$applyEffectChallengeWithFixDelay$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniAICreationCommonLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationCommonLogicComponent$applyEffectChallengeWithFixDelay$1(InfiniAICreationCommonLogicComponent infiniAICreationCommonLogicComponent, Continuation<? super InfiniAICreationCommonLogicComponent$applyEffectChallengeWithFixDelay$1> continuation) {
        super(continuation);
        this.this$0 = infiniAICreationCommonLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LR(0, null, 0L, this);
    }
}
