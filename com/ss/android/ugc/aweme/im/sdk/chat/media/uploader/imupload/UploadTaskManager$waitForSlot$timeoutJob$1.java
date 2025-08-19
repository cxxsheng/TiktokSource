package com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload;

import com.ss.android.ugc.aweme.im.sdk.abtest.SettingsImageUploadConfig;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager$waitForSlot$timeoutJob$1", f = "DirectPictureUploader.kt", i = {}, l = {447}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class UploadTaskManager$waitForSlot$timeoutJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $taskId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadTaskManager$waitForSlot$timeoutJob$1(String str, Continuation<? super UploadTaskManager$waitForSlot$timeoutJob$1> continuation) {
        super(2, continuation);
        this.$taskId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadTaskManager$waitForSlot$timeoutJob$1(this.$taskId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            long jLJIIJJI = SettingsImageUploadConfig.LIZ().LJIIJJI();
            this.label = 1;
            if (DelayKt.delay(jLJIIJJI, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Job jobRemove = UploadTaskManager.LIZIZ.remove(this.$taskId);
        if (jobRemove != null) {
            Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
        }
        UploadTaskManager.LIZJ.release();
        return Unit.INSTANCE;
    }
}
