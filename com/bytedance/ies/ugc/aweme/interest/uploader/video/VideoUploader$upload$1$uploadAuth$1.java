package com.bytedance.ies.ugc.aweme.interest.uploader.video;

import X.C21328118Rw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.uploader.video.VideoUploader$upload$1$uploadAuth$1", f = "VideoUploader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class VideoUploader$upload$1$uploadAuth$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends C21328118Rw>>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public VideoUploader$upload$1$uploadAuth$1(Continuation<? super VideoUploader$upload$1$uploadAuth$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoUploader$upload$1$uploadAuth$1 videoUploader$upload$1$uploadAuth$1 = new VideoUploader$upload$1$uploadAuth$1(continuation);
        videoUploader$upload$1$uploadAuth$1.L$0 = obj;
        return videoUploader$upload$1$uploadAuth$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends C21328118Rw>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<C21328118Rw>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<C21328118Rw>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                objCreateFailure = new C21328118Rw(null, null, null, 0L);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.int27.upl.vi.VideoUploader$upload$1$uploadAuth$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            return Result.m1865boximpl(objCreateFailure);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
