package com.ss.android.ugc.aweme.services;

import X.AbstractC468230IHq;
import X.C0VQV;
import X.C0VQW;
import X.InterfaceC1544830qC6;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.LegacyCommercializeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class MainServiceForJsb implements InterfaceC1544830qC6 {
    public static final String JS_SDK_CONFIG_URL = CommonConstants.LIZ("/client_auth/js_sdk/config/v1/");

    @Override // X.InterfaceC1544830qC6
    public String getPlayNameMobile() {
        return "mobile";
    }

    @Override // X.InterfaceC1544830qC6
    public String getSSLocalScheme() {
        return "sslocal";
    }

    public boolean isBrowserActivity(Context context) {
        return false;
    }

    @Override // X.InterfaceC1544830qC6
    public String getJSSDKConfigUrl() {
        return JS_SDK_CONFIG_URL;
    }

    public long getUserId() {
        return Long.parseLong(AccountProxyService.userService().getCurUserId());
    }

    public boolean isLogin() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // X.InterfaceC1544830qC6
    public boolean hasPlatformBinded() {
        AccountProxyService.bindService().getClass();
        C0VQV c0vqv = C0VQV.LIZLLL;
        c0vqv.getClass();
        c0vqv.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        C0VQW[] c0vqwArr = c0vqv.LIZIZ;
        for (C0VQW c0vqw : c0vqwArr) {
            if (c0vqw.LIZIZ) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1544830qC6
    public boolean isPlatformBinded(String str) {
        AccountProxyService.bindService().getClass();
        return C0VQV.LIZLLL.LIZ(str);
    }

    @Override // X.InterfaceC1544830qC6
    public boolean isApiSuccess(JSONObject jSONObject) {
        int i = AbstractC468230IHq.a;
        if (jSONObject != null && "success".equals(jSONObject.optString("message"))) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1544830qC6
    public boolean startAdsAppActivity(Activity activity, String str) {
        return LegacyCommercializeServiceImpl.LIZ().LJIIIZ().startAdsAppActivity(activity, str, "");
    }

    @Override // X.InterfaceC1544830qC6
    public void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        if (FeedRawAdLogServiceImpl.LJLLI() != null) {
            FeedRawAdLogServiceImpl.LJLLI().onV1AdEvent(context, str2, str3, jSONObject, String.valueOf(j), Long.valueOf(j2), str);
        } else {
            MobClickHelper.onEvent(str, str2, str3, String.valueOf(j), j2, jSONObject);
        }
    }
}
