package com.ss.android.ugc.aweme.tools.draft.security.base;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessageProcessor", f = "XBizMessageProcessor.kt", i = {0, 1, 2}, l = {345, 352, 354}, m = "processFileInfo", n = {"fileInfo", "fileInfo", "fileInfo"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes32.dex */
public final class XBizMessageProcessor$processFileInfo$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ XBizMessageProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XBizMessageProcessor$processFileInfo$1(XBizMessageProcessor xBizMessageProcessor, Continuation<? super XBizMessageProcessor$processFileInfo$1> continuation) {
        super(continuation);
        this.this$0 = xBizMessageProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
