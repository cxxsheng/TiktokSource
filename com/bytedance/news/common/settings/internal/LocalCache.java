package com.bytedance.news.common.settings.internal;

import X.C11H4;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.news.common.settings.SettingsConfig;
import com.bytedance.news.common.settings.SettingsConfigProvider;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.news.common.settings.api.exposed.ExposedManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class LocalCache {
    public static volatile LocalCache INSTANCE;
    public Context mContext;
    public JSONObject mDiffObject;
    public SharedPreferences mDiffSharedP;
    public SharedPreferences mSharedP;
    public HashMap<String, SettingsData> mCache = new HashMap<>();
    public final SettingsData EMPTY = new SettingsData(null, null, "", false);

    public void quitSafeMode() {
        this.mSharedP.edit().remove("key_safe_mode_fixing_timestamp").remove("key_safe_mode_expiring_time").remove("key_safe_mode_fixed_settings").apply();
    }

    public JSONObject getFixedSettings() {
        try {
            return new JSONObject(this.mSharedP.getString("key_safe_mode_fixed_settings", "{}"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.LocalCache", "getFixedSettings", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public boolean isInSafeMode() {
        if (!this.mSharedP.contains("key_safe_mode_fixing_timestamp") || !this.mSharedP.contains("key_safe_mode_expiring_time")) {
            return false;
        }
        long j = this.mSharedP.getLong("key_safe_mode_fixing_timestamp", 0L);
        if (System.currentTimeMillis() - j <= this.mSharedP.getLong("key_safe_mode_expiring_time", 0L)) {
            return true;
        }
        quitSafeMode();
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.11H4] */
    public synchronized C11H4 getLocalDiffSettingsData() {
        final CopyOnWriteArrayList copyOnWriteArrayList;
        final CopyOnWriteArrayList copyOnWriteArrayList2;
        final CopyOnWriteArrayList copyOnWriteArrayList3;
        if (this.mDiffSharedP == null) {
            this.mDiffSharedP = KevaSpAopHook.getSharedPreferences(this.mContext, "diff_settings.sp", 0);
        }
        copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        copyOnWriteArrayList3 = new CopyOnWriteArrayList();
        for (Map.Entry<String, ?> entry : this.mDiffSharedP.getAll().entrySet()) {
            String key = entry.getKey();
            if (!TextUtils.isEmpty(key)) {
                if (key.contains("key_local_app_settings_data")) {
                    String strValueOf = String.valueOf(entry.getValue());
                    if (!TextUtils.isEmpty(strValueOf)) {
                        try {
                            copyOnWriteArrayList.add(new JSONObject(strValueOf));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.LocalCache", "getLocalDiffSettingsData", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                } else if (key.contains("key_diff_app_settings_timestamp")) {
                    String strValueOf2 = String.valueOf(entry.getValue());
                    if (!TextUtils.isEmpty(strValueOf2)) {
                        try {
                            copyOnWriteArrayList3.add(new JSONObject(strValueOf2));
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.news.com.set1.in.LocalCache", "getLocalDiffSettingsData", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                } else if (key.contains("key_local_settings_dff_last")) {
                    String strValueOf3 = String.valueOf(entry.getValue());
                    if (!TextUtils.isEmpty(strValueOf3)) {
                        try {
                            copyOnWriteArrayList2.add(new JSONObject(strValueOf3));
                        } catch (JSONException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.news.com.set1.in.LocalCache", "getLocalDiffSettingsData", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        }
                    }
                }
            }
        }
        return new Object(copyOnWriteArrayList, copyOnWriteArrayList3, copyOnWriteArrayList2) { // from class: X.11H4
            public final List<JSONObject> LIZ;
            public final List<JSONObject> LIZIZ;
            public final List<JSONObject> LIZJ;

            {
                this.LIZ = copyOnWriteArrayList;
                this.LIZIZ = copyOnWriteArrayList3;
                this.LIZJ = copyOnWriteArrayList2;
            }
        };
    }

    public static LocalCache getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (LocalCache.class) {
                if (INSTANCE == null) {
                    INSTANCE = new LocalCache(context);
                }
            }
        }
        return INSTANCE;
    }

    public LocalCache(Context context) {
        this.mContext = context;
        SettingsConfigProvider settingsConfigProvider = (SettingsConfigProvider) ServiceManager.getService(SettingsConfigProvider.class);
        if (settingsConfigProvider != null && settingsConfigProvider.getConfig() != null) {
            this.mSharedP = settingsConfigProvider.getConfig().getSharedPreferences(context, "__local_settings_data.sp", 0, false);
        }
        if (this.mSharedP == null) {
            this.mSharedP = KevaSpAopHook.getSharedPreferences(context, "__local_settings_data.sp", 0);
        }
    }

    public synchronized SettingsData getLocalSettingsData(String str) {
        JSONObject jSONObject;
        SettingsData settingsData = this.mCache.get(str);
        if (settingsData != null) {
            if (settingsData == this.EMPTY) {
                settingsData = null;
            }
            return settingsData;
        }
        String string = this.mSharedP.getString(convertKey("key_local_app_settings_data", str), "");
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONObject jSONObject2 = new JSONObject(string);
                String string2 = this.mSharedP.getString(convertKey("key_local_user_settings_data", str), "");
                if (!TextUtils.isEmpty(string2)) {
                    jSONObject = new JSONObject(string2);
                } else {
                    jSONObject = new JSONObject();
                }
                SettingsData settingsData2 = new SettingsData(jSONObject2, jSONObject, this.mSharedP.getString(convertKey("key_last_update_token", str), ""), false);
                this.mCache.put(str, settingsData2);
                return settingsData2;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.LocalCache", "getLocalSettingsData", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.mCache.put(str, this.EMPTY);
        return null;
    }

    public static String convertKey(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_");
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public synchronized void updateSingleSettingsData(JSONObject jSONObject, String str) {
        if (ExposedManager.sDebugTeller != null && ExposedManager.sDebugTeller.isDebug().booleanValue()) {
            String next = jSONObject.keys().next();
            SettingsData localSettingsData = getLocalSettingsData(str);
            if (localSettingsData != null) {
                JSONObject appSettings = localSettingsData.getAppSettings();
                try {
                    appSettings.put(next, jSONObject.opt(next));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.LocalCache", "updateSingleSettingsData", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                this.mCache.put(str, localSettingsData);
                SharedPreferences.Editor editorEdit = this.mSharedP.edit();
                try {
                    editorEdit.putString(convertKey("key_local_app_settings_data", str), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(appSettings));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.news.com.set1.in.LocalCache", "updateSingleSettingsData", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                editorEdit.apply();
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:19|55|20|59|21|(1:23)(1:24)|(9:64|25|(2:28|26)|66|29|(4:32|(3:67|34|71)(1:70)|69|30)|68|35|(2:38|36))|62|46|(2:57|50)|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0106, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0107, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.news.com.set1.in.LocalCache", "saveDiffContent", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void saveDiffContent(com.bytedance.news.common.settings.SettingsConfig r22, boolean r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.news.common.settings.internal.LocalCache.saveDiffContent(com.bytedance.news.common.settings.SettingsConfig, boolean):void");
    }

    private void updateOldSettings(JSONObject jSONObject, String str, Object obj) throws JSONException {
        if (this.mDiffObject == null) {
            this.mDiffObject = new JSONObject();
        }
        this.mDiffObject.put(str, obj);
        jSONObject.put(str, obj);
    }

    public synchronized void setLocalSettingsData(SettingsData settingsData, SettingsConfig settingsConfig, boolean z) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4;
        Object objOpt;
        Object objOpt2;
        String strValueOf;
        String strValueOf2;
        Object objOpt3;
        Object objOpt4;
        String strValueOf3;
        String strValueOf4;
        JSONObject appSettings = settingsData.getAppSettings();
        JSONObject userSettings = settingsData.getUserSettings();
        SettingsData localSettingsData = getLocalSettingsData(settingsConfig.getId());
        if (localSettingsData != null) {
            JSONObject appSettings2 = localSettingsData.getAppSettings();
            JSONObject userSettings2 = localSettingsData.getUserSettings();
            if (appSettings2 == null) {
                appSettings2 = new JSONObject();
            }
            if (userSettings2 == null) {
                userSettings2 = new JSONObject();
            }
            if (appSettings != null) {
                Iterator<String> itKeys = appSettings.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        objOpt3 = appSettings.opt(next);
                        objOpt4 = appSettings2.opt(next);
                        strValueOf3 = String.valueOf(objOpt3);
                        strValueOf4 = String.valueOf(objOpt4);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.LocalCache", "setLocalSettingsData", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if ((objOpt3 instanceof JSONObject) && (objOpt4 instanceof JSONObject)) {
                        try {
                            JsonObject jsonObject = (JsonObject) new JsonParser().parse(strValueOf3);
                            JsonObject jsonObject2 = (JsonObject) new JsonParser().parse(strValueOf4);
                            if (jsonObject != null && !jsonObject.equals(jsonObject2)) {
                                updateOldSettings(appSettings2, next, objOpt3);
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.news.com.set1.in.LocalCache", "setLocalSettingsData", "java/lang/Exception", ProfileManager.VERSION);
                            if (!TextUtils.equals(strValueOf3, strValueOf4)) {
                                updateOldSettings(appSettings2, next, objOpt3);
                            }
                        }
                    } else if (!TextUtils.equals(strValueOf3, strValueOf4)) {
                        updateOldSettings(appSettings2, next, objOpt3);
                    }
                }
            }
            if (userSettings != null) {
                Iterator<String> itKeys2 = userSettings.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    try {
                        objOpt = userSettings.opt(next2);
                        objOpt2 = userSettings2.opt(next2);
                        strValueOf = String.valueOf(objOpt);
                        strValueOf2 = String.valueOf(objOpt2);
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.news.com.set1.in.LocalCache", "setLocalSettingsData", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                    if ((objOpt instanceof JSONObject) && (objOpt2 instanceof JSONObject)) {
                        try {
                            JsonObject jsonObject3 = (JsonObject) new JsonParser().parse(strValueOf);
                            JsonObject jsonObject4 = (JsonObject) new JsonParser().parse(strValueOf2);
                            if (jsonObject3 != null && !jsonObject3.equals(jsonObject4)) {
                                updateOldSettings(userSettings2, next2, objOpt);
                            }
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.news.com.set1.in.LocalCache", "setLocalSettingsData", "java/lang/Exception", ProfileManager.VERSION);
                            if (!TextUtils.equals(strValueOf, strValueOf2)) {
                                updateOldSettings(userSettings2, next2, objOpt);
                            }
                        }
                    } else if (!TextUtils.equals(strValueOf, strValueOf2)) {
                        updateOldSettings(userSettings2, next2, objOpt);
                    }
                }
            }
            this.mCache.put(settingsConfig.getId(), localSettingsData);
            SharedPreferences.Editor editorEdit = this.mSharedP.edit();
            try {
                editorEdit.putString(convertKey("key_last_update_token", settingsConfig.getId()), settingsData.getToken());
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.b.news.com.set1.in.LocalCache", "setLocalSettingsData", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            }
            try {
                String strConvertKey = convertKey("key_local_app_settings_data", settingsConfig.getId());
                if (appSettings != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(appSettings2);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = "";
                }
                editorEdit.putString(strConvertKey, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4);
            } catch (Exception e6) {
                CatcherTrace.reportThrowable(e6, "c.b.news.com.set1.in.LocalCache", "setLocalSettingsData", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
            }
            try {
                String strConvertKey2 = convertKey("key_local_user_settings_data", settingsConfig.getId());
                if (userSettings != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(userSettings2);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = "";
                }
                editorEdit.putString(strConvertKey2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3);
            } catch (Exception e7) {
                CatcherTrace.reportThrowable(e7, "c.b.news.com.set1.in.LocalCache", "setLocalSettingsData", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
            }
            editorEdit.apply();
            saveDiffContent(settingsConfig, z);
        } else {
            this.mCache.put(settingsConfig.getId(), settingsData);
            SharedPreferences.Editor editorEdit2 = this.mSharedP.edit();
            try {
                editorEdit2.putString(convertKey("key_last_update_token", settingsConfig.getId()), settingsData.getToken());
            } catch (Exception e8) {
                CatcherTrace.reportThrowable(e8, "c.b.news.com.set1.in.LocalCache", "setLocalSettingsData", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
            }
            try {
                String strConvertKey3 = convertKey("key_local_app_settings_data", settingsConfig.getId());
                if (appSettings != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(appSettings);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
                }
                editorEdit2.putString(strConvertKey3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            } catch (Exception e9) {
                CatcherTrace.reportThrowable(e9, "c.b.news.com.set1.in.LocalCache", "setLocalSettingsData", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
            }
            try {
                String strConvertKey4 = convertKey("key_local_user_settings_data", settingsConfig.getId());
                if (userSettings != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(userSettings);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                editorEdit2.putString(strConvertKey4, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            } catch (Exception e10) {
                CatcherTrace.reportThrowable(e10, "c.b.news.com.set1.in.LocalCache", "setLocalSettingsData", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e10);
            }
            editorEdit2.apply();
        }
    }
}
