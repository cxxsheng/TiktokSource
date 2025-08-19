package com.bytedance.ies.ugc.aweme.classroom.uploader.auth;

import X.C0X0O;
import androidx.core.view.MotionEventCompat;
import com.bytedance.classroom.hostapi.foundation.IHostStorage;
import com.bytedance.classroom.sdk.platform.util.GsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse;
import com.bytedance.ies.ugc.aweme.classroom.uploader.api.GetImageXUploadTokenResponse;
import com.bytedance.ies.ugc.aweme.classroom.uploader.api.UploadApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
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
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.uploader.auth.AuthRepository$getImageXUploadAuth$2", f = "AuthRepository.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {"$this$withContext", "serviceId"}, s = {"L$0", "L$1"})
/* loaded from: classes14.dex */
public final class AuthRepository$getImageXUploadAuth$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetImageXUploadTokenResponse>, Object> {
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    public AuthRepository$getImageXUploadAuth$2(Continuation<? super AuthRepository$getImageXUploadAuth$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AuthRepository$getImageXUploadAuth$2 authRepository$getImageXUploadAuth$2 = new AuthRepository$getImageXUploadAuth$2(continuation);
        authRepository$getImageXUploadAuth$2.L$0 = obj;
        return authRepository$getImageXUploadAuth$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetImageXUploadTokenResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        boolean z;
        Object objCreateFailure;
        Object imageXUploadTokenRequest = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        long jLongValue = 0;
        Object objCreateFailure2 = null;
        if (i != 0) {
            if (i == 1) {
                str = (String) this.L$1;
                ResultKt.throwOnFailure(imageXUploadTokenRequest);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(imageXUploadTokenRequest);
            Object obj2 = this.L$0;
            Lazy lazy = AuthRepository.LIZ;
            if (((Number) lazy.getValue()).longValue() != 0 && ((Number) lazy.getValue()).longValue() > System.currentTimeMillis()) {
                Lazy lazy2 = AuthRepository.LIZIZ;
                String str2 = (String) lazy2.getValue();
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    str2 = null;
                }
                if (str2 != null) {
                    try {
                        Lazy lazy3 = GsonUtils.LIZ;
                        objCreateFailure = (GetImageXUploadTokenResponse) GsonProtectorUtils.fromJson((Gson) GsonUtils.LIZ.getValue(), (String) lazy2.getValue(), GetImageXUploadTokenResponse.class);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.upl.aut.AuthRepository$getImageXUploadAuth$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    if (objCreateFailure != null) {
                        return objCreateFailure;
                    }
                }
            }
            UploadApi.UploaderApi uploaderApi = UploadApi.LIZ;
            this.L$0 = obj2;
            str = "rn64tuskym";
            this.L$1 = "rn64tuskym";
            this.label = 1;
            imageXUploadTokenRequest = UploadApi.LIZ.getImageXUploadTokenRequest("rn64tuskym", this);
            if (imageXUploadTokenRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        GetImageXUploadTokenResponse getImageXUploadTokenResponse = (GetImageXUploadTokenResponse) ((ClassroomApiResponse) imageXUploadTokenRequest).getData();
        if (getImageXUploadTokenResponse != null) {
            try {
                IHostStorage iHostStorage = (IHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
                if (iHostStorage != null) {
                    Lazy lazy4 = AuthRepository.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("expire_time_");
                    sb.append(str);
                    String strRelease = StringBuilderCache.release(sb);
                    Long expireTime = getImageXUploadTokenResponse.getExpireTime();
                    if (expireTime != null) {
                        jLongValue = expireTime.longValue();
                    }
                    iHostStorage.storeLong("classroom_upload_auth", strRelease, jLongValue);
                }
                IHostStorage iHostStorage2 = (IHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
                if (iHostStorage2 != null) {
                    Lazy lazy5 = AuthRepository.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("auth_data_");
                    sb2.append(str);
                    iHostStorage2.storeString("classroom_upload_auth", StringBuilderCache.release(sb2), GsonUtils.LIZ(getImageXUploadTokenResponse));
                    objCreateFailure2 = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.cla.upl.aut.AuthRepository$getImageXUploadAuth$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Result.m1865boximpl(objCreateFailure2);
        }
        return getImageXUploadTokenResponse;
    }
}
