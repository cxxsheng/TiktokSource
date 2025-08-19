package com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.lora;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.lora.LoraRetryAction", f = "LoraRetryManager.kt", i = {0, 0, 0, 0, 0}, l = {71, 100}, m = "start", n = {"this", "effect", "aiCreationEditModel", "modelId", "loadingDialog"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes2.dex */
public final class LoraRetryAction$start$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LoraRetryAction this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraRetryAction$start$1(LoraRetryAction loraRetryAction, Continuation<? super LoraRetryAction$start$1> continuation) {
        super(continuation);
        this.this$0 = loraRetryAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
