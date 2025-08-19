package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import androidx.core.view.MotionEventCompat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoApi$uploadThirdAppInfoAsync$2", f = "UploadThirdAppInfoApi.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UploadThirdAppInfoApi$uploadThirdAppInfoAsync$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ boolean $isFromCache;
    public final /* synthetic */ boolean $isRetry;
    public final /* synthetic */ UploadThirdAppInfoRequestBody $requestBody;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadThirdAppInfoApi$uploadThirdAppInfoAsync$2(UploadThirdAppInfoRequestBody uploadThirdAppInfoRequestBody, boolean z, boolean z2, Continuation<? super UploadThirdAppInfoApi$uploadThirdAppInfoAsync$2> continuation) {
        super(2, continuation);
        this.$requestBody = uploadThirdAppInfoRequestBody;
        this.$isRetry = z;
        this.$isFromCache = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadThirdAppInfoApi$uploadThirdAppInfoAsync$2(this.$requestBody, this.$isRetry, this.$isFromCache, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 1
            if (r0 == 0) goto L14
            if (r0 != r4) goto Lc
            goto L28
        Lc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L14:
            kotlin.ResultKt.throwOnFailure(r6)
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoApi$RealApi r1 = com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoApi.LIZ     // Catch: java.lang.Exception -> L40
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody r0 = r5.$requestBody     // Catch: java.lang.Exception -> L40
            kotlinx.coroutines.Deferred r0 = r1.uploadThirdAppInfoAsync(r0)     // Catch: java.lang.Exception -> L40
            r5.label = r4     // Catch: java.lang.Exception -> L40
            java.lang.Object r6 = r0.await(r5)     // Catch: java.lang.Exception -> L40
            if (r6 != r2) goto L2b
            return r2
        L28:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L40
        L2b:
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoResponse r6 = (com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoResponse) r6     // Catch: java.lang.Exception -> L40
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.BaseResp r0 = r6.getBaseResp()     // Catch: java.lang.Exception -> L40
            if (r0 == 0) goto L4f
            java.lang.Integer r0 = r0.getStatusCode()     // Catch: java.lang.Exception -> L40
            if (r0 == 0) goto L4f
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L40
            if (r0 != 0) goto L4f
            goto L50
        L40:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bul.br.ad.upl1.UploadThirdAppInfoApi$uploadThirdAppInfoAsync$2"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L4f:
            r4 = 0
        L50:
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody r0 = r5.$requestBody
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.AdInfo r3 = r0.getAdInfo()
            boolean r2 = r5.$isRetry
            boolean r1 = r5.$isFromCache
            java.lang.String r0 = "api_response"
            X.C1552200qNz.LIZ(r0, r3, r2, r1, r4)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoApi$uploadThirdAppInfoAsync$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
