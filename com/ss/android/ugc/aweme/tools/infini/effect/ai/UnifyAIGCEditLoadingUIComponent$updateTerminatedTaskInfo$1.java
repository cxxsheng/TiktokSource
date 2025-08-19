package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent", f = "UnifyAIGCEditLoadingUIComponent.kt", i = {0, 0, 0}, l = {1582}, m = "updateTerminatedTaskInfo", n = {"this", "id", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditLoadingUIComponent$updateTerminatedTaskInfo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UnifyAIGCEditLoadingUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditLoadingUIComponent$updateTerminatedTaskInfo$1(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, Continuation<? super UnifyAIGCEditLoadingUIComponent$updateTerminatedTaskInfo$1> continuation) {
        super(continuation);
        this.this$0 = unifyAIGCEditLoadingUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h1(null, this);
    }
}
