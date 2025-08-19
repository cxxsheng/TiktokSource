package com.bytedance.vmsdk.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes16.dex */
public class SettingsManager {
    public static volatile SettingsManager sInstance;
    public SharedPreferences mSP;
    public Integer mSettingsTime = 0;
    public HashMap<String, Object> mSettingsCache = null;
    public HashMap<String, Object> mExperimentKeyCache = new HashMap<>();
    public Context mContext = null;

    public Integer getSettingsTime() {
        return this.mSettingsTime;
    }

    public static SettingsManager inst() {
        if (sInstance == null) {
            synchronized (SettingsManager.class) {
                if (sInstance == null) {
                    sInstance = new SettingsManager();
                }
            }
        }
        return sInstance;
    }

    private HashMap<String, Object> tryLoadSettingsCache() {
        SharedPreferences sharedPreferences = this.mSP;
        if (sharedPreferences == null || !sharedPreferences.contains("vmsdk_settings")) {
            return null;
        }
        String string = this.mSP.getString("vmsdk_settings", "");
        if (this.mSP.contains("vmsdk_settings_time")) {
            this.mSettingsTime = Integer.valueOf(this.mSP.getInt("vmsdk_settings_time", 0));
        } else {
            this.mSettingsTime = 0;
        }
        try {
            Gson gson = new Gson();
            JsonElement jsonElement = (JsonElement) gson.fromJson(string, JsonElement.class);
            if (jsonElement != null) {
                return (HashMap) gson.fromJson((JsonElement) jsonElement.getAsJsonObject(), HashMap.class);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.set1.SettingsManager", "tryLoadSettingsCache", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return null;
    }

    public int getSettingsFlag() {
        int iIntValue;
        Object obj;
        Integer num = 0;
        try {
            iIntValue = ((Integer) new ExperimentKey("VMSDK", num.getClass(), num).LIZ(true)).intValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.set1.SettingsManager", "getSettingsFlag", "java/lang/Throwable", ProfileManager.VERSION);
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            HashMap<String, Object> map = this.mSettingsCache;
            if (map == null) {
                return 0;
            }
            try {
                Map map2 = (Map) map.get("vmsdk_common");
                if (map2 != null && (obj = map2.get("VMSDK")) != null) {
                    iIntValue = ((Integer) obj).intValue();
                    return iIntValue;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.vms.set1.SettingsManager", "getSettingsFlag", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return iIntValue;
    }

    private SharedPreferences initCacheSP(Context context) {
        this.mContext = context;
        SharedPreferences sharedPreferences = this.mSP;
        if (sharedPreferences == null) {
            return KevaSpAopHook.getSharedPreferences(context, "vmsdk_settings_manager_sp", 0);
        }
        return sharedPreferences;
    }

    public HashMap<String, Object> initSettings(Context context) {
        HashMap<String, Object> mapTryLoadSettingsCache;
        synchronized (this) {
            if (context != null) {
                this.mSP = initCacheSP(context);
                mapTryLoadSettingsCache = tryLoadSettingsCache();
                this.mSettingsCache = mapTryLoadSettingsCache;
            } else {
                mapTryLoadSettingsCache = tryLoadSettingsCache();
                this.mSettingsCache = mapTryLoadSettingsCache;
            }
        }
        return mapTryLoadSettingsCache;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0077 A[PHI: r1
      0x0077: PHI (r1v8 java.lang.Object) = (r1v4 java.lang.Object), (r1v2 java.lang.Object) binds: [B:33:0x0075, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean getSettingsFromCache(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.String r9 = "1"
            java.lang.String r8 = "java/lang/Throwable"
            java.lang.String r7 = "getSettingsFromCache"
            java.lang.String r6 = "c.b.vms.set1.SettingsManager"
            java.lang.String r5 = ""
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            r10 = 0
            if (r0 == 0) goto L12
            return r10
        L12:
            r1 = 0
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r11.mExperimentKeyCache     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r0.getOrDefault(r12, r1)     // Catch: java.lang.Throwable -> L32
            if (r1 != 0) goto L36
            com.bytedance.dataplatform.config.ExperimentKey r2 = new com.bytedance.dataplatform.config.ExperimentKey     // Catch: java.lang.Throwable -> L32
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Throwable -> L32
            r2.<init>(r12, r0, r5)     // Catch: java.lang.Throwable -> L32
            r0 = 1
            java.lang.Object r1 = r2.LIZ(r0)     // Catch: java.lang.Throwable -> L32
            if (r1 != 0) goto L2c
            r1 = r5
        L2c:
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r11.mExperimentKeyCache     // Catch: java.lang.Throwable -> L32
            r0.put(r12, r1)     // Catch: java.lang.Throwable -> L32
            goto L36
        L32:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
        L36:
            java.lang.String r4 = "true"
            if (r1 == 0) goto L40
            boolean r0 = r1.equals(r5)
            if (r0 == 0) goto L77
        L40:
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r11.mSettingsCache
            if (r2 != 0) goto L45
            return r10
        L45:
            java.lang.String r0 = "vmsdk_common"
            java.lang.Object r0 = r2.get(r0)     // Catch: java.lang.Throwable -> L71
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L75
            java.lang.Object r3 = r0.get(r12)     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L75
            java.lang.String r2 = "all"
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L71
            boolean r0 = r2.equalsIgnoreCase(r0)     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto L6e
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L71
            boolean r0 = r4.equalsIgnoreCase(r0)     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto L6e
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L71
            goto L75
        L6e:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L71
            goto L75
        L71:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
        L75:
            if (r1 == 0) goto L86
        L77:
            boolean r0 = r1.equals(r5)
            if (r0 != 0) goto L86
            java.lang.String r0 = r1.toString()
            boolean r0 = r4.equalsIgnoreCase(r0)
            return r0
        L86:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.vmsdk.settings.SettingsManager.getSettingsFromCache(java.lang.String):boolean");
    }

    public void setSettingsWithTime(String str, Integer num, Context context) {
        try {
            Gson gson = new Gson();
            JsonElement jsonElement = (JsonElement) gson.fromJson(str, JsonElement.class);
            if (jsonElement != null) {
                this.mSettingsCache = (HashMap) gson.fromJson((JsonElement) jsonElement.getAsJsonObject(), HashMap.class);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.set1.SettingsManager", "setSettingsWithTime", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (this.mContext == null && context != null) {
            this.mContext = context;
        }
        if (this.mContext == null) {
            return;
        }
        synchronized (this) {
            this.mSettingsTime = num;
            if (this.mSP == null) {
                this.mSP = initCacheSP(this.mContext);
            }
            this.mSP.edit().putString("vmsdk_settings", str).apply();
            this.mSP.edit().putInt("vmsdk_settings_time", this.mSettingsTime.intValue()).apply();
        }
    }
}
