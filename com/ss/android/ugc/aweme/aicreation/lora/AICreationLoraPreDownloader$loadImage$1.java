package com.ss.android.ugc.aweme.aicreation.lora;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader", f = "AICreationLoraPreDownloader.kt", i = {0}, l = {332}, m = "loadImage", n = {"preloadDir"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AICreationLoraPreDownloader$loadImage$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AICreationLoraPreDownloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraPreDownloader$loadImage$1(AICreationLoraPreDownloader aICreationLoraPreDownloader, Continuation<? super AICreationLoraPreDownloader$loadImage$1> continuation) {
        super(continuation);
        this.this$0 = aICreationLoraPreDownloader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJII(null, false, false, null, false, null, this);
    }
}
