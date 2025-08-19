package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {0, 0}, l = {800, 802, 807}, m = "generateDraftAndNoticeCover", n = {"this", "effect"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditTaskLogicComponent$generateDraftAndNoticeCover$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditTaskLogicComponent$generateDraftAndNoticeCover$1(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, Continuation<? super UnifyAIGCEditTaskLogicComponent$generateDraftAndNoticeCover$1> continuation) {
        super(continuation);
        this.this$0 = unifyAIGCEditTaskLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A0(null, this);
    }
}
