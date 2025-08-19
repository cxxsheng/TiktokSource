package com.ss.android.ugc.aweme.album.importpipeline.processors;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.FilePickColorProcessor", f = "FilePickColorProcessor.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "doSyncAfter", n = {"output"}, s = {"L$0"})
/* loaded from: classes32.dex */
public final class FilePickColorProcessor$doSyncAfter$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FilePickColorProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilePickColorProcessor$doSyncAfter$1(FilePickColorProcessor filePickColorProcessor, Continuation<? super FilePickColorProcessor$doSyncAfter$1> continuation) {
        super(continuation);
        this.this$0 = filePickColorProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, null, null, this);
    }
}
