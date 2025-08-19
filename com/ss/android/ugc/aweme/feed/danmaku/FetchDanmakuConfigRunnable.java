package com.ss.android.ugc.aweme.feed.danmaku;

import X.C398430Fd0;
import Y.AConsumerS107S0100000_20;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.danmaku.DanGlobalInit;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuConfigResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigSaveUtil;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class FetchDanmakuConfigRunnable implements Runnable {
    public static final /* synthetic */ int b = 0;
    public CallbackRunnable _d_p;
    public boolean a;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            LIZIZ();
        }
    }

    public FetchDanmakuConfigRunnable() {
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0X9A
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "FetchDanmakuConfigRunnable";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                this.a.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                this.a.LIZIZ();
            }
        });
        if (AccountProxyService.userService().isLogin()) {
            LIZIZ();
        } else if (!DanmakuConfigSaveUtil.LIZJ().getBoolean("config_init", false)) {
            LIZIZ();
        } else {
            Observable.fromCallable(new Callable() { // from class: X.0X8l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    DanGlobalInit.LIZ.LIZ();
                    return Unit.INSTANCE;
                }
            }).subscribeOn(Schedulers.io()).subscribe();
        }
    }

    public final void LIZIZ() {
        String strTryGetDeviceId;
        if (!ComplianceServiceProvider.businessService().isGuestMode() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && (strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId()) != null && strTryGetDeviceId.length() != 0) {
            this.a = false;
            String str = (String) IPadCommonServiceDelegate.INSTANCE.LJJIFFI(AFLambdaS318S0000000_20.get$arr$(251), AFLambdaS318S0000000_20.get$arr$(252));
            String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.danmaku.FetchDanmakuConfigRunnable$fetchDanmakuConfig$requestTag$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second;
            DanmakuApi.LIZ.getClass();
            DanmakuApi danmakuApiLIZ = C398430Fd0.LIZ();
            Intrinsics.checkNotNull(str2);
            danmakuApiLIZ.getDanmakuConfig(str2, str).doOnSubscribe(new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(94), 20)).doAfterSuccess(new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(95), 20)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 131), 20), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 132), 20));
            return;
        }
        this.a = true;
    }

    public static JSONObject LIZ(DanmakuConfigResp danmakuConfigResp, Throwable th) throws JSONException {
        int i;
        String message;
        String imprId;
        List<ConfigContentBean> danmakuConfigList;
        LogPbBean logPb;
        JSONObject jSONObject = new JSONObject();
        if (danmakuConfigResp != null) {
            i = danmakuConfigResp.status_code;
        } else {
            i = 600100;
        }
        jSONObject.put("error_code", i);
        String jSONString = null;
        if ((danmakuConfigResp == null || (message = danmakuConfigResp.status_msg) == null) && (th == null || (message = th.getMessage()) == null)) {
            message = "";
        }
        jSONObject.put("status_msg", message);
        if (danmakuConfigResp != null && (logPb = danmakuConfigResp.getLogPb()) != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        jSONObject.put("log_id", imprId);
        if (danmakuConfigResp != null && (danmakuConfigList = danmakuConfigResp.getDanmakuConfigList()) != null) {
            jSONString = FormatExtensionKtKt.toJSONString(danmakuConfigList);
        }
        jSONObject.put("conf_list", jSONString);
        return jSONObject;
    }
}
