package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender", f = "FileMessageSender.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 3, 3, 3, 3, 3, 4, 4, 4}, l = {119, 134, 137, 143, 150, 155}, m = "doSendFileMessage", n = {"this", "context", "fileItem", MiPushMessage.KEY_CONTENT, "this", "fileItem", MiPushMessage.KEY_CONTENT, "message", "this", "fileItem", MiPushMessage.KEY_CONTENT, "message", "md5", "this", MiPushMessage.KEY_CONTENT, "message"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
/* loaded from: classes6.dex */
public final class FileMessageSender$doSendFileMessage$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FileMessageSender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$doSendFileMessage$1(FileMessageSender fileMessageSender, Continuation<? super FileMessageSender$doSendFileMessage$1> continuation) {
        super(continuation);
        this.this$0 = fileMessageSender;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, null, this);
    }
}
