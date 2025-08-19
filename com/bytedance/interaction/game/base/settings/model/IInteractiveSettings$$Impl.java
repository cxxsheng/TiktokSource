package com.bytedance.interaction.game.base.settings.model;

import X.C1529390pnC;
import X.C535801w9;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.news.common.settings.api.Storage;
import com.bytedance.news.common.settings.api.exposed.ExposedManager;
import com.bytedance.news.common.settings.internal.GlobalConfig;
import com.bytedance.news.common.settings.internal.IEnsureWrapper;
import com.bytedance.news.common.settings.internal.InstanceCache;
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
public class IInteractiveSettings$$Impl implements IInteractiveSettings {
    public static final Gson GSON = new Gson();
    public static final int VERSION = 1609628160;
    public Storage mStorage;
    public final ConcurrentHashMap<String, Object> mStickySettings = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> mTransientSettings = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> mCachedSettings = new ConcurrentHashMap<>();
    public final InstanceCreator mInstanceCreator = new InstanceCreator() { // from class: X.154q
        @Override // com.bytedance.news.common.settings.internal.InstanceCreator
        public final <T> T create(Class<T> cls) {
            if (cls == C535801w9.class) {
                return (T) new C535801w9();
            }
            return null;
        }
    };
    public ExposedManager mExposedManager = ExposedManager.getInstance(GlobalConfig.getContext());
    public IEnsure iEnsure = IEnsureWrapper.getInstance();

    @Override // com.bytedance.interaction.game.base.settings.model.IInteractiveSettings
    public C535801w9 getInteractiveGameConfigs() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("interactive_game_config") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = interactive_game_config time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("interactive_game_config")) {
            return (C535801w9) this.mCachedSettings.get("interactive_game_config");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("interactive_game_config")) {
            String string = this.mStorage.getString("interactive_game_config");
            InstanceCache.obtain(C535801w9.class, this.mInstanceCreator).getClass();
            C535801w9 c535801w9LIZ = C535801w9.LIZ(string);
            if (c535801w9LIZ == null) {
                return c535801w9LIZ;
            }
            this.mCachedSettings.put("interactive_game_config", c535801w9LIZ);
            return c535801w9LIZ;
        }
        return null;
    }

    @Override // com.bytedance.interaction.game.base.settings.model.IInteractiveSettings
    public C1529390pnC getPredefineConfig() {
        IEnsure iEnsure;
        if (ExposedManager.needsReporting("predefine") && (iEnsure = this.iEnsure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings key = predefine time = ");
            sb.append(ExposedManager.getSettingsUsingTime());
            sb.append(" thread name = ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            iEnsure.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (this.mCachedSettings.containsKey("predefine")) {
            return (C1529390pnC) this.mCachedSettings.get("predefine");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("predefine")) {
            try {
                C1529390pnC c1529390pnC = (C1529390pnC) GSON.fromJson(this.mStorage.getString("predefine"), new TypeToken<C1529390pnC>() { // from class: X.1558
                }.getType());
                if (c1529390pnC == null) {
                    return c1529390pnC;
                }
                this.mCachedSettings.put("predefine", c1529390pnC);
                return c1529390pnC;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.int1.gam.ba.set1.mo.iin", "gpre45con", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public IInteractiveSettings$$Impl(Storage storage) {
        this.mStorage = storage;
    }

    @Override // com.bytedance.news.common.settings.api.annotation.ISettings
    public void updateSettings(SettingsData settingsData) {
        MetaInfo metaInfo = MetaInfo.getInstance(GlobalConfig.getContext());
        if (settingsData == null) {
            if (1609628160 != metaInfo.getSettingsVersion("interactive_sdk_com.bytedance.interaction.game.base.settings.model.IInteractiveSettings")) {
                settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("interactive_sdk");
                try {
                    if (ExposedManager.isUseOneSpForAppSettingsStatic()) {
                        if (settingsData != null) {
                            metaInfo.setSettingsVersion("interactive_sdk_com.bytedance.interaction.game.base.settings.model.IInteractiveSettings", VERSION);
                        } else {
                            return;
                        }
                    } else {
                        metaInfo.setSettingsVersion("interactive_sdk_com.bytedance.interaction.game.base.settings.model.IInteractiveSettings", VERSION);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.int1.gam.ba.set1.mo.iin", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
                    if (settingsData != null) {
                        metaInfo.setSettingsVersion("interactive_sdk_com.bytedance.interaction.game.base.settings.model.IInteractiveSettings", VERSION);
                    }
                    IEnsure iEnsure = this.iEnsure;
                    if (iEnsure != null) {
                        iEnsure.ensureNotReachHere(th, "isUseOneSpForAppSettingsStatic error");
                    }
                }
            } else if (metaInfo.needUpdate("interactive_sdk_com.bytedance.interaction.game.base.settings.model.IInteractiveSettings", "interactive_sdk")) {
                settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("interactive_sdk");
            } else {
                try {
                    if (ExposedManager.isUseOneSpForAppSettingsStatic() && !metaInfo.isOneSpMigrateDone("interactive_sdk_com.bytedance.interaction.game.base.settings.model.IInteractiveSettings")) {
                        settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("interactive_sdk");
                        metaInfo.setOneSpMigrateDone("interactive_sdk_com.bytedance.interaction.game.base.settings.model.IInteractiveSettings");
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.int1.gam.ba.set1.mo.iin", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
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
                if (appSettings.has("predefine")) {
                    this.mStorage.putString("predefine", appSettings.optString("predefine"));
                    this.mCachedSettings.remove("predefine");
                }
                if (appSettings.has("interactive_game_config")) {
                    this.mStorage.putString("interactive_game_config", appSettings.optString("interactive_game_config"));
                    this.mCachedSettings.remove("interactive_game_config");
                }
            }
            this.mStorage.apply();
            metaInfo.setStorageKeyUpdateToken("interactive_sdk_com.bytedance.interaction.game.base.settings.model.IInteractiveSettings", settingsData.getToken());
        }
    }
}
