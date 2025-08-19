package com.bytedance.ies.ugc.aweme.classroom.uploader.video;

import X.C21328218Rx;
import X.C436930Gy0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.uploader.auth.AuthRepository;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.uploader.video.VideoUploader$upload$1$uploadAuth$1", f = "VideoUploader.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class VideoUploader$upload$1$uploadAuth$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends C21328218Rx>>, Object> {
    public final /* synthetic */ Ref.LongRef $fileSize;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ VideoUploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoUploader$upload$1$uploadAuth$1(Ref.LongRef longRef, VideoUploader videoUploader, Continuation<? super VideoUploader$upload$1$uploadAuth$1> continuation) {
        super(2, continuation);
        this.$fileSize = longRef;
        this.this$0 = videoUploader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoUploader$upload$1$uploadAuth$1 videoUploader$upload$1$uploadAuth$1 = new VideoUploader$upload$1$uploadAuth$1(this.$fileSize, this.this$0, continuation);
        videoUploader$upload$1$uploadAuth$1.L$0 = obj;
        return videoUploader$upload$1$uploadAuth$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends C21328218Rx>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<C21328218Rx>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<C21328218Rx>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                this.$fileSize.element = C436930Gy0.LIZ(this.this$0.LIZJ.LIZ);
                Lazy lazy = AuthRepository.LIZ;
                this.label = 1;
                obj = AuthRepository.LIZIZ(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = (C21328218Rx) obj;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.upl.vi.VideoUploader$upload$1$uploadAuth$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }
}
