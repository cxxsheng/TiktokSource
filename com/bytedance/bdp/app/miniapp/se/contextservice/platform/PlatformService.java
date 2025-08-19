package com.bytedance.bdp.app.miniapp.se.contextservice.platform;

import X.InterfaceC478500Iir;
import X.InterfaceC486940IwT;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity.CheckSessionError;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity.LoginError;
import com.bytedance.bdp.app.miniapp.se.contextservice.platform.entity.LoginPlatformResult;
import com.bytedance.bdp.appbase.base.constants.SpConstants;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class PlatformService extends ContextService<BdpAppContext> {
    public abstract void loginPlatform(String str, long j, InterfaceC478500Iir interfaceC478500Iir);

    public void loginPlatform(boolean z, String str, long j, ExtendDataFetchListener<LoginPlatformResult, LoginError> extendDataFetchListener) {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public abstract void requestLoginPlatform(boolean z, long j, InterfaceC478500Iir interfaceC478500Iir, InterfaceC486940IwT interfaceC486940IwT);

    public static SharedPreferences getExpanseSessionSp() {
        return BdpAppKVUtil.getInstance().getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "TmaExpansionSession");
    }

    public static String getLocalTmpId() {
        return BdpAppKVUtil.getInstance().getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "tmaUser").getString("anonymousId", "");
    }

    public PlatformService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public static void setLocalTmpId(String str) {
        BdpAppKVUtil.getInstance().getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "tmaUser").edit().putString("anonymousId", str).commit();
    }

    public Long getPlatformSessionExpiredTime(String str) {
        long jOptLong;
        BdpLogger.i("PlatformService", "getPlatformSessionExpiredTime appId:", str);
        String string = getExpanseSessionSp().getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            BdpLogger.i("PlatformService", "getPlatformSessionExpiredTime finish session");
            try {
                jOptLong = new JSONObject(string).optLong("expiredTime");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.con8.pla.PlatformService", "gpla1sesexp1ti", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("PlatformService", e);
            }
        } else {
            jOptLong = -1;
        }
        BdpLogger.i("PlatformService", "getSessionExpiredTime expiredTime:", Long.valueOf(jOptLong));
        return Long.valueOf(jOptLong);
    }

    public String getPlatformSession(String str) throws JSONException {
        BdpLogger.i("PlatformService", "getPlatformSession appId:", str);
        String string = getExpanseSessionSp().getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            BdpLogger.i("PlatformService", "getSessionByAppid finish Session");
            try {
                return new JSONObject(string).optString("session");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.con8.pla.PlatformService", "gpla1ses", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("PlatformService", e);
            }
        }
        BdpLogger.i("PlatformService", "getSessionByAppid getDataFrom SessionSp");
        String string2 = BdpAppKVUtil.getInstance().getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "TmaSession").getString(str, "");
        if (!TextUtils.isEmpty(string2)) {
            BdpLogger.i("PlatformService", "getPlatformSession saveSession begin", string2);
            savePlatformSession(str, string2);
            BdpLogger.i("PlatformService", "getPlatformSession saveSession end");
            return string2;
        }
        BdpLogger.i("PlatformService", "getPlatformSession getDataFrom CookieSp");
        String string3 = BdpAppKVUtil.getInstance().getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), SpConstants.getCookieSp()).getString(str, "");
        if (!TextUtils.isEmpty(string3)) {
            BdpLogger.i("PlatformService", "getPlatformSession saveSession begin");
            savePlatformSession(str, string3);
            BdpLogger.i("PlatformService", "getPlatformSession saveSession end");
        }
        BdpLogger.i("PlatformService", "getPlatformSession finish session:", string3);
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.con8.pla.PlatformService", "sapla1ses", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("PlatformService", e);
        }
        getExpanseSessionSp().edit().putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).commit();
    }

    public boolean checkSession(BdpAppContext bdpAppContext, String str, ExtendOperateListener<CheckSessionError> extendOperateListener) {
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
                BdpLogger.i("PlatformService", "session is expired");
                extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(CheckSessionError.SESSION_IS_EXPIRED));
                return false;
            }
            extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createOK());
            return true;
        }
        extendOperateListener.onCompleted((ExtendOperateResult) ExtendOperateResult.Companion.createCustomizeFail(CheckSessionError.SESSION_IS_EMPTY));
        BdpLogger.i("PlatformService", "session is empty");
        return false;
    }
}
