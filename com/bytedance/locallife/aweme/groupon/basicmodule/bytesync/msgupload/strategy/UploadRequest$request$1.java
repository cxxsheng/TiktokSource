package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy.UploadRequest", f = "UploadRequest.kt", i = {0, 0, 0, 1, 2}, l = {84, 97, 101}, m = "request", n = {"this", "msg", "appendQuery", "this", "this"}, s = {"L$0", "L$1", "L$2", "L$0", "L$0"})
/* loaded from: classes6.dex */
public final class UploadRequest$request$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UploadRequest this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadRequest$request$1(UploadRequest uploadRequest, Continuation<? super UploadRequest$request$1> continuation) {
        super(continuation);
        this.this$0 = uploadRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
