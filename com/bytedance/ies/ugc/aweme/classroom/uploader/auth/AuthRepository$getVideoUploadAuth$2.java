package com.bytedance.ies.ugc.aweme.classroom.uploader.auth;

import X.C0X0O;
import X.C21328218Rx;
import com.bytedance.classroom.hostapi.foundation.IHostStorage;
import com.bytedance.classroom.sdk.platform.util.GsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse;
import com.bytedance.ies.ugc.aweme.classroom.uploader.api.UploadApi;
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

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.uploader.auth.AuthRepository$getVideoUploadAuth$2", f = "AuthRepository.kt", i = {0}, l = {66}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
/* loaded from: classes14.dex */
public final class AuthRepository$getVideoUploadAuth$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C21328218Rx>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public AuthRepository$getVideoUploadAuth$2(Continuation<? super AuthRepository$getVideoUploadAuth$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AuthRepository$getVideoUploadAuth$2 authRepository$getVideoUploadAuth$2 = new AuthRepository$getVideoUploadAuth$2(continuation);
        authRepository$getVideoUploadAuth$2.L$0 = obj;
        return authRepository$getVideoUploadAuth$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C21328218Rx> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object objCreateFailure2 = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            Lazy lazy = AuthRepository.LIZJ;
            if (((Number) lazy.getValue()).longValue() != 0 && ((Number) lazy.getValue()).longValue() > System.currentTimeMillis()) {
                Lazy lazy2 = AuthRepository.LIZLLL;
                String str = (String) lazy2.getValue();
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    str = null;
                }
                if (str != null) {
                    try {
                        Lazy lazy3 = GsonUtils.LIZ;
                        objCreateFailure = (C21328218Rx) GsonProtectorUtils.fromJson((Gson) GsonUtils.LIZ.getValue(), (String) lazy2.getValue(), C21328218Rx.class);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.upl.aut.AuthRepository$getVideoUploadAuth$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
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
            this.label = 1;
            obj = UploadApi.LIZ.getVideoUploadToken(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C21328218Rx c21328218Rx = (C21328218Rx) ((ClassroomApiResponse) obj).getData();
        if (c21328218Rx != null) {
            try {
                IHostStorage iHostStorage = (IHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
                if (iHostStorage != null) {
                    Lazy lazy4 = AuthRepository.LIZ;
                    iHostStorage.storeLong("classroom_upload_auth", "expire_time_video", c21328218Rx.LIZIZ());
                }
                IHostStorage iHostStorage2 = (IHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
                if (iHostStorage2 != null) {
                    Lazy lazy5 = AuthRepository.LIZ;
                    iHostStorage2.storeString("classroom_upload_auth", "auth_data_video", GsonUtils.LIZ(c21328218Rx));
                    objCreateFailure2 = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.cla.upl.aut.AuthRepository$getVideoUploadAuth$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Result.m1865boximpl(objCreateFailure2);
        }
        return c21328218Rx;
    }
}
