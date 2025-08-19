package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender", f = "FileMessageSender.kt", i = {}, l = {369}, m = "uploadFile", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FileMessageSender$uploadFile$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FileMessageSender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$uploadFile$1(FileMessageSender fileMessageSender, Continuation<? super FileMessageSender$uploadFile$1> continuation) {
        super(continuation);
        this.this$0 = fileMessageSender;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIIZZ(null, null, null, this);
    }
}
