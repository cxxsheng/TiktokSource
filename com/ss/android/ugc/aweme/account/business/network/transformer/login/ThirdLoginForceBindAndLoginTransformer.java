package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.C0V0Q;
import X.C0V17;
import X.C0V4L;
import X.C0V5I;
import X.C793650Uy0;
import X.C794850Uzw;
import X.C810080VjP;
import X.ExecutorC2017607oZ;
import android.content.Context;
import com.GlobalProxyLancet;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.ThirdLoginForceBindAndLoginTransformer;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsThirdLoginForceBindFragment;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.network.AccountApiInModule;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ThirdLoginForceBindAndLoginTransformer implements MaybeOnSubscribe<C810080VjP> {
    public final BaseAccountFlowFragment LIZ;
    public final C794850Uzw LIZIZ;
    public final HashMap<String, String> LIZJ;

    public static final class BindException extends Throwable {
        public final String errorMsg;

        public final String getErrorMsg() {
            return this.errorMsg;
        }

        public BindException(String str) {
            super(str);
            this.errorMsg = str;
        }
    }

    public final void LIZ(HashMap<String, String> map) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        this.LIZ.appendCommonParams(c793650Uy0, this.LIZJ);
        C0V5I.LIZIZ(this.LIZ, c793650Uy0);
        c793650Uy0.LJ(map);
        Map<String, String> map2 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        C0V4L.LIZJ(AccountMobHelper.LIZLLL(), map2);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0V0P, com.google.common.util.concurrent.FutureCallback] */
    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C810080VjP> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C794850Uzw c794850Uzw = this.LIZIZ;
        String str = c794850Uzw.LIZ;
        String str2 = c794850Uzw.LIZIZ;
        String str3 = c794850Uzw.LIZJ;
        String str4 = c794850Uzw.LIZLLL;
        final ?? r3 = new FutureCallback<C0V17<C0V0Q>>() { // from class: X.0V0P
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                emitter.onError(t2);
                emitter.onComplete();
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(C0V17<C0V0Q> c0v17) {
                boolean z;
                boolean z2;
                Context context;
                int iIntValue;
                String strLIZ;
                BaseApiResponse baseApiResponse;
                C0V0Q c0v0qLIZ;
                C0V0Q c0v0qLIZ2;
                C0V0Q c0v0qLIZ3;
                Integer numLIZIZ;
                C0V0Q c0v0qLIZ4;
                String strLIZ2;
                C0V0Q c0v0qLIZ5;
                C0V0Q c0v0qLIZ6;
                Integer numLIZIZ2;
                C0V17<C0V0Q> c0v172 = c0v17;
                boolean z3 = true;
                if (c0v172 != null && c0v172.LIZIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (c0v172 == null || (c0v0qLIZ6 = c0v172.LIZ()) == null || (numLIZIZ2 = c0v0qLIZ6.LIZIZ()) == null || numLIZIZ2.intValue() != 1057) {
                        z3 = false;
                    }
                    String str5 = "";
                    Integer numLIZIZ3 = null;
                    if (z3) {
                        emitter.onError(new ThirdLoginForceBindAndLoginTransformer.BindException(this.LIZ.getString(R.string.__res_0x7f1108b5)));
                    } else {
                        MaybeEmitter<C810080VjP> maybeEmitter = emitter;
                        if (c0v172 != null && (c0v0qLIZ3 = c0v172.LIZ()) != null && (numLIZIZ = c0v0qLIZ3.LIZIZ()) != null) {
                            iIntValue = numLIZIZ.intValue();
                        } else {
                            iIntValue = -10000;
                        }
                        if (c0v172 == null || (c0v0qLIZ2 = c0v172.LIZ()) == null || (strLIZ = c0v0qLIZ2.LIZ()) == null) {
                            strLIZ = "";
                        }
                        Scene scene = Scene.LOGIN;
                        Step step = Step.PHONE_SMS_THIRD_LOGIN_FORCE_BIND;
                        if (c0v172 != null && (c0v0qLIZ = c0v172.LIZ()) != null) {
                            baseApiResponse = c0v0qLIZ.LIZJ;
                        } else {
                            baseApiResponse = null;
                        }
                        maybeEmitter.onError(new NetworkException(iIntValue, strLIZ, scene, step, null, baseApiResponse));
                    }
                    emitter.onComplete();
                    ThirdLoginForceBindAndLoginTransformer thirdLoginForceBindAndLoginTransformer = this;
                    HashMap<String, String> map = new HashMap<>();
                    map.put("status", "fail");
                    if (c0v172 != null && (c0v0qLIZ5 = c0v172.LIZ()) != null) {
                        numLIZIZ3 = c0v0qLIZ5.LIZIZ();
                    }
                    map.put("error_code", String.valueOf(numLIZIZ3));
                    if (c0v172 != null && (c0v0qLIZ4 = c0v172.LIZ()) != null && (strLIZ2 = c0v0qLIZ4.LIZ()) != null) {
                        str5 = strLIZ2;
                    }
                    map.put("fail_info", str5);
                    thirdLoginForceBindAndLoginTransformer.LIZ(map);
                    return;
                }
                ThirdLoginForceBindAndLoginTransformer thirdLoginForceBindAndLoginTransformer2 = this;
                HashMap<String, String> map2 = new HashMap<>();
                map2.put("status", "success");
                thirdLoginForceBindAndLoginTransformer2.LIZ(map2);
                if (Intrinsics.areEqual(this.LIZIZ.LJI.k, "8502") && (context = this.LIZ.getContext()) != null) {
                    DuxToast.showText(context, R.string.__res_0x7f1166e8);
                }
                final ThirdLoginForceBindAndLoginTransformer thirdLoginForceBindAndLoginTransformer3 = this;
                C794850Uzw c794850Uzw2 = thirdLoginForceBindAndLoginTransformer3.LIZIZ;
                String str6 = c794850Uzw2.LJ;
                String str7 = c794850Uzw2.LJFF;
                ThirdPartyAuthInfo thirdPartyAuthInfo = c794850Uzw2.LJI;
                final MaybeEmitter<C810080VjP> maybeEmitter2 = emitter;
                AbsApiCall<C795340V1t> absApiCall = new AbsApiCall<C795340V1t>() { // from class: X.0Uyz
                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                    public final void onResponse(BaseApiResponse baseApiResponse2) {
                        C795340V1t c795340V1t = (C795340V1t) baseApiResponse2;
                        if (c795340V1t == null) {
                            maybeEmitter2.onError(new Exception("response failed"));
                            maybeEmitter2.onComplete();
                            return;
                        }
                        C810030VjK c810030VjK = c795340V1t.LIZ;
                        if (c810030VjK == null) {
                            MaybeEmitter<C810080VjP> maybeEmitter3 = maybeEmitter2;
                            int i = c795340V1t.error;
                            String str8 = c795340V1t.errorMsg;
                            if (str8 == null) {
                                str8 = "";
                            }
                            maybeEmitter3.onError(new NetworkException(i, str8, Scene.LOGIN, thirdLoginForceBindAndLoginTransformer3.LIZ.EV(), null, c795340V1t));
                            maybeEmitter2.onComplete();
                            return;
                        }
                        maybeEmitter2.onSuccess(c810030VjK);
                    }
                };
                if (thirdLoginForceBindAndLoginTransformer3.LIZ.getContext() == null) {
                    return;
                }
                String str8 = thirdPartyAuthInfo.a;
                Intrinsics.checkNotNullExpressionValue(str8, "getToken(...)");
                if (str8.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    C0VF9.LJII().LIZJ(thirdPartyAuthInfo.k, str6, thirdPartyAuthInfo.a, thirdPartyAuthInfo.c, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("profile_key", str7)), absApiCall);
                    return;
                }
                String str9 = thirdPartyAuthInfo.e;
                Intrinsics.checkNotNullExpressionValue(str9, "getCode(...)");
                if (str9.length() > 0) {
                    C0VF9.LJII().LJI(thirdPartyAuthInfo.k, str6, thirdPartyAuthInfo.e, thirdPartyAuthInfo.c, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("profile_key", str7)), absApiCall);
                } else {
                    maybeEmitter2.onError(new Exception("access token and auth code are both empty"));
                    maybeEmitter2.onComplete();
                }
            }
        };
        String str5 = AccountApiInModule.LIZ;
        if (PassportErrorInterceptRefactorExp.LIZ()) {
            HashMap map = new HashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(8);
            map.put("type", StringBuilderCache.release(sb));
            map.put("mobile", str);
            map.put("code", str2);
            map.put("not_login_ticket", str3);
            map.put("verify_ticket", str4);
            BDAccountDelegate.getCommonRequestProxy().LJI("/passport/mobile/bind/v1/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V0R
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    try {
                        C0V17 c0v17 = (C0V17) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(baseApiResponse.result), new TypeToken<C0V17<C0V0Q>>() { // from class: X.0V0S
                        }.getType());
                        if (c0v17 != null && c0v17.LIZ() != null) {
                            c0v17.LIZ().LIZJ = baseApiResponse;
                        }
                        r3.onSuccess(c0v17);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.n.AccountApiInModule$5", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                        AccountLog.LIZLLL("AccountApiInModule", th);
                        r3.onFailure(th);
                    }
                }
            });
            return;
        }
        Futures.addCallback(AccountApiInModule.LIZIZ.thirdLoginForceBind(8, str, str2, str3, str4), r3, ExecutorC2017607oZ.b);
    }

    public ThirdLoginForceBindAndLoginTransformer(PhoneSmsThirdLoginForceBindFragment fragment, C794850Uzw params, HashMap map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = fragment;
        this.LIZIZ = params;
        this.LIZJ = map;
    }
}
