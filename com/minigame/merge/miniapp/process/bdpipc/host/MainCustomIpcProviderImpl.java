package com.minigame.merge.miniapp.process.bdpipc.host;

import X.C482810Ipo;
import X.C487860Ixx;
import Y.AObjectS302S0100000_11;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.host.BdpGameAccountService;
import com.byted.mgl.merge.service.api.platform.IHostDowngradingOptService;
import com.byted.mgl.merge.service.api.platform.IOpenMainService;
import com.byted.mgl.merge.service.api.platform.IPreloadGameService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneAuthTokenCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneCallback;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.GamePkgPreloadHandler;
import com.minigame.merge.miniapp.business.permission.MultiplePermissionEntity;
import com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MainCustomIpcProviderImpl implements MainCustomIpcProvider {
    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void preloadGameEnv() {
        ((IPreloadGameService) BdpManager.getInst().getService(IPreloadGameService.class)).preloadGameEnv();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void tryOpenMainActivity() {
        ((IOpenMainService) BdpManager.getInst().getService(IOpenMainService.class)).tryOpenMainActivity();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public List<String> getExposeVidList() {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getExposeVids();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public String getLoginCookie() {
        return ((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).getLoginCookie();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public String getNetCommonParams() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).getNetCommonParams();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public List<String> getPermissionDialogABTestMPID() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).getPermissionDialogABTestMPID();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public MultiplePermissionEntity getPolyPermissionConfig() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).getPolyPermissionConfig();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public String getVideoPreEditSettings() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).getVideoPreEditSettings();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public String getXTTToken() {
        return ((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).getXTTToken();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public Boolean isOnWhiteList() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).isOnWhiteList();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public boolean isSideMenuInMainPageSync() {
        return ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).isSideMenuInMainPageSync();
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public boolean openScGameUseMerge() {
        IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        if (iBdpScGameService != null) {
            return iBdpScGameService.useScMerge();
        }
        return false;
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void reportColdBootManually(String str) {
        ((IOpenMainService) BdpManager.getInst().getService(IOpenMainService.class)).reportColdBootManually(str);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void updateRecentlyUsedRecord(String str) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).updateRecentlyUsedRecord(str);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void uploadAlog(String str) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).uploadAlog(str);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public String getDomainCookie(String str) {
        return ((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).getDomainCookie(str);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public Bundle getUserInfo(String str) {
        return C487860Ixx.LIZ(((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).getUserInfo(str));
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void notifyUnityGameAlreadyLoaded(String str) {
        IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        if (iBdpScGameService != null) {
            iBdpScGameService.notifyUnityGameAlreadyLoaded(str);
        }
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void registerGCCallback(IpcBaseCallback<Long> ipcBaseCallback) {
        ((IHostDowngradingOptService) BdpManager.getInst().getService(IHostDowngradingOptService.class)).watchGC(new AObjectS302S0100000_11(ipcBaseCallback, 11));
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void releaseHostVideo(IpcBaseCallback<Long> ipcBaseCallback) {
        ((IHostDowngradingOptService) BdpManager.getInst().getService(IHostDowngradingOptService.class)).releaseVideo(new AObjectS302S0100000_11(ipcBaseCallback, 10));
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void minigameStatusChange(Bundle bundle) throws JSONException {
        String string = bundle.getString("appid", "");
        int i = bundle.getInt("statusCode", 0);
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : bundle.keySet()) {
                if (!"appid".equals(str) && !"statusCode".equals(str)) {
                    jSONObject.put(str, bundle.getString(str));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.bdp7.hos.mai12", "min2stacha", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).minigameStatusChange(string, i, jSONObject);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void handleMiniAppToFavoriteMiniAppList(String str, int i) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).handleMiniAppToFavoriteMiniAppList(str, i);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void logMisc(String str, String str2) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).logMisc(str, str2);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void onMiniAppLifeCycleChange(String str, String str2) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).onMiniAppLifeCycleChange(str, str2);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void operateNovelFM(String str, IpcBaseCallback<String> ipcBaseCallback) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).operateNovelFM(str, ipcBaseCallback);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void updateDomainCookie(String str, List<String> list) {
        ((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).updateDomainCookie(str, list);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public Boolean anchorRequire(String str, String str2) {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).anchorRequire(str, str2);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void getLocalPhoneNumber(String str, final IpcBaseCallback<String> ipcBaseCallback) {
        ((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).getMaskedPhone(str, new BdpGetMaskedPhoneCallback() { // from class: X.0Ixz
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneCallback
            public final void onFail(String str2) {
                AppBrandLogger.e("MainCustomIpcProviderImpl", str2);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneCallback
            public final void onSuccess(String str2) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", 0);
                    jSONObject.put("phoneMask", str2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.bdp7.hos.MainCustomIpcProviderImpl$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    AppBrandLogger.e("MainCustomIpcProviderImpl", e);
                }
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        });
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void getLocalPhoneNumberToken(String str, final IpcBaseCallback<String> ipcBaseCallback) {
        ((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).getMaskedPhoneAuthToken(str, new BdpGetMaskedPhoneAuthTokenCallback() { // from class: X.0Ixy
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneAuthTokenCallback
            public final void onFail(String str2) {
                AppBrandLogger.e("MainCustomIpcProviderImpl", str2);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneAuthTokenCallback
            public final void onSuccess(String str2, String str3) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", 0);
                    jSONObject.put("from", str3);
                    jSONObject.put("verifyToken", str2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.bdp7.hos.MainCustomIpcProviderImpl$2", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    AppBrandLogger.e("MainCustomIpcProviderImpl", e);
                }
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        });
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void preloadMiniApp(String str, IpcBaseCallback<Bundle> ipcBaseCallback) {
        String message;
        boolean z;
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        BdpAppPreloadListener bdpAppPreloadListener;
        int iOptInt;
        int iOptInt2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadMiniApp: preloadMiniAppStr ");
        sb.append(str);
        BdpLogger.i("MainCustomIpcProviderImpl", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        try {
            jSONObject = new JSONObject(str);
            try {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("appList");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.bdp7.hos.mai12", "premiapp", "java/lang/Exception", ProfileManager.VERSION);
                z = true;
                AppBrandLogger.e("MainCustomIpcProviderImpl", e);
                message = e.getMessage();
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.pro3.bdp7.hos.mai12", "premiapp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            message = "Empty app list";
        } else {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                if (jSONObject2.has("appId")) {
                    String strOptString = jSONObject2.optString("appId");
                    if (jSONObject2.has("appType")) {
                        iOptInt = jSONObject2.optInt("appType");
                    } else {
                        iOptInt = 1;
                    }
                    if (jSONObject2.has("priority")) {
                        iOptInt2 = jSONObject2.optInt("priority");
                    } else {
                        iOptInt2 = 0;
                    }
                    if (((BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class)).getGameTechType(SchemaChecker.getTechTypeFromAppId(strOptString), strOptString) == 7) {
                        iOptInt = 7;
                    }
                    SchemaInfo.Builder builder = new SchemaInfo.Builder();
                    builder.appId(strOptString);
                    builder.customField("tech_type", String.valueOf(iOptInt));
                    BdpAppPreloadEntity bdpAppPreloadEntity = new BdpAppPreloadEntity(builder.build(), iOptInt2);
                    if (C482810Ipo.LJFF()) {
                        if (iOptInt == 7) {
                            arrayList2.add(bdpAppPreloadEntity);
                        } else {
                            arrayList.add(bdpAppPreloadEntity);
                        }
                    } else {
                        arrayList.add(bdpAppPreloadEntity);
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extraData");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObjectOptJSONObject.optString(next));
                }
            }
            if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                message = "No valid appid";
            } else {
                if (!arrayList2.isEmpty()) {
                    bdpAppPreloadListener = null;
                    GamePkgPreloadHandler.LIZ(arrayList2, ExtraParams.create(map), true, null);
                } else {
                    bdpAppPreloadListener = null;
                }
                GamePkgPreloadHandler.LIZ(arrayList, ExtraParams.create(map), false, bdpAppPreloadListener);
                message = "";
            }
        }
        z = true;
        if (TextUtils.isEmpty(message)) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("preload_app_result", z);
            if (ipcBaseCallback != null) {
                ipcBaseCallback.onResponse(100, null, bundle);
                return;
            }
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("preload_app_result", z);
        bundle2.putString("preload_app_failed_message", message);
        if (ipcBaseCallback == null) {
            return;
        }
        ipcBaseCallback.onResponse(100, null, bundle2);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void callHostLifecycleAction(String str, String str2, int i) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).callHostLifecycleAction(str, str2, i);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void handleUserRelation(String str, String str2, IpcBaseCallback<String> ipcBaseCallback) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).handleUserRelation(str, str2, ipcBaseCallback);
    }

    @Override // com.minigame.merge.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void uploadFeedback(String str, String str2, IpcBaseCallback<String> ipcBaseCallback) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).uploadFeedback(str, str2, ipcBaseCallback);
    }
}
