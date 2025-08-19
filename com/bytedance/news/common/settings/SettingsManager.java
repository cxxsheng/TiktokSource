package com.bytedance.news.common.settings;

import O.O;
import X.C11H4;
import X.C205017154a;
import X.C205018154b;
import X.InterfaceC205021154e;
import X.InterfaceC21652419hn;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.news.common.settings.SettingsConfigProvider;
import com.bytedance.news.common.settings.SettingsManager;
import com.bytedance.news.common.settings.SettingsUpdateListener;
import com.bytedance.news.common.settings.api.Response;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.news.common.settings.api.Storage;
import com.bytedance.news.common.settings.api.annotation.ILocalSettings;
import com.bytedance.news.common.settings.api.annotation.ISettings;
import com.bytedance.news.common.settings.api.cache.CtxInfoManager;
import com.bytedance.news.common.settings.api.exposed.ExposedManager;
import com.bytedance.news.common.settings.api.model.SettingsByteSyncModel;
import com.bytedance.news.common.settings.internal.GlobalConfig;
import com.bytedance.news.common.settings.internal.LocalCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.service.middleware.applog.ApplogService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class SettingsManager {
    public static final ConcurrentHashMap<SettingsUpdateListener, Boolean> LISTENERS;
    public static final C205018154b LOCAL_SETTINGS_CACHE;
    public static final Handler MAIN_HANDLER;
    public static final C205017154a SETTINGS_CACHE;
    public static long initTime;
    public static long requestTime;
    public static volatile boolean sFirstRequestServer;
    public static volatile boolean sHasInitialed;
    public static volatile boolean sIsUpdating;
    public static long sLastTryUpdateTime;
    public static long sLastUpdateTime;
    public static volatile LazyConfig sLazyConfig;
    public static volatile SettingsConfig sSettingsConfig;
    public static SettingsByteSyncModel settingsByteSyncModel;

    public static synchronized ConcurrentHashMap<String, Long> getUsedKeysTimes() {
        return ExposedManager.getUsedKeys();
    }

    public static Response updateSettingsWhenLaunchCrash() {
        checkConfig();
        if (sIsUpdating) {
            return null;
        }
        return doUpdateSettings(true);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SettingsManager_<clinit>_MAIN_HANDLER");
        MAIN_HANDLER = transmitHandler;
        LISTENERS = new ConcurrentHashMap<>();
        SETTINGS_CACHE = new C205017154a();
        LOCAL_SETTINGS_CACHE = new C205018154b();
        settingsByteSyncModel = null;
        sFirstRequestServer = true;
        sLastUpdateTime = 0L;
        sLastTryUpdateTime = 0L;
        sIsUpdating = false;
    }

    public static void checkConfig() {
        SettingsConfig settingsConfigCreate;
        if (!sHasInitialed) {
            synchronized (SettingsManager.class) {
                if (!sHasInitialed) {
                    final SettingsConfigProvider settingsConfigProvider = (SettingsConfigProvider) ServiceManager.getService(SettingsConfigProvider.class);
                    if (settingsConfigProvider == null || (settingsConfigCreate = settingsConfigProvider.getConfig()) == null) {
                        if (sLazyConfig != null) {
                            settingsConfigCreate = sLazyConfig.create();
                        } else {
                            settingsConfigCreate = null;
                        }
                        sLazyConfig = null;
                        if (settingsConfigCreate != null) {
                        }
                    }
                    settingsConfigCreate.setId("");
                    GlobalConfig.init(settingsConfigCreate.getContext());
                    sSettingsConfig = settingsConfigCreate;
                    ExposedManager.setIconfig(settingsConfigCreate);
                    ExposedManager.setReportSettingsStack(settingsConfigCreate.isReportSettingsStack());
                    ExposedManager.setDebugTeller(settingsConfigCreate.getDebugTeller());
                    ExposedManager.setInitSystemTime(System.currentTimeMillis());
                    ApplogService applogService = (ApplogService) ServiceManager.getService(ApplogService.class);
                    if (applogService != null) {
                        applogService.registerHeaderCustomCallback(new InterfaceC21652419hn() { // from class: X.154f
                            @Override // X.InterfaceC21652419hn
                            public final void LIZ(JSONObject jSONObject) throws JSONException {
                                String exposedVids;
                                SettingsConfigProvider settingsConfigProvider2 = settingsConfigProvider;
                                if (settingsConfigProvider2 != null) {
                                    settingsConfigProvider2.getLazyConfig();
                                }
                                try {
                                    exposedVids = ExposedManager.getInstance(GlobalConfig.getContext()).getExposedVids();
                                } catch (RuntimeException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.news.com.set1.SettingsManager$3", "uhea", "java/lang/RuntimeException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    exposedVids = "";
                                }
                                if (!TextUtils.isEmpty(exposedVids) && jSONObject != null) {
                                    try {
                                        jSONObject.put("ab_sdk_version", exposedVids);
                                        SettingsConfigProvider settingsConfigProvider3 = settingsConfigProvider;
                                        if (settingsConfigProvider3 != null && settingsConfigProvider3.getConfig() != null) {
                                            settingsConfigProvider.getConfig().getAbReportService();
                                        }
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.news.com.set1.SettingsManager$3", "uhea", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    }
                                }
                            }
                        });
                    }
                    sHasInitialed = true;
                    initTime = System.currentTimeMillis();
                }
            }
        }
        if (sSettingsConfig != null) {
        } else {
            throw new IllegalStateException("SettingsManager尚未被配置");
        }
    }

    public static void init(LazyConfig lazyConfig) {
        sLazyConfig = lazyConfig;
    }

    public static void setSettingsByteSyncModel(SettingsByteSyncModel settingsByteSyncModel2) {
        settingsByteSyncModel = settingsByteSyncModel2;
    }

    public static int getClientSettingNumber(String str) {
        return getClientSettingNumber(str, 0);
    }

    public static void unregisterListener(SettingsUpdateListener settingsUpdateListener) {
        LISTENERS.remove(settingsUpdateListener);
    }

    public static synchronized C11H4 getLocalDiffSettingsData(Context context) {
        return LocalCache.getInstance(context).getLocalDiffSettingsData();
    }

    public static boolean isMatchTimeToByteSync(SettingsByteSyncModel settingsByteSyncModel2) {
        if (settingsByteSyncModel2.timeStamp < Math.max(initTime, requestTime)) {
            return false;
        }
        return true;
    }

    public static SettingsData obtainSettingsFast(Context context) {
        if (context instanceof Application) {
            return LocalCache.getInstance(context).getLocalSettingsData("");
        }
        return LocalCache.getInstance(context.getApplicationContext()).getLocalSettingsData("");
    }

    public static void updateSettings(final boolean z) {
        checkConfig();
        if (sIsUpdating) {
            return;
        }
        sSettingsConfig.getExecutor().execute(new Runnable() { // from class: X.154j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                SettingsManager.doUpdateSettings(z);
            }
        });
    }

    public static <T> T obtain(Class<T> cls) {
        checkConfig();
        if (ISettings.class.isAssignableFrom(cls)) {
            return (T) SETTINGS_CACHE.LIZJ(cls, sSettingsConfig, "");
        }
        if (ILocalSettings.class.isAssignableFrom(cls)) {
            return (T) LOCAL_SETTINGS_CACHE.LIZIZ(cls, sSettingsConfig, "");
        }
        throw new IllegalArgumentException("tClass必须是ISettings或ILocalSettings的子类");
    }

    public static void onUpdateSettings(final SettingsData settingsData) {
        for (final Map.Entry<SettingsUpdateListener, Boolean> entry : LISTENERS.entrySet()) {
            if (entry != null) {
                if (entry.getValue().booleanValue()) {
                    MAIN_HANDLER.post(new Runnable() { // from class: X.154i
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((SettingsUpdateListener) entry.getKey()).onSettingsUpdate(settingsData);
                        }
                    });
                } else {
                    entry.getKey().onSettingsUpdate(settingsData);
                }
            }
        }
    }

    public static synchronized String updateAppSetting(JSONObject jSONObject) {
        String strLJ;
        strLJ = "";
        if (ExposedManager.sDebugTeller != null && ExposedManager.sDebugTeller.isDebug().booleanValue()) {
            strLJ = SETTINGS_CACHE.LJ(jSONObject, sSettingsConfig);
            SettingsData localSettingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData(sSettingsConfig.getId());
            if (localSettingsData != null) {
                onUpdateSettings(localSettingsData);
            }
        }
        return strLJ;
    }

    public static void clearSpFilesWhenLaunchCrash(Context context) {
        try {
            new StringBuilder();
            for (String str : new File(O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent(), "/shared_prefs/")).list()) {
                if (!TextUtils.isEmpty(str) && str.endsWith(".sp.xml")) {
                    KevaSpAopHook.getSharedPreferences(context, str.replace(".xml", ""), 0).edit().clear().commit();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.SettingsManager", "clearSpFilesWhenLaunchCrash", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void notifySettingsUpdate(Response response) {
        SettingsData settingsData = response.settingsData;
        if (settingsData != null) {
            SETTINGS_CACHE.LIZLLL(settingsData, sSettingsConfig, sFirstRequestServer);
        }
        if (response.vidInfo != null) {
            try {
                ExposedManager.getInstance(GlobalConfig.getContext()).updateVidInfo(response.vidInfo);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.news.com.set1.SettingsManager", "notifySettingsUpdate", "java/lang/RuntimeException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        CtxInfoManager.getInstance(GlobalConfig.getContext()).updateCtxInfo(response.ctxInfos);
        CtxInfoManager.getInstance(GlobalConfig.getContext()).updateSettingsTime(response.settingsTime);
        SettingsData localSettingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData(sSettingsConfig.getId());
        if (localSettingsData != null) {
            onUpdateSettings(localSettingsData);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if (r6.length() > 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.news.common.settings.api.Response checkedBySafeMode(com.bytedance.news.common.settings.api.Response r8) throws org.json.JSONException {
        /*
            com.bytedance.news.common.settings.api.SettingsData r0 = r8.settingsData
            if (r0 != 0) goto L5
            return r8
        L5:
            android.content.Context r0 = com.bytedance.news.common.settings.internal.GlobalConfig.getContext()     // Catch: java.lang.Exception -> L8a
            com.bytedance.news.common.settings.internal.LocalCache r0 = com.bytedance.news.common.settings.internal.LocalCache.getInstance(r0)     // Catch: java.lang.Exception -> L8a
            boolean r0 = r0.isInSafeMode()     // Catch: java.lang.Exception -> L8a
            if (r0 == 0) goto L96
            android.content.Context r0 = com.bytedance.news.common.settings.internal.GlobalConfig.getContext()     // Catch: java.lang.Exception -> L8a
            com.bytedance.news.common.settings.internal.LocalCache r0 = com.bytedance.news.common.settings.internal.LocalCache.getInstance(r0)     // Catch: java.lang.Exception -> L8a
            org.json.JSONObject r6 = r0.getFixedSettings()     // Catch: java.lang.Exception -> L8a
            com.bytedance.news.common.settings.api.SettingsData r0 = r8.settingsData     // Catch: java.lang.Exception -> L8a
            org.json.JSONObject r0 = r0.getAppSettings()     // Catch: java.lang.Exception -> L8a
            r7 = 1
            if (r0 != 0) goto L48
            int r0 = r6.length()     // Catch: java.lang.Exception -> L8a
            if (r0 <= 0) goto L7e
        L2e:
            com.bytedance.news.common.settings.api.SettingsData r3 = new com.bytedance.news.common.settings.api.SettingsData     // Catch: java.lang.Exception -> L8a
            com.bytedance.news.common.settings.api.SettingsData r0 = r8.settingsData     // Catch: java.lang.Exception -> L8a
            org.json.JSONObject r2 = r0.getUserSettings()     // Catch: java.lang.Exception -> L8a
            com.bytedance.news.common.settings.api.SettingsData r0 = r8.settingsData     // Catch: java.lang.Exception -> L8a
            java.lang.String r1 = r0.getToken()     // Catch: java.lang.Exception -> L8a
            com.bytedance.news.common.settings.api.SettingsData r0 = r8.settingsData     // Catch: java.lang.Exception -> L8a
            boolean r0 = r0.isFromServer()     // Catch: java.lang.Exception -> L8a
            r3.<init>(r6, r2, r1, r0)     // Catch: java.lang.Exception -> L8a
            r8.settingsData = r3     // Catch: java.lang.Exception -> L8a
            goto L7d
        L48:
            com.bytedance.news.common.settings.api.SettingsData r0 = r8.settingsData     // Catch: java.lang.Exception -> L8a
            org.json.JSONObject r5 = r0.getAppSettings()     // Catch: java.lang.Exception -> L8a
            java.util.Iterator r4 = r6.keys()     // Catch: java.lang.Exception -> L8a
        L52:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Exception -> L8a
            if (r0 == 0) goto L79
            java.lang.Object r3 = r4.next()     // Catch: java.lang.Exception -> L8a
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L8a
            java.lang.Object r2 = r6.opt(r3)     // Catch: java.lang.Exception -> L8a
            java.lang.Object r0 = r5.opt(r3)     // Catch: java.lang.Exception -> L8a
            java.lang.String r1 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L8a
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Exception -> L8a
            if (r0 != 0) goto L52
            r5.put(r3, r2)     // Catch: java.lang.Exception -> L8a
            r7 = 0
            goto L52
        L79:
            r6 = r5
            if (r7 == 0) goto L2e
            goto L7e
        L7d:
            return r8
        L7e:
            android.content.Context r0 = com.bytedance.news.common.settings.internal.GlobalConfig.getContext()     // Catch: java.lang.Exception -> L8a
            com.bytedance.news.common.settings.internal.LocalCache r0 = com.bytedance.news.common.settings.internal.LocalCache.getInstance(r0)     // Catch: java.lang.Exception -> L8a
            r0.quitSafeMode()     // Catch: java.lang.Exception -> L8a
            return r8
        L8a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.news.com.set1.SettingsManager"
            java.lang.String r0 = "checkedBySafeMode"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L96:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.news.common.settings.SettingsManager.checkedBySafeMode(com.bytedance.news.common.settings.api.Response):com.bytedance.news.common.settings.api.Response");
    }

    public static void updateSettingKey(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        SettingsData localSettingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData(sSettingsConfig.getId());
        if (localSettingsData != null) {
            JSONObject appSettings = localSettingsData.getAppSettings();
            if (appSettings != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (appSettings.has(next)) {
                        try {
                            appSettings.put(next, jSONObject.opt(next));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.SettingsManager", "updateSettingKey", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } else if ("__null".equals(next) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(next)) != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            if (!jSONArrayOptJSONArray.isNull(i)) {
                                String strOptString = jSONArrayOptJSONArray.optString(i);
                                if (!TextUtils.isEmpty(strOptString) && appSettings.has(strOptString)) {
                                    appSettings.remove(strOptString);
                                }
                            }
                        }
                    }
                }
            }
            SETTINGS_CACHE.LIZLLL(localSettingsData, sSettingsConfig, false);
            onUpdateSettings(localSettingsData);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.news.common.settings.api.Response doUpdateSettings(boolean r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.news.common.settings.SettingsManager.doUpdateSettings(boolean):com.bytedance.news.common.settings.api.Response");
    }

    public static void registerListener(SettingsUpdateListener settingsUpdateListener, boolean z) {
        LISTENERS.put(settingsUpdateListener, Boolean.valueOf(z));
    }

    public static int getClientSettingNumber(String str, int i) {
        Storage storageLIZ;
        checkConfig();
        InterfaceC205021154e storageFactory = sSettingsConfig.getStorageFactory();
        if (storageFactory != null && (storageLIZ = storageFactory.LIZ(str, false)) != null) {
            return storageLIZ.getInt(str, i);
        }
        return i;
    }

    public static synchronized void setClientSetting(String str, int i) {
        Storage storageLIZ;
        if (ExposedManager.sDebugTeller != null && ExposedManager.sDebugTeller.isDebug().booleanValue()) {
            checkConfig();
            InterfaceC205021154e storageFactory = sSettingsConfig.getStorageFactory();
            if (storageFactory != null && (storageLIZ = storageFactory.LIZ(str, false)) != null) {
                storageLIZ.putInt(str, i);
                storageLIZ.apply();
            }
        }
    }
}
