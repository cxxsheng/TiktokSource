package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent", f = "InfiniAICreationNewComponent.kt", i = {}, l = {901}, m = "aigcSyncLoraGenerateImage", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$aigcSyncLoraGenerateImage$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$aigcSyncLoraGenerateImage$1(InfiniAICreationNewComponent infiniAICreationNewComponent, Continuation<? super InfiniAICreationNewComponent$aigcSyncLoraGenerateImage$1> continuation) {
        super(continuation);
        this.this$0 = infiniAICreationNewComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.s0(null, null, null, this);
    }
}
