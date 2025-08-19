package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.C525280Kc7;
import Y.AConsumerS99S0100000_12;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.model.FileMetaResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader$getFileMetaFromRemote$2", f = "FileDownloader.kt", i = {}, l = {439}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FileDownloader$getFileMetaFromRemote$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C525280Kc7>, Object> {
    public final /* synthetic */ FileContent $fileContent;
    public final /* synthetic */ Message $message;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileDownloader$getFileMetaFromRemote$2(FileContent fileContent, Message message, Continuation<? super FileDownloader$getFileMetaFromRemote$2> continuation) {
        super(2, continuation);
        this.$fileContent = fileContent;
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileDownloader$getFileMetaFromRemote$2(this.$fileContent, this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C525280Kc7> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Observable<FileMetaResponse> observableGeFileMeta;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            FileContent fileContent = this.$fileContent;
            Message message = this.$message;
            this.L$0 = fileContent;
            this.L$1 = message;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            String str = "";
            if (fileContent.shouldGetMetaByFileId()) {
                long conversationShortId = message.getConversationShortId();
                String fileId = fileContent.getFileId();
                if (fileId != null) {
                    str = fileId;
                }
                observableGeFileMeta = ChatRoomApiUtil.LIZ.geFileMetaByFileId(conversationShortId, str);
            } else {
                long conversationShortId2 = message.getConversationShortId();
                long msgId = message.getMsgId();
                String tosUri = fileContent.getTosUri();
                if (tosUri != null) {
                    str = tosUri;
                }
                observableGeFileMeta = ChatRoomApiUtil.LIZ.geFileMeta(conversationShortId2, msgId, str);
            }
            observableGeFileMeta.observeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<Object>) 391), 43), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<Object>) 392), 43));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
