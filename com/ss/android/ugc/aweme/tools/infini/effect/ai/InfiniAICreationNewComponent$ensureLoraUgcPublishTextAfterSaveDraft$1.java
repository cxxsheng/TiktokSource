package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent", f = "InfiniAICreationNewComponent.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2}, l = {2221, 2225, 2237}, m = "ensureLoraUgcPublishTextAfterSaveDraft", n = {"this", "draftPrimaryKey", "stickerId", "time", "this", "draftPrimaryKey", "stickerId", "loadedEffect", "time", "this"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0"})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$ensureLoraUgcPublishTextAfterSaveDraft$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$ensureLoraUgcPublishTextAfterSaveDraft$1(InfiniAICreationNewComponent infiniAICreationNewComponent, Continuation<? super InfiniAICreationNewComponent$ensureLoraUgcPublishTextAfterSaveDraft$1> continuation) {
        super(continuation);
        this.this$0 = infiniAICreationNewComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Uu0(null, this);
    }
}
