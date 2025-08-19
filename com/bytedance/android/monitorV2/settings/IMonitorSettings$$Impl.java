package com.bytedance.android.monitorV2.settings;

import X.C155R;
import X.C1GYI;
import X.C1GYU;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.news.common.settings.api.Storage;
import com.bytedance.news.common.settings.api.exposed.ExposedManager;
import com.bytedance.news.common.settings.internal.GlobalConfig;
import com.bytedance.news.common.settings.internal.IEnsureWrapper;
import com.bytedance.news.common.settings.internal.InstanceCreator;
import com.bytedance.news.common.settings.internal.LocalCache;
import com.bytedance.news.common.settings.internal.MetaInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IEnsure;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class IMonitorSettings$$Impl implements IMonitorSettings {
    public static final Gson GSON = new Gson();
    public static final int VERSION = 1649816078;
    public Storage mStorage;
    public final ConcurrentHashMap<String, Object> mStickySettings = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> mTransientSettings = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> mCachedSettings = new ConcurrentHashMap<>();
    public final InstanceCreator mInstanceCreator = new InstanceCreator() { // from class: X.154s
        @Override // com.bytedance.news.common.settings.internal.InstanceCreator
        public final <T> T create(Class<T> cls) {
            return null;
        }
    };
    public ExposedManager mExposedManager = ExposedManager.getInstance(GlobalConfig.getContext());
    public IEnsure iEnsure = IEnsureWrapper.getInstance();

    @Override // com.bytedance.android.monitorV2.settings.IMonitorSettings
    public C1GYU getLynxBlankConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("lynx_blank_config") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = lynx_blank_config time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("lynx_blank_config")) {
            return (C1GYU) this.mCachedSettings.get("lynx_blank_config");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("lynx_blank_config")) {
            try {
                C1GYU c1gyu = (C1GYU) GSON.fromJson(this.mStorage.getString("lynx_blank_config"), new TypeToken<C1GYU>() { // from class: X.154v
                }.getType());
                if (c1gyu == null) {
                    return c1gyu;
                }
                this.mCachedSettings.put("lynx_blank_config", c1gyu);
                return c1gyu;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon1.set1.imo", "glybla1con", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.monitorV2.settings.IMonitorSettings
    public C155R getMonitorConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("monitor_config") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = monitor_config time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("monitor_config")) {
            return (C155R) this.mCachedSettings.get("monitor_config");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("monitor_config")) {
            try {
                C155R c155r = (C155R) GSON.fromJson(this.mStorage.getString("monitor_config"), new TypeToken<C155R>() { // from class: X.154u
                }.getType());
                if (c155r == null) {
                    return c155r;
                }
                this.mCachedSettings.put("monitor_config", c155r);
                return c155r;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon1.set1.imo", "gmocon", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.monitorV2.settings.IMonitorSettings
    public C1GYI getWebBlankConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("web_blank_config") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = web_blank_config time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("web_blank_config")) {
            return (C1GYI) this.mCachedSettings.get("web_blank_config");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("web_blank_config")) {
            try {
                C1GYI c1gyi = (C1GYI) GSON.fromJson(this.mStorage.getString("web_blank_config"), new TypeToken<C1GYI>() { // from class: X.154t
                }.getType());
                if (c1gyi == null) {
                    return c1gyi;
                }
                this.mCachedSettings.put("web_blank_config", c1gyi);
                return c1gyi;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon1.set1.imo", "gwebla1con", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public IMonitorSettings$$Impl(Storage storage) {
        this.mStorage = storage;
    }

    @Override // com.bytedance.news.common.settings.api.annotation.ISettings
    public void updateSettings(SettingsData settingsData) {
        MetaInfo metaInfo = MetaInfo.getInstance(GlobalConfig.getContext());
        if (settingsData == null) {
            if (1649816078 != metaInfo.getSettingsVersion("hybrid_monitor_com.bytedance.android.monitorV2.settings.IMonitorSettings")) {
                settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("hybrid_monitor");
                try {
                    if (ExposedManager.isUseOneSpForAppSettingsStatic()) {
                        if (settingsData != null) {
                            metaInfo.setSettingsVersion("hybrid_monitor_com.bytedance.android.monitorV2.settings.IMonitorSettings", VERSION);
                        } else {
                            return;
                        }
                    } else {
                        metaInfo.setSettingsVersion("hybrid_monitor_com.bytedance.android.monitorV2.settings.IMonitorSettings", VERSION);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon1.set1.imo", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
                    if (settingsData != null) {
                        metaInfo.setSettingsVersion("hybrid_monitor_com.bytedance.android.monitorV2.settings.IMonitorSettings", VERSION);
                    }
                    IEnsure iEnsure = this.iEnsure;
                    if (iEnsure != null) {
                        iEnsure.ensureNotReachHere(th, "isUseOneSpForAppSettingsStatic error");
                    }
                }
            } else if (metaInfo.needUpdate("hybrid_monitor_com.bytedance.android.monitorV2.settings.IMonitorSettings", "hybrid_monitor")) {
                settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("hybrid_monitor");
            } else {
                try {
                    if (ExposedManager.isUseOneSpForAppSettingsStatic() && !metaInfo.isOneSpMigrateDone("hybrid_monitor_com.bytedance.android.monitorV2.settings.IMonitorSettings")) {
                        settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("hybrid_monitor");
                        metaInfo.setOneSpMigrateDone("hybrid_monitor_com.bytedance.android.monitorV2.settings.IMonitorSettings");
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.mon1.set1.imo", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
                    IEnsure iEnsure2 = this.iEnsure;
                    if (iEnsure2 != null) {
                        iEnsure2.ensureNotReachHere(th2, "isUseOneSpForAppSettingsStatic error");
                    }
                }
            }
            if (settingsData == null) {
                return;
            }
        }
        if (this.mStorage != null) {
            JSONObject appSettings = settingsData.getAppSettings();
            if (appSettings != null) {
                if (appSettings.has("web_blank_config")) {
                    this.mStorage.putString("web_blank_config", appSettings.optString("web_blank_config"));
                    this.mCachedSettings.remove("web_blank_config");
                }
                if (appSettings.has("monitor_config")) {
                    this.mStorage.putString("monitor_config", appSettings.optString("monitor_config"));
                    this.mCachedSettings.remove("monitor_config");
                }
                if (appSettings.has("lynx_blank_config")) {
                    this.mStorage.putString("lynx_blank_config", appSettings.optString("lynx_blank_config"));
                    this.mCachedSettings.remove("lynx_blank_config");
                }
            }
            this.mStorage.apply();
            metaInfo.setStorageKeyUpdateToken("hybrid_monitor_com.bytedance.android.monitorV2.settings.IMonitorSettings", settingsData.getToken());
        }
    }
}
