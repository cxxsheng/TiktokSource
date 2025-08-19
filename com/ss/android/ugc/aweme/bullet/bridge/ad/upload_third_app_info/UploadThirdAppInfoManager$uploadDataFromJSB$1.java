package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import X.C1552200qNz;
import X.C468370IIe;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$uploadDataFromJSB$1", f = "UploadThirdAppInfoManager.kt", i = {0, 1}, l = {207, MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes3.dex */
public final class UploadThirdAppInfoManager$uploadDataFromJSB$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AdInfo $adInfo;
    public final /* synthetic */ AppInfo $appInfo;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C468370IIe $dbHelper;
    public final /* synthetic */ CompletableJob $job;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadThirdAppInfoManager$uploadDataFromJSB$1(AdInfo adInfo, CompletableJob completableJob, C468370IIe c468370IIe, Context context, AppInfo appInfo, Continuation<? super UploadThirdAppInfoManager$uploadDataFromJSB$1> continuation) {
        super(2, continuation);
        this.$adInfo = adInfo;
        this.$job = completableJob;
        this.$dbHelper = c468370IIe;
        this.$context = context;
        this.$appInfo = appInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadThirdAppInfoManager$uploadDataFromJSB$1(this.$adInfo, this.$job, this.$dbHelper, this.$context, this.$appInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        AdInfo adInfo;
        CompletableJob completableJob;
        C468370IIe c468370IIe;
        Context context;
        AppInfo appInfo;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        mutex = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            mutex.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            mutex.unlock(null);
                            throw th;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                appInfo = (AppInfo) this.L$5;
                context = (Context) this.L$4;
                c468370IIe = (C468370IIe) this.L$3;
                completableJob = (CompletableJob) this.L$2;
                adInfo = (AdInfo) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                mutex = UploadThirdAppInfoManager.LIZIZ;
                adInfo = this.$adInfo;
                completableJob = this.$job;
                c468370IIe = this.$dbHelper;
                context = this.$context;
                appInfo = this.$appInfo;
                this.L$0 = mutex;
                this.L$1 = adInfo;
                this.L$2 = completableJob;
                this.L$3 = c468370IIe;
                this.L$4 = context;
                this.L$5 = appInfo;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C1552200qNz.LIZ("load_jsb_data", adInfo, false, false, false);
            UploadThirdAppInfoManager uploadThirdAppInfoManager = UploadThirdAppInfoManager.LIZ;
            uploadThirdAppInfoManager.getClass();
            UploadThirdAppInfoRequestBody uploadThirdAppInfoRequestBody = new UploadThirdAppInfoRequestBody(UploadThirdAppInfoManager.LIZLLL(context), appInfo, adInfo);
            this.L$0 = mutex;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.label = 2;
            if (uploadThirdAppInfoManager.LJFF(completableJob, c468370IIe, uploadThirdAppInfoRequestBody, 0, false, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            mutex.unlock(null);
            throw th;
        }
    }
}
