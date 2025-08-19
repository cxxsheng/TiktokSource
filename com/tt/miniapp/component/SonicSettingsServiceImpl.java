package com.tt.miniapp.component;

import android.app.Application;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.settings.SonicSettingsService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SonicSettingsServiceImpl implements SonicSettingsService {
    public final BdpAppContext appContext;

    @Override // com.bytedance.sonic.base.service.settings.SonicSettingsService
    public JSONArray arrayValueForKey(String key, JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.bytedance.sonic.base.service.settings.SonicSettingsService
    public double doubleValueForKey(String key, double d) {
        Intrinsics.checkNotNullParameter(key, "key");
        return 0.0d;
    }

    @Override // com.bytedance.sonic.base.service.settings.SonicSettingsService
    public int integerValueForKey(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        return 0;
    }

    @Override // com.bytedance.sonic.base.service.settings.SonicSettingsService
    public String stringValueForKey(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onDestroy() {
        SonicSettingsService.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onPause() {
        SonicSettingsService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onResume() {
        SonicSettingsService.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onInit(SonicApp sonicApp) {
        SonicSettingsService.DefaultImpls.onInit(this, sonicApp);
    }

    public SonicSettingsServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.bytedance.sonic.base.service.settings.SonicSettingsService
    public JSONObject dictionaryValueForKey(String key, JSONObject jSONObject) {
        JSONObject settingJson;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("sonic_host_config");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.com3.SonicSettingsServiceImpl", "dictionaryValueForKey", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("SonicSettingsServiceImpl", "dictionaryValueForKey error:", th);
            settingJson = null;
        }
        BdpLogger.i("SonicSettingsServiceImpl", "dictionaryValueForKey key:" + key + " result: " + settingJson);
        if (settingJson == null) {
            if (jSONObject == null) {
                return new JSONObject();
            }
            return jSONObject;
        }
        return settingJson;
    }

    @Override // com.bytedance.sonic.base.service.settings.SonicSettingsService
    public boolean boolValueForKey(String key, boolean z) {
        Application hostApplication;
        JSONObject jSONObject;
        String appId;
        boolean z2;
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("boolValueForKey key:");
        sb.append(key);
        BdpLogger.i("SonicSettingsServiceImpl", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(key, "bdp_sonic_config.enable_new_render") || (hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()) == null || (jSONObject = SettingsDAO.getJSONObject(hostApplication, Settings.BDP_SONIC_CONFIG, Settings.BdpSonicConfig.ENABLE_NEW_RENDER)) == null || (appId = this.appContext.getAppInfo().getAppId()) == null) {
            return false;
        }
        if (jSONObject.optInt(appId, 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enable_new_render appId:");
        sb2.append(appId);
        sb2.append(" result:");
        sb2.append(z2);
        BdpLogger.i("SonicSettingsServiceImpl", StringBuilderCache.release(sb2));
        return z2;
    }
}
