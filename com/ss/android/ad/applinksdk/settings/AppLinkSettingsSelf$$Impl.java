package com.ss.android.ad.applinksdk.settings;

import X.C535701w8;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.news.common.settings.api.Storage;
import com.bytedance.news.common.settings.api.annotation.ITypeConverter;
import com.bytedance.news.common.settings.api.exposed.ExposedManager;
import com.bytedance.news.common.settings.internal.GlobalConfig;
import com.bytedance.news.common.settings.internal.InstanceCache;
import com.bytedance.news.common.settings.internal.InstanceCreator;
import com.bytedance.news.common.settings.internal.LocalCache;
import com.bytedance.news.common.settings.internal.MetaInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IEnsure;
import com.google.gson.Gson;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class AppLinkSettingsSelf$$Impl implements AppLinkSettingsSelf {
    public static final Gson GSON = new Gson();
    public static final int VERSION = 1836724554;
    public Storage mStorage;
    public final ConcurrentHashMap<String, Object> mStickySettings = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> mTransientSettings = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> mCachedSettings = new ConcurrentHashMap<>();
    public final InstanceCreator mInstanceCreator = new InstanceCreator() { // from class: X.154r
        @Override // com.bytedance.news.common.settings.internal.InstanceCreator
        public final <T> T create(Class<T> cls) {
            if (cls == C535701w8.class) {
                return (T) new ITypeConverter<JSONObject>() { // from class: X.01w8
                    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
                    public final String from(JSONObject jSONObject) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        JSONObject jSONObject2 = jSONObject;
                        if (jSONObject2 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) == null) {
                            return "";
                        }
                        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }

                    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
                    public final JSONObject to(String str) {
                        try {
                            if (str == null) {
                                str = "";
                            }
                            return new JSONObject(str);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.set1.AppLinkConverter", "t", "java/lang/Exception", ProfileManager.VERSION);
                            return new JSONObject();
                        }
                    }
                };
            }
            return null;
        }
    };
    public ExposedManager mExposedManager = ExposedManager.getInstance(GlobalConfig.getContext());
    public IEnsure iEnsure = (IEnsure) ServiceManager.getService(IEnsure.class);

    @Override // com.ss.android.ad.applinksdk.settings.AppLinkSettingsSelf
    public JSONObject getABSettings() {
        JSONObject jSONObject;
        if (this.mCachedSettings.containsKey("bda_applink_sdk_ab")) {
            return (JSONObject) this.mCachedSettings.get("bda_applink_sdk_ab");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("bda_applink_sdk_ab")) {
            String string = this.mStorage.getString("bda_applink_sdk_ab");
            InstanceCache.obtain(C535701w8.class, this.mInstanceCreator).getClass();
            try {
                if (string == null) {
                    string = "";
                }
                jSONObject = new JSONObject(string);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.set1.AppLinkConverter", "t", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return jSONObject;
        }
        this.mCachedSettings.put("bda_applink_sdk_ab", jSONObject);
        return jSONObject;
    }

    public AppLinkSettingsSelf$$Impl(Storage storage) {
        this.mStorage = storage;
    }

    @Override // com.bytedance.news.common.settings.api.annotation.ISettings
    public void updateSettings(SettingsData settingsData) {
        MetaInfo metaInfo = MetaInfo.getInstance(GlobalConfig.getContext());
        if (settingsData == null) {
            if (1836724554 != metaInfo.getSettingsVersion("app_link_settings_com.ss.android.ad.applinksdk.settings.AppLinkSettingsSelf")) {
                settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("bytedanceadsdk");
                try {
                    if (this.mExposedManager.isUseOneSpForAppSettings()) {
                        if (settingsData != null) {
                            metaInfo.setSettingsVersion("app_link_settings_com.ss.android.ad.applinksdk.settings.AppLinkSettingsSelf", VERSION);
                        } else {
                            return;
                        }
                    } else {
                        metaInfo.setSettingsVersion("app_link_settings_com.ss.android.ad.applinksdk.settings.AppLinkSettingsSelf", VERSION);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.set1.AppLinkSettingsSelf$$Impl", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
                    if (settingsData != null) {
                        metaInfo.setSettingsVersion("app_link_settings_com.ss.android.ad.applinksdk.settings.AppLinkSettingsSelf", VERSION);
                    }
                    IEnsure iEnsure = this.iEnsure;
                    if (iEnsure != null) {
                        iEnsure.ensureNotReachHere(th, "isUseOneSpForAppSettings error");
                    }
                }
            } else if (metaInfo.needUpdate("app_link_settings_com.ss.android.ad.applinksdk.settings.AppLinkSettingsSelf", "bytedanceadsdk")) {
                settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("bytedanceadsdk");
            } else {
                try {
                    if (this.mExposedManager.isUseOneSpForAppSettings() && !metaInfo.isOneSpMigrateDone("app_link_settings_com.ss.android.ad.applinksdk.settings.AppLinkSettingsSelf")) {
                        settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("bytedanceadsdk");
                        metaInfo.setOneSpMigrateDone("app_link_settings_com.ss.android.ad.applinksdk.settings.AppLinkSettingsSelf");
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.ad.app65.set1.AppLinkSettingsSelf$$Impl", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
                    IEnsure iEnsure2 = this.iEnsure;
                    if (iEnsure2 != null) {
                        iEnsure2.ensureNotReachHere(th2, "isUseOneSpForAppSettings error");
                    }
                }
            }
            if (settingsData == null) {
                return;
            }
        }
        if (this.mStorage != null) {
            JSONObject appSettings = settingsData.getAppSettings();
            if (appSettings != null && appSettings.has("bda_applink_sdk_ab")) {
                this.mStorage.putString("bda_applink_sdk_ab", appSettings.optString("bda_applink_sdk_ab"));
                this.mCachedSettings.remove("bda_applink_sdk_ab");
            }
            this.mStorage.apply();
            metaInfo.setStorageKeyUpdateToken("app_link_settings_com.ss.android.ad.applinksdk.settings.AppLinkSettingsSelf", settingsData.getToken());
        }
    }
}
