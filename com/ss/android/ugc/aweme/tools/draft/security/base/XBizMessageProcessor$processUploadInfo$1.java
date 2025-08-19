package com.ss.android.ugc.aweme.tools.draft.security.base;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor", f = "XBizMessageProcessor.kt", i = {0, 0, 1, 2}, l = {371, 372, 374}, m = "processUploadInfo", n = {"uploadInfo", "tmpFileInfo", "uploadInfo", "uploadInfo"}, s = {"L$0", "L$1", "L$0", "L$0"})
/* loaded from: classes32.dex */
public final class XBizMessageProcessor$processUploadInfo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ XBizMessageProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XBizMessageProcessor$processUploadInfo$1(XBizMessageProcessor xBizMessageProcessor, Continuation<? super XBizMessageProcessor$processUploadInfo$1> continuation) {
        super(continuation);
        this.this$0 = xBizMessageProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
