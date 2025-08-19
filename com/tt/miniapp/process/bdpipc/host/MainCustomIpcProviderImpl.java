package com.tt.miniapp.process.bdpipc.host;

import X.C482830Ipq;
import X.C483390Iqk;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.platform.IPreloadGameService;
import com.bytedance.bdp.app.miniapp.pkg.preload.MiniAppPreloadManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.interaction.game.BdpBaseGameService;
import com.bytedance.bdp.cpapi.impl.handler.innerability.PreloadGameEnvAB;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneAuthTokenCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneCallback;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.process.GetUserInfoHandlerFlavor;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import com.tt.miniapp.util.ActivityUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MainCustomIpcProviderImpl implements MainCustomIpcProvider {
    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public String getHostTopActivityName() {
        return ActivityUtil.getTopActivityName();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void closeAnchorBaseActivity() {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).closeAnchorBaseActivity();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void preloadGameEnv() {
        ((IPreloadGameService) BdpManager.getInst().getService(IPreloadGameService.class)).preloadGameEnv();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public List<String> getExposeVidList() {
        return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getExposeVids();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public String getLoginCookie() {
        return ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getLoginCookie();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public String getNetCommonParams() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).getNetCommonParams();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public List<String> getPermissionDialogABTestMPID() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).getPermissionDialogABTestMPID();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public Boolean isOnWhiteList() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).isOnWhiteList();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void updateRecentlyUsedRecord(String str) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).updateRecentlyUsedRecord(str);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void uploadAlog(String str) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).uploadAlog(str);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public String getDomainCookie(String str) {
        return ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getDomainCookie(str);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public Bundle getUserInfo(String str) {
        return GetUserInfoHandlerFlavor.getUserInfo(((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(str));
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void handleMiniAppToFavoriteMiniAppList(String str, int i) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).handleMiniAppToFavoriteMiniAppList(str, i);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void logMisc(String str, String str2) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).logMisc(str, str2);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void onMiniAppLifeCycleChange(String str, String str2) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).onMiniAppLifeCycleChange(str, str2);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void updateDomainCookie(String str, List<String> list) {
        ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).updateDomainCookie(str, list);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void getLocalPhoneNumber(String str, final IpcBaseCallback<String> ipcBaseCallback) {
        ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getMaskedPhone(str, new BdpGetMaskedPhoneCallback() { // from class: com.tt.miniapp.process.bdpipc.host.MainCustomIpcProviderImpl.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneCallback
            public void onFail(String str2) throws JSONException {
                BdpLogger.e("MainCustomIpcProviderImpl", str2);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", -1);
                    jSONObject.put("phoneMask", "");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.MainCustomIpcProviderImpl$1", "ofa", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("MainCustomIpcProviderImpl", e);
                }
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneCallback
            public void onSuccess(String str2) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", 0);
                    jSONObject.put("phoneMask", str2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.MainCustomIpcProviderImpl$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("MainCustomIpcProviderImpl", e);
                }
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        });
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void getLocalPhoneNumberToken(String str, final IpcBaseCallback<String> ipcBaseCallback) {
        ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getMaskedPhoneAuthToken(str, new BdpGetMaskedPhoneAuthTokenCallback() { // from class: com.tt.miniapp.process.bdpipc.host.MainCustomIpcProviderImpl.2
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneAuthTokenCallback
            public void onFail(String str2) throws JSONException {
                BdpLogger.e("MainCustomIpcProviderImpl", str2);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", -1);
                    jSONObject.put("from", "");
                    jSONObject.put("verifyToken", "");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.MainCustomIpcProviderImpl$2", "ofa", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("MainCustomIpcProviderImpl", e);
                }
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpGetMaskedPhoneAuthTokenCallback
            public void onSuccess(String str2, String str3) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", 0);
                    jSONObject.put("from", str3);
                    jSONObject.put("verifyToken", str2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.MainCustomIpcProviderImpl$2", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("MainCustomIpcProviderImpl", e);
                }
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        });
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void handleAppContextDestroy(String appId, String str) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpLogger.i("MiniAppStatusListenerManager", "destroyAppStatusListener", appId);
        C482830Ipq.LIZ.remove(appId);
        C483390Iqk.LIZ.remove(appId);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void preloadMiniApp(String str, IpcBaseCallback<Bundle> ipcBaseCallback) {
        String message;
        boolean z;
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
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
                CatcherTrace.reportThrowable(e, "c.tt.m.pro3.bdp7.hos.mai12", "premiapp", "java/lang/Exception", ProfileManager.VERSION);
                z = true;
                BdpLogger.e("MainCustomIpcProviderImpl", e);
                message = e.getMessage();
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.pro3.bdp7.hos.mai12", "premiapp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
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
                    if (jSONObject2.has("preloadMode")) {
                        iOptInt3 = jSONObject2.optInt("preloadMode", 1);
                    } else {
                        iOptInt3 = 1;
                    }
                    if (((BdpBaseGameService) BdpManager.getInst().getService(BdpBaseGameService.class)).getGameTechType(SchemaChecker.getTechTypeFromAppId(strOptString), strOptString) == 7) {
                        iOptInt = 7;
                    }
                    if (iOptInt3 != 3) {
                        SchemaInfo.Builder builder = new SchemaInfo.Builder();
                        builder.appId(strOptString);
                        builder.customField("tech_type", String.valueOf(iOptInt));
                        BdpAppPreloadEntity bdpAppPreloadEntity = new BdpAppPreloadEntity(builder.build().toSchema(), iOptInt2);
                        Lazy lazy = PreloadGameEnvAB.LIZ;
                        if (((Boolean) PreloadGameEnvAB.LIZ.getValue()).booleanValue()) {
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
                    ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).preload(arrayList2, ExtraParams.create(map), null);
                }
                MiniAppPreloadManager.startPreloadMiniApp(arrayList, ExtraParams.create(map), null);
                message = "";
            }
        } else {
            message = "Empty app list";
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

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void handleUserRelation(String str, String str2, IpcBaseCallback<String> ipcBaseCallback) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).handleUserRelation(str, str2, ipcBaseCallback);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void uploadFeedback(String str, String str2, IpcBaseCallback<String> ipcBaseCallback) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).uploadFeedback(str, str2, ipcBaseCallback);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void anchorRequire(String str, String str2, String str3, IpcBaseCallback<Bundle> ipcBaseCallback) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).anchorRequire(str, str2, str3, ipcBaseCallback);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void callHostLifecycleAction(String str, String str2, String str3, int i) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).callHostLifecycleAction(str, str2, str3, i);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.MainCustomIpcProvider
    public void notifyLifecycle(String str, String str2, String str3, int i, Bundle bundle) {
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).notifyLifecycle(str, str2, str3, i, bundle);
    }
}
