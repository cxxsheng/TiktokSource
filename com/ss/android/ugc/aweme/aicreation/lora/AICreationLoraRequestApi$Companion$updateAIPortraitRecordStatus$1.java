package com.ss.android.ugc.aweme.aicreation.lora;

import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion", f = "AICreationLoraRequestApi.kt", i = {}, l = {77}, m = "updateAIPortraitRecordStatus", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationLoraRequestApi$Companion$updateAIPortraitRecordStatus$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AICreationLoraRequestApi.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraRequestApi$Companion$updateAIPortraitRecordStatus$1(AICreationLoraRequestApi.Companion companion, Continuation<? super AICreationLoraRequestApi$Companion$updateAIPortraitRecordStatus$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, this);
    }
}
