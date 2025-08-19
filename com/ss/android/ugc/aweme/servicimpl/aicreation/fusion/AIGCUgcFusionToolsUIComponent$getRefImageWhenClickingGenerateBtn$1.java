package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent", f = "AIGCUgcFusionToolsUIComponent.kt", i = {0}, l = {1216}, m = "getRefImageWhenClickingGenerateBtn", n = {"refImageResource"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsUIComponent$getRefImageWhenClickingGenerateBtn$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCUgcFusionToolsUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsUIComponent$getRefImageWhenClickingGenerateBtn$1(AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent, Continuation<? super AIGCUgcFusionToolsUIComponent$getRefImageWhenClickingGenerateBtn$1> continuation) {
        super(continuation);
        this.this$0 = aIGCUgcFusionToolsUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.B0(this);
    }
}
