package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender$Uploader", f = "FileMessageSender.kt", i = {0, 2}, l = {438, 444, 448}, m = "doStart", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes5.dex */
public final class FileMessageSender$Uploader$doStart$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FileMessageSender.Uploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$Uploader$doStart$1(FileMessageSender.Uploader uploader, Continuation<? super FileMessageSender$Uploader$doStart$1> continuation) {
        super(continuation);
        this.this$0 = uploader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(this);
    }
}
