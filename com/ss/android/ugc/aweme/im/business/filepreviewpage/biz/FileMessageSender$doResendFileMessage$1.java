package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender", f = "FileMessageSender.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 3, 3, 3, 3, 4, 4, 4}, l = {189, 195, 198, 205, 217, 233}, m = "doResendFileMessage", n = {"this", "context", "message", MiPushMessage.KEY_CONTENT, "fileExternalUri", "this", "message", MiPushMessage.KEY_CONTENT, "fileExternalUri", "fileExternalUri", "this", "message", MiPushMessage.KEY_CONTENT, "fileExternalUri", "this", "message", MiPushMessage.KEY_CONTENT}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
/* loaded from: classes6.dex */
public final class FileMessageSender$doResendFileMessage$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FileMessageSender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileMessageSender$doResendFileMessage$1(FileMessageSender fileMessageSender, Continuation<? super FileMessageSender$doResendFileMessage$1> continuation) {
        super(continuation);
        this.this$0 = fileMessageSender;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
