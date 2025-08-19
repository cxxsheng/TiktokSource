package com.ss.android.ugc.aweme.account.saas.impl.biz;

import X.C01H8;
import X.C01H9;
import X.C0UR0;
import X.C0UXL;
import X.C0UXM;
import X.C0UXN;
import X.C0UXO;
import X.C0V2I;
import X.C0V2J;
import X.C0V2S;
import X.C0V2Z;
import X.C0VE1;
import X.C776420UQz;
import X.C778610UZk;
import X.C794160Uyp;
import X.C795260V1l;
import X.InterfaceC793810UyG;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.sdk.account.api.ICommonRequestApi;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.saas.api.bean.IntegratedLoginParams;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes13.dex */
public final class NetworkServiceImpl implements InterfaceC793810UyG, C0V2S {
    public final DIContainer a;
    public final ICommonRequestApi b = BDAccountDelegate.getCommonRequestProxy();

    @Override // X.C0V2S
    public final DIContainer BH() {
        return this.a;
    }

    public NetworkServiceImpl(DIContainer dIContainer) {
        this.a = dIContainer;
    }

    public static Map LJJIJ(C01H9 c01h9) {
        Intrinsics.checkNotNullParameter(c01h9, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(c01h9.toMap());
        linkedHashMap.put("is_from_iesaccountsaas", ProfileManager.VERSION);
        return linkedHashMap;
    }

    public static void LJJIIZ(BaseApiResponse baseApiResponse, CommonRequestResponse commonRequestResponse) {
        baseApiResponse.copyFromBase(commonRequestResponse);
        baseApiResponse.mErrorCodeTask = commonRequestResponse.mErrorCodeTask;
        baseApiResponse.rawErrorCodeList = commonRequestResponse.rawErrorCodeList;
    }

    @Override // X.InterfaceC793810UyG
    public final Object LIZLLL(C0UXL c0uxl, Map<String, String> map, Continuation<? super CommonRequestResponse> continuation) {
        return LJJIIZI("/passport/email/send_code/", c0uxl, map, continuation);
    }

    @Override // X.InterfaceC793810UyG
    public final Object LJFF(C01H8 c01h8, Map<String, String> map, Continuation<? super CommonRequestResponse> continuation) {
        return LJJIIZI("/passport/account/before_register/check/", c01h8, map, continuation);
    }

    @Override // X.InterfaceC793810UyG
    public final Object LJIIJ(C0UXN c0uxn, Map<String, String> map, Continuation<? super CommonRequestResponse> continuation) {
        return LJJIIZI("/passport/auth/one_login_with_mask_mobile/", c0uxn, map, continuation);
    }

    @Override // X.InterfaceC793810UyG
    public final Object LJIIL(C0UXM c0uxm, Map<String, String> map, Continuation<? super CommonRequestResponse> continuation) {
        return LJJIIZI("/passport/email/quick_login/", c0uxm, map, continuation);
    }

    @Override // X.InterfaceC793810UyG
    public final Object LJIILLIIL(C0UR0 c0ur0, Map<String, String> map, Continuation<? super CommonRequestResponse> continuation) {
        return LJJIIZI("/passport/upsms/login/", c0ur0, map, continuation);
    }

    @Override // X.InterfaceC793810UyG
    public final Object LJIIZILJ(IntegratedLoginParams integratedLoginParams, Map<String, String> map, Continuation<? super CommonRequestResponse> continuation) {
        return LJJIIZI("/passport/complex_env/one_login/", integratedLoginParams, map, continuation);
    }

    @Override // X.InterfaceC793810UyG
    public final Object LJIJI(C778610UZk c778610UZk, Map<String, String> map, Continuation<? super CommonRequestResponse> continuation) {
        return LJJIIZI("/passport/mobile/sms_login/", c778610UZk, map, continuation);
    }

    @Override // X.InterfaceC793810UyG
    public final Object LJIJJ(C795260V1l c795260V1l, Map<String, String> map, Continuation<? super CommonRequestResponse> continuation) {
        return LJJIIZI("/passport/auth/login/", c795260V1l, map, continuation);
    }

    @Override // X.InterfaceC793810UyG
    public final Object LJJIFFI(C776420UQz c776420UQz, Map<String, String> map, Continuation<? super CommonRequestResponse> continuation) {
        return LJJIIZI("/passport/mobile/assist_mobile/register/", c776420UQz, map, continuation);
    }

    @Override // X.InterfaceC793810UyG
    public final Object LJJII(C0UXO c0uxo, Map<String, String> map, Continuation<? super CommonRequestResponse> continuation) {
        return LJJIIZI("/passport/auth/validate_mobile_login/", c0uxo, map, continuation);
    }

    @Override // X.InterfaceC793810UyG
    public final Object LIZ(C794160Uyp c794160Uyp, Map<String, String> map, Continuation<? super CommonRequestResponse> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ICommonRequestApi iCommonRequestApi = this.b;
        if (iCommonRequestApi != null) {
            iCommonRequestApi.LJ("/passport/mobile/send_code/", map, LJJIJ(c794160Uyp), new C0V2I(new C0V2J(this.a, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V2M
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    CancellableContinuation<CommonRequestResponse> cancellableContinuation = cancellableContinuationImpl;
                    if (baseApiResponse == null) {
                        baseApiResponse = new CommonRequestResponse(false);
                    }
                    Result.m1866constructorimpl(baseApiResponse);
                    cancellableContinuation.resumeWith(baseApiResponse);
                }
            }), c794160Uyp, map, this.a));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Override // X.InterfaceC793810UyG
    public final Object LJI(C0V2Z c0v2z, Map<String, String> map, Continuation<? super C0VE1> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ICommonRequestApi iCommonRequestApi = this.b;
        if (iCommonRequestApi != null) {
            iCommonRequestApi.LIZ("/passport/device/trust_users/", map, LJJIJ(c0v2z), new C0V2J(this.a, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V1N
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    if (baseApiResponse != null && baseApiResponse.success && baseApiResponse.result != null) {
                        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(baseApiResponse.result), (Class<Object>) C0VE1.class);
                        Continuation<C0VE1> continuation2 = safeContinuation;
                        Result.m1866constructorimpl(objFromJson);
                        continuation2.resumeWith(objFromJson);
                        return;
                    }
                    Continuation<C0VE1> continuation3 = safeContinuation;
                    Result.m1866constructorimpl(null);
                    continuation3.resumeWith(null);
                }
            }));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    @Override // X.InterfaceC793810UyG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(X.C0UXR r8, java.util.Map<java.lang.String, java.lang.String> r9, kotlin.coroutines.Continuation<? super X.C0V19<X.C794240Uyx>> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$phonePasswordLogin$1
            if (r0 == 0) goto L69
            r3 = r10
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$phonePasswordLogin$1 r3 = (com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$phonePasswordLogin$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L69
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r6 = r3.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r5 = 1
            if (r0 == 0) goto L55
            if (r0 != r5) goto L6f
            java.lang.Object r8 = r3.L$1
            X.0UXR r8 = (X.C0UXR) r8
            java.lang.Object r4 = r3.L$0
            kotlin.ResultKt.throwOnFailure(r6)
        L28:
            com.bytedance.sdk.account.api.response.CommonRequestResponse r6 = (com.bytedance.sdk.account.api.response.CommonRequestResponse) r6
            X.0Uyx r3 = new X.0Uyx
            java.lang.String r2 = r8.LIZIZ
            java.lang.String r1 = r8.LIZJ
            java.lang.String r0 = r8.LIZLLL
            r3.<init>(r2, r1, r0)
            X.0VjK r0 = r6.LIZ
            r3.LJFF = r0
            org.json.JSONObject r0 = r6.result
            r3.LIZLLL = r0
            if (r0 == 0) goto L42
            X.C0V2N.LIZJ(r3, r0)
        L42:
            X.0V19 r1 = new X.0V19
            boolean r0 = r6.success
            if (r0 == r5) goto L49
            r5 = 0
        L49:
            r0 = 10055(0x2747, float:1.409E-41)
            r1.<init>(r5, r0, r3)
            r4.getClass()
            LJJIIZ(r1, r6)
            return r1
        L55:
            kotlin.ResultKt.throwOnFailure(r6)
            r3.L$0 = r7
            r3.L$1 = r8
            r3.label = r5
            java.lang.String r0 = "/passport/user/login/"
            java.lang.Object r6 = r7.LJJIIZI(r0, r8, r9, r3)
            if (r6 != r1) goto L67
            return r1
        L67:
            r4 = r7
            goto L28
        L69:
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$phonePasswordLogin$1 r3 = new com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$phonePasswordLogin$1
            r3.<init>(r7, r10)
            goto L12
        L6f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl.LJIIIZ(X.0UXR, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    @Override // X.InterfaceC793810UyG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(X.C778610UZk r9, java.util.Map<java.lang.String, java.lang.String> r10, kotlin.coroutines.Continuation<? super X.C0V19<X.C794230Uyw>> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$smsLogin$1
            if (r0 == 0) goto L69
            r3 = r11
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$smsLogin$1 r3 = (com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$smsLogin$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L69
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r5 = r3.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r6 = 1
            if (r0 == 0) goto L57
            if (r0 != r6) goto L7c
            java.lang.Object r9 = r3.L$1
            X.0UZk r9 = (X.C778610UZk) r9
            java.lang.Object r4 = r3.L$0
            kotlin.ResultKt.throwOnFailure(r5)
        L28:
            com.bytedance.sdk.account.api.response.CommonRequestResponse r5 = (com.bytedance.sdk.account.api.response.CommonRequestResponse) r5
            X.0Uyw r3 = new X.0Uyw
            java.lang.String r7 = r9.LIZ
            java.lang.String r2 = r9.LIZIZ
            java.lang.Integer r1 = r9.LJ
            java.lang.String r0 = r9.LIZLLL
            r3.<init>(r7, r2, r1, r0)
            org.json.JSONObject r1 = r5.result
            r3.LIZLLL = r1
            boolean r0 = r5.success
            r2 = 10055(0x2747, float:1.409E-41)
            if (r0 == 0) goto L6f
            if (r1 == 0) goto L4b
            org.json.JSONObject r0 = r5.data
            if (r0 == 0) goto L4b
            X.0VjK r0 = r5.LIZ
            r3.LJFF = r0
        L4b:
            X.0V19 r1 = new X.0V19
            r1.<init>(r6, r2, r3)
            r4.getClass()
            LJJIIZ(r1, r5)
            return r1
        L57:
            kotlin.ResultKt.throwOnFailure(r5)
            r3.L$0 = r8
            r3.L$1 = r9
            r3.label = r6
            java.lang.Object r5 = r8.LJIJI(r9, r10, r3)
            if (r5 != r1) goto L67
            return r1
        L67:
            r4 = r8
            goto L28
        L69:
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$smsLogin$1 r3 = new com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$smsLogin$1
            r3.<init>(r8, r11)
            goto L12
        L6f:
            X.0V19 r1 = new X.0V19
            r0 = 0
            r1.<init>(r0, r2, r3)
            r4.getClass()
            LJJIIZ(r1, r5)
            return r1
        L7c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl.LJII(X.0UZk, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    @Override // X.InterfaceC793810UyG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(X.C0UXQ r9, java.util.Map<java.lang.String, java.lang.String> r10, kotlin.coroutines.Continuation<? super X.C0V19<X.C794220Uyv>> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$forceBindPhoneLogin$1
            if (r0 == 0) goto L7f
            r3 = r11
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$forceBindPhoneLogin$1 r3 = (com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$forceBindPhoneLogin$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7f
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r5 = r3.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r7 = 1
            if (r0 == 0) goto L6b
            if (r0 != r7) goto L85
            java.lang.Object r9 = r3.L$1
            X.0UXQ r9 = (X.C0UXQ) r9
            java.lang.Object r6 = r3.L$0
            kotlin.ResultKt.throwOnFailure(r5)
        L28:
            com.bytedance.sdk.account.api.response.CommonRequestResponse r5 = (com.bytedance.sdk.account.api.response.CommonRequestResponse) r5
            X.0Uyv r4 = new X.0Uyv
            java.lang.String r3 = r9.LIZ
            java.lang.String r2 = ""
            if (r3 != 0) goto L33
            r3 = r2
        L33:
            java.lang.String r1 = r9.LIZIZ
            if (r1 != 0) goto L38
            r1 = r2
        L38:
            java.lang.String r0 = r9.LIZJ
            if (r0 == 0) goto L3d
            r2 = r0
        L3d:
            r4.<init>(r3, r1, r2)
            org.json.JSONObject r0 = r5.result
            if (r0 == 0) goto L47
            X.C0V2N.LIZJ(r4, r0)
        L47:
            X.0V19 r2 = new X.0V19
            boolean r0 = r5.success
            if (r0 == r7) goto L4e
            r7 = 0
        L4e:
            r0 = 10055(0x2747, float:1.409E-41)
            r2.<init>(r7, r0, r4)
            r6.getClass()
            LJJIIZ(r2, r5)
            org.json.JSONObject r1 = r5.data
            org.json.JSONObject r0 = r2.result
            r4.LIZLLL = r0
            if (r1 == 0) goto L66
            java.lang.String r0 = "result_code"
            r1.optString(r0)
        L66:
            X.0VjK r0 = r5.LIZ
            r4.LJFF = r0
            return r2
        L6b:
            kotlin.ResultKt.throwOnFailure(r5)
            r3.L$0 = r8
            r3.L$1 = r9
            r3.label = r7
            java.lang.String r0 = "/passport/mobile/bind_login/"
            java.lang.Object r5 = r8.LJJIIZI(r0, r9, r10, r3)
            if (r5 != r1) goto L7d
            return r1
        L7d:
            r6 = r8
            goto L28
        L7f:
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$forceBindPhoneLogin$1 r3 = new com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$forceBindPhoneLogin$1
            r3.<init>(r8, r11)
            goto L12
        L85:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl.LJIIJJI(X.0UXQ, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    @Override // X.InterfaceC793810UyG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILJJIL(X.C406001bD r6, java.util.Map<java.lang.String, java.lang.String> r7, kotlin.coroutines.Continuation<? super X.C0V2G> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$getQrcode$1
            if (r0 == 0) goto L85
            r3 = r8
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$getQrcode$1 r3 = (com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$getQrcode$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L85
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r4 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r0 = 1
            if (r1 == 0) goto L73
            if (r1 != r0) goto L8b
            java.lang.Object r2 = r3.L$0
            kotlin.ResultKt.throwOnFailure(r4)
        L24:
            com.bytedance.sdk.account.api.response.CommonRequestResponse r4 = (com.bytedance.sdk.account.api.response.CommonRequestResponse) r4
            X.0V2G r3 = new X.0V2G
            boolean r1 = r4.success
            r0 = 10055(0x2747, float:1.409E-41)
            r3.<init>(r1, r0)
            r2.getClass()
            LJJIIZ(r3, r4)
            org.json.JSONObject r0 = r4.result
            r3.result = r0
            org.json.JSONObject r2 = r4.data
            r1 = 0
            if (r2 == 0) goto L71
            java.lang.String r0 = "qrcode"
            java.lang.String r0 = r2.optString(r0)
        L44:
            r3.LIZ = r0
            if (r2 == 0) goto L53
            java.lang.String r0 = "qrcode_index_url"
            r2.optString(r0)
            java.lang.String r0 = "token"
            java.lang.String r1 = r2.optString(r0)
        L53:
            r3.LIZIZ = r1
            if (r2 == 0) goto L70
            java.lang.String r0 = "app_name"
            r2.optString(r0)
            java.lang.String r0 = "web_name"
            r2.optString(r0)
            java.lang.String r0 = "expire_time"
            r2.optLong(r0)
            java.lang.String r0 = "is_frontier"
            r2.optBoolean(r0)
            java.lang.String r0 = "frontier_params"
            r2.optJSONObject(r0)
        L70:
            return r3
        L71:
            r0 = r1
            goto L44
        L73:
            kotlin.ResultKt.throwOnFailure(r4)
            r3.L$0 = r5
            r3.label = r0
            java.lang.String r0 = "/passport/mobile/get_qrcode/"
            java.lang.Object r4 = r5.LJJIIZI(r0, r6, r7, r3)
            if (r4 != r2) goto L83
            return r2
        L83:
            r2 = r5
            goto L24
        L85:
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$getQrcode$1 r3 = new com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$getQrcode$1
            r3.<init>(r5, r8)
            goto L12
        L8b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl.LJIILJJIL(X.01bD, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    @Override // X.InterfaceC793810UyG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIL(X.C0UXR r14, java.util.Map<java.lang.String, java.lang.String> r15, kotlin.coroutines.Continuation<? super X.C0V19<X.C794250Uyy>> r16) {
        /*
            r13 = this;
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$emailPasswordLogin$1
            if (r0 == 0) goto L73
            r4 = r3
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$emailPasswordLogin$1 r4 = (com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$emailPasswordLogin$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L73
            int r2 = r2 - r1
            r4.label = r2
        L14:
            java.lang.Object r3 = r4.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L5f
            if (r0 != r2) goto L79
            java.lang.Object r14 = r4.L$1
            X.0UXR r14 = (X.C0UXR) r14
            java.lang.Object r4 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            com.bytedance.sdk.account.api.response.CommonRequestResponse r3 = (com.bytedance.sdk.account.api.response.CommonRequestResponse) r3
            X.0Uyy r5 = new X.0Uyy
            java.lang.String r6 = r14.LIZ
            java.lang.String r7 = ""
            java.lang.String r8 = ""
            java.lang.String r9 = ""
            java.lang.String r10 = r14.LIZJ
            java.lang.String r11 = ""
            java.lang.String r12 = r14.LIZLLL
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            X.0VjK r0 = r3.LIZ
            r5.LJI = r0
            org.json.JSONObject r0 = r3.result
            r5.LIZLLL = r0
            if (r0 == 0) goto L4c
            X.C0V2N.LIZJ(r5, r0)
        L4c:
            X.0V19 r1 = new X.0V19
            boolean r0 = r3.success
            if (r0 == r2) goto L53
            r2 = 0
        L53:
            r0 = 10055(0x2747, float:1.409E-41)
            r1.<init>(r2, r0, r5)
            r4.getClass()
            LJJIIZ(r1, r3)
            return r1
        L5f:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r13
            r4.L$1 = r14
            r4.label = r2
            java.lang.String r0 = "/passport/user/login/"
            java.lang.Object r3 = r13.LJJIIZI(r0, r14, r15, r4)
            if (r3 != r1) goto L71
            return r1
        L71:
            r4 = r13
            goto L2a
        L73:
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$emailPasswordLogin$1 r4 = new com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$emailPasswordLogin$1
            r4.<init>(r13, r3)
            goto L14
        L79:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl.LJIL(X.0UXR, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    @Override // X.InterfaceC793810UyG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJ(X.C0UXP r7, java.util.Map<java.lang.String, java.lang.String> r8, kotlin.coroutines.Continuation<? super X.C795340V1t> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$shareLogin$1
            if (r0 == 0) goto L73
            r3 = r9
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$shareLogin$1 r3 = (com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$shareLogin$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L73
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r4 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r0 = 1
            if (r1 == 0) goto L61
            if (r1 != r0) goto L79
            java.lang.Object r5 = r3.L$0
            kotlin.ResultKt.throwOnFailure(r4)
        L24:
            com.bytedance.sdk.account.api.response.CommonRequestResponse r4 = (com.bytedance.sdk.account.api.response.CommonRequestResponse) r4
            X.0V2V r3 = new X.0V2V
            r3.<init>()
            org.json.JSONObject r0 = r4.data
            X.C0V2T.LIZIZ(r3, r0)
            org.json.JSONObject r0 = r4.result
            X.0VjK r0 = X.C0V2W.LIZ(r0)
            r3.LJ = r0
            X.0V1t r2 = new X.0V1t
            boolean r1 = r4.success
            int r0 = r4.api
            r2.<init>(r1, r0)
            r5.getClass()
            LJJIIZ(r2, r4)
            boolean r0 = r2.success
            if (r0 == 0) goto L54
            X.0VjK r0 = r3.LJ
            r2.LIZ = r0
        L4f:
            org.json.JSONObject r0 = r4.result
            r2.result = r0
            return r2
        L54:
            int r0 = r3.LIZ
            r2.error = r0
            java.lang.String r0 = r3.LIZIZ
            r2.errorMsg = r0
            java.lang.String r0 = r3.LIZJ
            r2.LIZLLL = r0
            goto L4f
        L61:
            kotlin.ResultKt.throwOnFailure(r4)
            r3.L$0 = r6
            r3.label = r0
            java.lang.String r0 = "/passport/auth/share_login/"
            java.lang.Object r4 = r6.LJJIIZI(r0, r7, r8, r3)
            if (r4 != r2) goto L71
            return r2
        L71:
            r5 = r6
            goto L24
        L73:
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$shareLogin$1 r3 = new com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$shareLogin$1
            r3.<init>(r6, r9)
            goto L12
        L79:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl.LJJ(X.0UXP, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    @Override // X.InterfaceC793810UyG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJI(X.C794160Uyp r18, java.util.Map<java.lang.String, java.lang.String> r19, kotlin.coroutines.Continuation<? super X.C0V19<X.C0VFW>> r20) {
        /*
            r17 = this;
            r3 = r20
            r4 = r18
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$sendSmsCode$1
            r7 = r17
            if (r0 == 0) goto L88
            r6 = r3
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$sendSmsCode$1 r6 = (com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$sendSmsCode$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L88
            int r2 = r2 - r1
            r6.label = r2
        L18:
            java.lang.Object r3 = r6.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 1
            if (r0 == 0) goto L74
            if (r0 != r5) goto Lba
            java.lang.Object r4 = r6.L$1
            X.0Uyp r4 = (X.C794160Uyp) r4
            java.lang.Object r2 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r3)
        L2e:
            com.bytedance.sdk.account.api.response.CommonRequestResponse r3 = (com.bytedance.sdk.account.api.response.CommonRequestResponse) r3
            X.0VFW r7 = new X.0VFW
            java.lang.String r8 = r4.LIZ
            java.lang.String r11 = r4.LIZIZ
            int r9 = r4.LIZJ
            int r10 = r4.LIZLLL
            java.lang.String r13 = r4.LJ
            int r12 = r4.LJFF
            int r15 = r4.LJI
            java.lang.String r14 = r4.LJII
            java.lang.String r0 = r4.LJIIIIZZ
            r16 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            org.json.JSONObject r0 = r3.result
            r7.LIZLLL = r0
            if (r0 == 0) goto L52
            X.C0V2N.LIZJ(r7, r0)
        L52:
            boolean r0 = r3.success
            r4 = 10055(0x2747, float:1.409E-41)
            if (r0 == 0) goto L8e
            java.lang.String r0 = ""
            r7.LIZIZ = r0
            org.json.JSONObject r6 = r3.data
            java.lang.String r1 = "retry_time"
            r0 = 30
            int r0 = r6.optInt(r1, r0)
            r7.LJIIJJI = r0
            X.0V19 r1 = new X.0V19
            r1.<init>(r5, r4, r7)
            r2.getClass()
            LJJIIZ(r1, r3)
            return r1
        L74:
            kotlin.ResultKt.throwOnFailure(r3)
            r6.L$0 = r7
            r6.L$1 = r4
            r6.label = r5
            r0 = r19
            java.lang.Object r3 = r7.LIZ(r4, r0, r6)
            if (r3 != r1) goto L86
            return r1
        L86:
            r2 = r7
            goto L2e
        L88:
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$sendSmsCode$1 r6 = new com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$sendSmsCode$1
            r6.<init>(r7, r3)
            goto L18
        L8e:
            int r0 = r3.error
            r7.LIZ = r0
            java.lang.String r0 = r3.errorMsg
            r7.LIZIZ = r0
            org.json.JSONObject r1 = r3.data
            if (r1 == 0) goto Lb8
            java.lang.String r0 = "next_url"
            java.lang.String r0 = r1.optString(r0)
        La0:
            r7.LJII = r0
            org.json.JSONObject r1 = r3.data
            if (r1 == 0) goto Lab
            java.lang.String r0 = "dialog_tips"
            r1.optString(r0)
        Lab:
            X.0V19 r1 = new X.0V19
            r0 = 0
            r1.<init>(r0, r4, r7)
            r2.getClass()
            LJJIIZ(r1, r3)
            return r1
        Lb8:
            r0 = 0
            goto La0
        Lba:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl.LJJI(X.0Uyp, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    @Override // X.InterfaceC793810UyG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIIJZLJL(X.C449501iE r6, java.util.Map<java.lang.String, java.lang.String> r7, kotlin.coroutines.Continuation<? super X.C0V2H> r8) throws org.json.JSONException {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$checkQrcodeScanStatus$1
            if (r0 == 0) goto L97
            r3 = r8
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$checkQrcodeScanStatus$1 r3 = (com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$checkQrcodeScanStatus$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L97
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r4 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r0 = 1
            if (r1 == 0) goto L85
            if (r1 != r0) goto L9e
            java.lang.Object r2 = r3.L$0
            kotlin.ResultKt.throwOnFailure(r4)
        L24:
            com.bytedance.sdk.account.api.response.CommonRequestResponse r4 = (com.bytedance.sdk.account.api.response.CommonRequestResponse) r4
            X.0V2H r3 = new X.0V2H
            boolean r1 = r4.success
            r0 = 10055(0x2747, float:1.409E-41)
            r3.<init>(r1, r0)
            r2.getClass()
            LJJIIZ(r3, r4)
            org.json.JSONObject r1 = r4.data
            if (r1 == 0) goto L83
            java.lang.String r0 = "qrcode"
            r1.optString(r0)
            java.lang.String r0 = "status"
            java.lang.String r0 = r1.optString(r0)
        L44:
            r3.LJ = r0
            if (r1 == 0) goto L82
            java.lang.String r0 = "app_name"
            r1.optString(r0)
            java.lang.String r0 = "web_name"
            r1.optString(r0)
            java.lang.String r0 = "qrcode_index_url"
            r1.optString(r0)
            java.lang.String r0 = "token"
            r1.optString(r0)
            java.lang.String r0 = "redirect_url"
            r1.optString(r0)
            java.lang.String r0 = "extra"
            r1.optString(r0)
            java.lang.String r0 = "scan_app_id"
            r1.optInt(r0)
            java.lang.String r0 = "user_data"
            org.json.JSONObject r2 = r1.optJSONObject(r0)
            if (r2 == 0) goto L82
            org.json.JSONObject r1 = r3.result
            java.lang.String r0 = "data"
            r1.put(r0, r2)
            org.json.JSONObject r0 = r3.result
            X.0VjK r0 = X.C0V2T.LIZJ(r0, r2)
            r3.LIZ = r0
        L82:
            return r3
        L83:
            r0 = 0
            goto L44
        L85:
            kotlin.ResultKt.throwOnFailure(r4)
            r3.L$0 = r5
            r3.label = r0
            java.lang.String r0 = "/passport/mobile/check_qrconnect/"
            java.lang.Object r4 = r5.LJJIIZI(r0, r6, r7, r3)
            if (r4 != r2) goto L95
            return r2
        L95:
            r2 = r5
            goto L24
        L97:
            com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$checkQrcodeScanStatus$1 r3 = new com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl$checkQrcodeScanStatus$1
            r3.<init>(r5, r8)
            goto L12
        L9e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl.LJJIIJZLJL(X.01iE, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LJJIIZI(String str, C01H9 c01h9, Map<String, String> map, Continuation<? super CommonRequestResponse> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ICommonRequestApi iCommonRequestApi = this.b;
        if (iCommonRequestApi != null) {
            iCommonRequestApi.LIZ(str, map, LJJIJ(c01h9), new C0V2J(this.a, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V2L
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    CancellableContinuation<CommonRequestResponse> cancellableContinuation = cancellableContinuationImpl;
                    if (baseApiResponse == null) {
                        baseApiResponse = new CommonRequestResponse(false);
                    }
                    Result.m1866constructorimpl(baseApiResponse);
                    cancellableContinuation.resumeWith(baseApiResponse);
                }
            }));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
