package com.ss.android.ugc.aweme.album.importpipeline.processors;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreCopyProcessor", f = "ImagePreCopyProcessor.kt", i = {0}, l = {57}, m = "doSyncAfter", n = {"output"}, s = {"L$0"})
/* loaded from: classes32.dex */
public final class ImagePreCopyProcessor$doSyncAfter$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImagePreCopyProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePreCopyProcessor$doSyncAfter$1(ImagePreCopyProcessor imagePreCopyProcessor, Continuation<? super ImagePreCopyProcessor$doSyncAfter$1> continuation) {
        super(continuation);
        this.this$0 = imagePreCopyProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, null, null, this);
    }
}
