package com.ss.android.ugc.aweme.tools.infini.effect.ai.logic;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl", f = "AIGCEffectLoadingBusinessImpl.kt", i = {0, 0, 0}, l = {505}, m = "onAIGCProcessCallback", n = {"this", "callback", "aiCreationTaskInfo"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class AIGCEffectLoadingBusinessImpl$onAIGCProcessCallback$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCEffectLoadingBusinessImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCEffectLoadingBusinessImpl$onAIGCProcessCallback$1(AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl, Continuation<? super AIGCEffectLoadingBusinessImpl$onAIGCProcessCallback$1> continuation) {
        super(continuation);
        this.this$0 = aIGCEffectLoadingBusinessImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJ(null, null, null, null, this);
    }
}
