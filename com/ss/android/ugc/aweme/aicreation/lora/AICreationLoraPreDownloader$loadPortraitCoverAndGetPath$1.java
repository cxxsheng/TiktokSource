package com.ss.android.ugc.aweme.aicreation.lora;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader", f = "AICreationLoraPreDownloader.kt", i = {1, 1}, l = {209, 218, 222}, m = "loadPortraitCoverAndGetPath", n = {"this", "aiPortraitModel"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class AICreationLoraPreDownloader$loadPortraitCoverAndGetPath$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AICreationLoraPreDownloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraPreDownloader$loadPortraitCoverAndGetPath$1(AICreationLoraPreDownloader aICreationLoraPreDownloader, Continuation<? super AICreationLoraPreDownloader$loadPortraitCoverAndGetPath$1> continuation) {
        super(continuation);
        this.this$0 = aICreationLoraPreDownloader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJJI(null, this);
    }
}
