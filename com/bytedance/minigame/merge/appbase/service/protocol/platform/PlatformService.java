package com.bytedance.minigame.merge.appbase.service.protocol.platform;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.constants.SpConstants;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.entity.CheckSessionError;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.entity.LoginPlatformResult;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class PlatformService extends ContextService<BdpAppContext> {
    public void loginPlatform(String str, long j, SimpleDataFetchListener<LoginPlatformResult> simpleDataFetchListener) {
    }

    public abstract void loginPlatform(String str, long j, PlatformLoginListener platformLoginListener);

    public abstract void loginPlatform(String str, Boolean bool, long j, PlatformLoginListener platformLoginListener);

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public abstract void requestGetBindPhoneNumber(boolean z, boolean z2, GetBindPhoneListener getBindPhoneListener);

    public abstract void requestLoginPlatform(boolean z, long j, PlatformLoginListener platformLoginListener, HostClientLoginListener hostClientLoginListener);

    public static SharedPreferences getExpanseSessionSp() {
        return BdpAppKVUtil.getInstance().getSharedPreferences(HostAppInfoUtil.getHostApplication(), "mgl_expansion_session");
    }

    public static SharedPreferences getLocalTmpSP() {
        return BdpAppKVUtil.getInstance().getSharedPreferences(HostAppInfoUtil.getHostApplication(), "mgl_user");
    }

    public static SharedPreferences getSessionSp() {
        return BdpAppKVUtil.getInstance().getSharedPreferences(HostAppInfoUtil.getHostApplication(), "mgl_session");
    }

    public String getLocalTmpId() {
        return getLocalTmpSP().getString("anonymousId", "");
    }

    public PlatformService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public void setLocalTmpId(String str) {
        getLocalTmpSP().edit().putString("anonymousId", str).commit();
    }

    public Long getPlatformSessionExpiredTime(String str) {
        long jOptLong;
        AppBrandLogger.i("PlatformService", "getPlatformSessionExpiredTime appId:", str);
        String string = getExpanseSessionSp().getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            AppBrandLogger.i("PlatformService", "getPlatformSessionExpiredTime finish session");
            try {
                jOptLong = new JSONObject(string).optLong("expiredTime");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.pro12.pla.PlatformService", "gpla1sesexp1ti", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e("PlatformService", e);
            }
        } else {
            jOptLong = -1;
        }
        AppBrandLogger.i("PlatformService", "getSessionExpiredTime expiredTime:", Long.valueOf(jOptLong));
        return Long.valueOf(jOptLong);
    }

    public String getPlatformSession(String str) throws JSONException {
        AppBrandLogger.i("PlatformService", "getPlatformSession appId:", str);
        String string = getExpanseSessionSp().getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            AppBrandLogger.i("PlatformService", "getSessionByAppid finish Session");
            try {
                return new JSONObject(string).optString("session");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.pro12.pla.PlatformService", "gpla1ses", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e("PlatformService", e);
            }
        }
        AppBrandLogger.i("PlatformService", "getSessionByAppid getDataFrom SessionSp");
        String string2 = getSessionSp().getString(str, "");
        if (!TextUtils.isEmpty(string2)) {
            AppBrandLogger.i("PlatformService", "getPlatformSession saveSession begin", string2);
            savePlatformSession(str, string2);
            AppBrandLogger.i("PlatformService", "getPlatformSession saveSession end");
            return string2;
        }
        AppBrandLogger.i("PlatformService", "getPlatformSession getDataFrom CookieSp");
        String string3 = BdpAppKVUtil.getInstance().getSharedPreferences(HostAppInfoUtil.getHostApplication(), SpConstants.getCookieSp()).getString(str, "");
        if (!TextUtils.isEmpty(string3)) {
            AppBrandLogger.i("PlatformService", "getPlatformSession saveSession begin");
            savePlatformSession(str, string3);
            AppBrandLogger.i("PlatformService", "getPlatformSession saveSession end");
        }
        AppBrandLogger.i("PlatformService", "getPlatformSession finish session:", string3);
        return string3;
    }

    public void savePlatformSession(String str, String str2) throws JSONException {
        savePlatformSession(str, str2, -1L);
    }

    public void savePlatformSession(String str, String str2, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("session", str2);
            jSONObject.put("expitedTime", j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.pro12.pla.PlatformService", "sapla1ses", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("PlatformService", e);
        }
        getExpanseSessionSp().edit().putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).commit();
    }

    public boolean checkSession(BdpAppContext bdpAppContext, String str, ExtendOperateListener<CheckSessionError> extendOperateListener) throws JSONException {
        boolean z;
        String platformSession = ((PlatformService) bdpAppContext.getService(PlatformService.class)).getPlatformSession(str);
        Long platformSessionExpiredTime = ((PlatformService) bdpAppContext.getService(PlatformService.class)).getPlatformSessionExpiredTime(str);
        if (platformSessionExpiredTime == null) {
            extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createInternalError("get platformSessionExpiredTime fail"));
            return false;
        }
        if (platformSessionExpiredTime.longValue() - (System.currentTimeMillis() / 1000) < 0) {
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(platformSession)) {
            if (z) {
                AppBrandLogger.i("PlatformService", "session is expired");
                extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(CheckSessionError.SESSION_IS_EXPIRED));
                return false;
            }
            extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createOK());
            return true;
        }
        extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(CheckSessionError.SESSION_IS_EMPTY));
        AppBrandLogger.i("PlatformService", "session is empty");
        return false;
    }
}
