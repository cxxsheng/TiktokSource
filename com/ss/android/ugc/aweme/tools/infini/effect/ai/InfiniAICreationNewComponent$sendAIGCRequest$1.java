package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent", f = "InfiniAICreationNewComponent.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5}, l = {713, 715, 717, 722, 729, 739}, m = "sendAIGCRequest", n = {"this", "updatePacks", "this", "updatePacks", "this", "updatePacks", "this", "updatePacks", "this", "updatePacks", "this", "loraData"}, s = {"L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$sendAIGCRequest$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$sendAIGCRequest$1(InfiniAICreationNewComponent infiniAICreationNewComponent, Continuation<? super InfiniAICreationNewComponent$sendAIGCRequest$1> continuation) {
        super(continuation);
        this.this$0 = infiniAICreationNewComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.X0(false, this);
    }
}
