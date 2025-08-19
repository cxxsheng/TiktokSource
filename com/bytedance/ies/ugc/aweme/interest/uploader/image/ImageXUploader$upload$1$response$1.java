package com.bytedance.ies.ugc.aweme.interest.uploader.image;

import X.C098S;
import X.C411820Fyb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.interest.api.AlbumUploadAuthResponse;
import com.bytedance.ies.ugc.aweme.interest.api.ImageXAuthData;
import com.bytedance.ies.ugc.aweme.interest.api.InterestAlbumApi;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.uploader.image.ImageXUploader$upload$1$response$1", f = "ImageXUploader.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageXUploader$upload$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends ImageXAuthData>>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public ImageXUploader$upload$1$response$1(Continuation<? super ImageXUploader$upload$1$response$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImageXUploader$upload$1$response$1 imageXUploader$upload$1$response$1 = new ImageXUploader$upload$1$response$1(continuation);
        imageXUploader$upload$1$response$1.L$0 = obj;
        return imageXUploader$upload$1$response$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends ImageXAuthData>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<ImageXAuthData>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<ImageXAuthData>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object uploadAuth = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(uploadAuth);
            } else {
                ResultKt.throwOnFailure(uploadAuth);
                InterestAlbumApi.LIZ.getClass();
                InterestAlbumApi interestAlbumApiLIZ = C411820Fyb.LIZ();
                Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("media_type", ProfileManager.VERSION), TuplesKt.to("activity_id", "0"), TuplesKt.to("album_id", "0"));
                this.label = 1;
                uploadAuth = interestAlbumApiLIZ.getUploadAuth(mapMapOf, this);
                if (uploadAuth == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AlbumUploadAuthResponse albumUploadAuthResponse = (AlbumUploadAuthResponse) uploadAuth;
            if (C098S.LIZIZ(albumUploadAuthResponse.getCanUpload())) {
                objCreateFailure = albumUploadAuthResponse.getImageAuthData();
            } else {
                objCreateFailure = new ImageXAuthData(null, null, null, 0L, 0L, null, null);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.int27.upl.ima.ImageXUploader$upload$1$response$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }
}
