package com.bytedance.ies.ugc.aweme.classroom.uploader.image;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.uploader.api.GetImageXUploadTokenResponse;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.uploader.image.ImageXUploader$upload$1$uploadAuth$1", f = "ImageXUploader.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ImageXUploader$upload$1$uploadAuth$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends GetImageXUploadTokenResponse>>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public ImageXUploader$upload$1$uploadAuth$1(Continuation<? super ImageXUploader$upload$1$uploadAuth$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageXUploader$upload$1$uploadAuth$1 imageXUploader$upload$1$uploadAuth$1 = new ImageXUploader$upload$1$uploadAuth$1(continuation);
        imageXUploader$upload$1$uploadAuth$1.L$0 = obj;
        return imageXUploader$upload$1$uploadAuth$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends GetImageXUploadTokenResponse>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<GetImageXUploadTokenResponse>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<GetImageXUploadTokenResponse>> continuation) {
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
                Lazy lazy = AuthRepository.LIZ;
                this.label = 1;
                obj = AuthRepository.LIZ(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = (GetImageXUploadTokenResponse) obj;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.upl.ima.ImageXUploader$upload$1$uploadAuth$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }
}
