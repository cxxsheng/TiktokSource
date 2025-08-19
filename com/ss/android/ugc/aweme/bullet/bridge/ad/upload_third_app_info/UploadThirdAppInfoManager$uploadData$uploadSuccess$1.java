package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import X.C1552200qNz;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$uploadData$uploadSuccess$1", f = "UploadThirdAppInfoManager.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UploadThirdAppInfoManager$uploadData$uploadSuccess$1 extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ boolean $isFromCache;
    public final /* synthetic */ Job $job;
    public final /* synthetic */ UploadThirdAppInfoRequestBody $requestBody;
    public /* synthetic */ int I$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadThirdAppInfoManager$uploadData$uploadSuccess$1(Job job, UploadThirdAppInfoRequestBody uploadThirdAppInfoRequestBody, boolean z, Continuation<? super UploadThirdAppInfoManager$uploadData$uploadSuccess$1> continuation) {
        super(2, continuation);
        this.$job = job;
        this.$requestBody = uploadThirdAppInfoRequestBody;
        this.$isFromCache = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UploadThirdAppInfoManager$uploadData$uploadSuccess$1 uploadThirdAppInfoManager$uploadData$uploadSuccess$1 = new UploadThirdAppInfoManager$uploadData$uploadSuccess$1(this.$job, this.$requestBody, this.$isFromCache, continuation);
        uploadThirdAppInfoManager$uploadData$uploadSuccess$1.I$0 = ((Number) obj).intValue();
        return uploadThirdAppInfoManager$uploadData$uploadSuccess$1;
    }

    public final Object invoke(int i, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Boolean> continuation) {
        return invoke(num.intValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        boolean z;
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
            int i2 = this.I$0;
            UploadThirdAppInfoApi.RealApi realApi = UploadThirdAppInfoApi.LIZ;
            Job job = this.$job;
            UploadThirdAppInfoRequestBody uploadThirdAppInfoRequestBody = this.$requestBody;
            boolean z2 = this.$isFromCache;
            if (i2 > 1) {
                z = true;
            } else {
                z = false;
            }
            this.label = 1;
            C1552200qNz.LIZ("api_request", uploadThirdAppInfoRequestBody.getAdInfo(), z, z2, false);
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(job), new UploadThirdAppInfoApi$uploadThirdAppInfoAsync$2(uploadThirdAppInfoRequestBody, z, z2, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
