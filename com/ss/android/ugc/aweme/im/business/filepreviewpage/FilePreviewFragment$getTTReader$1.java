package com.ss.android.ugc.aweme.im.business.filepreviewpage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment", f = "FilePreviewFragment.kt", i = {0, 0}, l = {182}, m = "getTTReader", n = {"this", "documentService"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class FilePreviewFragment$getTTReader$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FilePreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilePreviewFragment$getTTReader$1(FilePreviewFragment filePreviewFragment, Continuation<? super FilePreviewFragment$getTTReader$1> continuation) {
        super(continuation);
        this.this$0 = filePreviewFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.uV(this);
    }
}
