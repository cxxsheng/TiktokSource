package com.bytedance.ies.ugc.aweme.commercialize.splash.service;

import X.C017D;
import X.C1565150qis;
import X.C18TJ;
import X.C18VB;
import X.C18ZH;
import X.C2233308iG;
import X.C934440aJb;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdDowngradeController;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashAdInnerServiceImpl implements ISplashAdInnerService {
    public static volatile SplashAdInnerServiceImpl LIZ;

    public static SplashAdInnerServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (SplashAdInnerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SplashAdInnerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdInnerService
    public final void getPreloadManager() {
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdInnerService
    public final C18ZH LIZLLL() {
        return new C18ZH();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdInnerService
    public final C934440aJb getRouter() {
        return new C934440aJb();
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdInnerService
    public final void onAppEnterBackground() {
        C18TJ.LJ = false;
        C18VB c18vb = C18VB.a;
        if (SplashSDKManager.LIZLLL) {
            c18vb.run();
        } else {
            if (SplashAdDowngradeController.LIZJ == 0) {
                return;
            }
            ThreadPoolHelper.getIOExecutor().execute(c18vb);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdInnerService
    public final void LIZIZ(Map<String, Rect> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        C2233308iG.LIZ = map;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdInnerService
    public final void LIZ(final String str) {
        if (!TextUtils.isEmpty(str) && !C017D.LIZ()) {
            Runnable runnable = new Runnable() { // from class: X.18Vm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1279030jHO c1279030jHO = SplashSDKManager.LIZJ;
                    C777590UVm.LIZ.LIZ.LIZ(str);
                }
            };
            if (SplashSDKManager.LIZLLL) {
                runnable.run();
            } else {
                if (SplashAdDowngradeController.LIZJ == 0) {
                    return;
                }
                ThreadPoolHelper.getIOExecutor().execute(runnable);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdInnerService
    public final void LIZJ(Context context, Aweme aweme, JSONObject params) throws JSONException {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            String webUrl = awemeRawAdLIZIZ.getWebUrl();
            String openUrl = awemeRawAdLIZIZ.getOpenUrl();
            String microAppUrl = awemeRawAdLIZIZ.getMicroAppUrl();
            String webTitle = awemeRawAdLIZIZ.getWebTitle();
            WeChatMiniAppInfo weChatMiniAppInfo = awemeRawAdLIZIZ.getWeChatMiniAppInfo();
            String strOptString = params.optString("web_url");
            if (strOptString == null) {
                strOptString = webUrl;
            }
            awemeRawAdLIZIZ.setWebUrl(strOptString);
            String strOptString2 = params.optString("open_url");
            if (strOptString2 == null) {
                strOptString2 = openUrl;
            }
            awemeRawAdLIZIZ.setOpenUrl(strOptString2);
            String strOptString3 = params.optString("mp_url");
            if (strOptString3 == null) {
                strOptString3 = microAppUrl;
            }
            awemeRawAdLIZIZ.setMicroAppUrl(strOptString3);
            String strOptString4 = params.optString("web_title");
            if (strOptString4 == null) {
                strOptString4 = webTitle;
            }
            awemeRawAdLIZIZ.setWebTitle(strOptString4);
            try {
                objCreateFailure = (WeChatMiniAppInfo) GsonUtil.fromJson(JSONObjectProtectorUtils.getString(params, "wechat_mp_info"), WeChatMiniAppInfo.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.uti.awe135", "hspadlycl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            awemeRawAdLIZIZ.setWeChatMiniAppInfo((WeChatMiniAppInfo) objCreateFailure);
            String strOptString5 = params.optString("refer");
            int iOptInt = params.optInt("number");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("number", iOptInt);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C1565150qis.LIZIZ(context, aweme, strOptString5, linkedHashMap);
            awemeRawAdLIZIZ.setWebUrl(webUrl);
            awemeRawAdLIZIZ.setOpenUrl(openUrl);
            awemeRawAdLIZIZ.setMicroAppUrl(microAppUrl);
            awemeRawAdLIZIZ.setWebTitle(webTitle);
            awemeRawAdLIZIZ.setWeChatMiniAppInfo(weChatMiniAppInfo);
        }
    }
}
