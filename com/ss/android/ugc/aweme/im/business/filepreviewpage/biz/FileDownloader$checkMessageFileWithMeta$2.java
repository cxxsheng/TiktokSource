package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.AbstractC525330KcC;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$checkMessageFileWithMeta$2", f = "FileDownloader.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FileDownloader$checkMessageFileWithMeta$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC525330KcC>, Object> {
    public final /* synthetic */ Message $message;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileDownloader$checkMessageFileWithMeta$2(Message message, Continuation<? super FileDownloader$checkMessageFileWithMeta$2> continuation) {
        super(2, continuation);
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileDownloader$checkMessageFileWithMeta$2(this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC525330KcC> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Message message;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                message = (Message) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            FileContent fileContent = (FileContent) GsonUtil.LJII(FileContent.class, this.$message.getContent());
            if (fileContent != null) {
                message = this.$message;
                FileDownloader fileDownloader = FileDownloader.LIZ;
                this.L$0 = message;
                this.label = 1;
                if (fileDownloader.LIZLLL(fileContent, message, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return null;
            }
        }
        FileDownloader.LIZ.getClass();
        return FileDownloader.LIZ(message);
    }
}
