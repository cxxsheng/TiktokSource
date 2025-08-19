package com.bytedance.news.common.settings.api.exposed;

import X.C154X;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.settings.api.DebugTeller;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ExposedManager {
    public static volatile long initSystemTime = -1;
    public static volatile boolean isReportSettingsStack = false;
    public static C154X mIconfig = null;
    public static volatile DebugTeller sDebugTeller = null;
    public static volatile ExposedManager sInstance = null;
    public static ConcurrentHashMap sReprotedKeys = new ConcurrentHashMap();
    public static ConcurrentHashMap sUsedKeys = new ConcurrentHashMap();
    public static volatile long settingsUsingTime = -1;
    public static volatile boolean useOneSpForAppSettings;
    public volatile boolean isSetUpdateVersionCode;
    public SharedPreferences.Editor mExposedEditor;
    public SharedPreferences mExposedSp;
    public SharedPreferences.Editor mLocalClientVidInfoEditor;
    public SharedPreferences mLocalClientVidInfoSp;
    public JSONObject mVidInfo;
    public SharedPreferences mVidInfoSp;

    public static boolean isReportSettingsStack() {
        return false;
    }

    public static ConcurrentHashMap<String, Long> getUsedKeys() {
        return sUsedKeys;
    }

    public static boolean isUseOneSpForAppSettingsStatic() {
        return useOneSpForAppSettings;
    }

    public boolean isUseOneSpForAppSettings() {
        return useOneSpForAppSettings;
    }

    public static long getSettingsUsingTime() {
        if (initSystemTime < 0) {
            initSystemTime = System.currentTimeMillis();
        }
        settingsUsingTime = System.currentTimeMillis() - initSystemTime;
        return settingsUsingTime;
    }

    public String getExposedVids() {
        StringBuilder sb;
        if (this.mVidInfo != null) {
            sb = new StringBuilder();
            try {
                for (Object obj : this.mExposedSp.getAll().values()) {
                    if (sb.length() > 0) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb.append(obj);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.news.com.set1.api.exposed.ExposedManager", "getExposedVids", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            sb = null;
        }
        if (this.mLocalClientVidInfoSp != null) {
            if (sb == null) {
                sb = new StringBuilder();
            }
            try {
                for (Map.Entry<String, ?> entry : this.mLocalClientVidInfoSp.getAll().entrySet()) {
                    if (!TextUtils.equals(entry.getKey(), "key_update_version_code")) {
                        Object value = entry.getValue();
                        if (sb.length() > 0) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb.append(value);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.news.com.set1.api.exposed.ExposedManager", "getExposedVids", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        if (sb == null) {
            return null;
        }
        return sb.toString();
    }

    public static void setIconfig(C154X c154x) {
        mIconfig = c154x;
    }

    public static void setInitSystemTime(long j) {
        initSystemTime = j;
    }

    public static void setReportSettingsStack(boolean z) {
        isReportSettingsStack = z;
    }

    public static void setUseOneSpForAppSettingsStatic(boolean z) {
        useOneSpForAppSettings = z;
    }

    public static void setDebugTeller(DebugTeller debugTeller) {
        if (sDebugTeller == null) {
            sDebugTeller = debugTeller;
        }
    }

    public static ExposedManager getInstance(Context context) {
        if (sInstance == null) {
            synchronized (ExposedManager.class) {
                if (sInstance == null) {
                    sInstance = new ExposedManager(context);
                }
            }
        }
        return sInstance;
    }

    public static boolean needsReporting(String str) {
        if (isReportSettingsStack && !sReprotedKeys.containsKey(str)) {
            sReprotedKeys.put(str, "");
            return true;
        }
        return false;
    }

    public void markLocalClientExposed(String str) {
        if (!TextUtils.isEmpty(str) && this.mLocalClientVidInfoSp != null) {
            synchronized (this) {
                SharedPreferences sharedPreferences = this.mLocalClientVidInfoSp;
                if (sharedPreferences != null && !sharedPreferences.contains(str)) {
                    this.mLocalClientVidInfoSp.edit().putString(str, str).apply();
                }
            }
        }
    }

    public ExposedManager(Context context) {
        this.mVidInfoSp = KevaSpAopHook.getSharedPreferences(context, "__ab_vid_info.sp", 0);
        this.mExposedSp = KevaSpAopHook.getSharedPreferences(context, "__ab_exposed_info.sp", 0);
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "__ab_local_exposed_info.sp", 0);
        this.mLocalClientVidInfoSp = sharedPreferences;
        this.mLocalClientVidInfoEditor = sharedPreferences.edit();
        this.mExposedEditor = this.mExposedSp.edit();
        String string = this.mVidInfoSp.getString("key_vid_info", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                this.mVidInfo = new JSONObject(string);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.news.com.set1.api.exposed.ExposedManager", "<i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void setUpdateVersionCode(String str) {
        if (this.isSetUpdateVersionCode) {
            return;
        }
        this.isSetUpdateVersionCode = true;
        SharedPreferences sharedPreferences = this.mLocalClientVidInfoSp;
        if (sharedPreferences != null && this.mLocalClientVidInfoEditor != null) {
            String string = sharedPreferences.getString("key_update_version_code", "");
            if (TextUtils.isEmpty(string)) {
                if (TextUtils.isEmpty(str)) {
                    this.mLocalClientVidInfoEditor.putString("key_update_version_code", "").apply();
                    return;
                } else {
                    this.mLocalClientVidInfoEditor.putString("key_update_version_code", str).apply();
                    return;
                }
            }
            if (TextUtils.equals(string, str)) {
                return;
            }
            this.mLocalClientVidInfoEditor.clear().apply();
        }
    }

    public synchronized void updateVidInfo(JSONObject jSONObject) {
        this.mVidInfo = jSONObject;
        this.mVidInfoSp.edit().putString("key_vid_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
        for (String str : this.mExposedSp.getAll().keySet()) {
            if (!this.mVidInfo.has(str)) {
                this.mExposedEditor.remove(str);
            } else {
                try {
                    if (this.mVidInfo.optLong(str) != Long.parseLong(this.mExposedSp.getString(str, "0"))) {
                        this.mExposedEditor.remove(str);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.news.com.set1.api.exposed.ExposedManager", "updateVidInfo", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        this.mExposedEditor.apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[Catch: all -> 0x007d, DONT_GENERATE, TryCatch #1 {, blocks: (B:12:0x0029, B:14:0x002d, B:16:0x0037, B:18:0x003f, B:21:0x004e, B:23:0x005e, B:25:0x006d, B:19:0x004c), top: B:33:0x0029, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void markExposed(java.lang.String r6) {
        /*
            r5 = this;
            long r2 = java.lang.System.currentTimeMillis()
            java.util.concurrent.ConcurrentHashMap r1 = com.bytedance.news.common.settings.api.exposed.ExposedManager.sUsedKeys
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r1.put(r6, r0)
            com.bytedance.news.common.settings.api.DebugTeller r0 = com.bytedance.news.common.settings.api.exposed.ExposedManager.sDebugTeller
            if (r0 == 0) goto L24
            com.bytedance.news.common.settings.api.DebugTeller r0 = com.bytedance.news.common.settings.api.exposed.ExposedManager.sDebugTeller
            java.lang.Boolean r0 = r0.isDebug()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L24
            X.154X r0 = com.bytedance.news.common.settings.api.exposed.ExposedManager.mIconfig
            if (r0 == 0) goto L24
            r0.getSettingsReportingService()
        L24:
            org.json.JSONObject r0 = r5.mVidInfo
            if (r0 == 0) goto L80
            monitor-enter(r5)
            org.json.JSONObject r0 = r5.mVidInfo     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L4c
            long r3 = r0.optLong(r6)     // Catch: java.lang.Throwable -> L7d
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L4c
            android.content.SharedPreferences r0 = r5.mExposedSp     // Catch: java.lang.Throwable -> L7d
            boolean r0 = r0.contains(r6)     // Catch: java.lang.Throwable -> L7d
            if (r0 != 0) goto L4e
            android.content.SharedPreferences$Editor r1 = r5.mExposedEditor     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L7d
            android.content.SharedPreferences$Editor r0 = r1.putString(r6, r0)     // Catch: java.lang.Throwable -> L7d
            r0.apply()     // Catch: java.lang.Throwable -> L7d
        L4c:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7d
            goto L7c
        L4e:
            android.content.SharedPreferences r1 = r5.mExposedSp     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> L7d
            java.lang.String r0 = "0"
            java.lang.String r0 = r1.getString(r6, r0)     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> L7d
            long r1 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> L7d
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L4c
            android.content.SharedPreferences$Editor r1 = r5.mExposedEditor     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> L7d
            java.lang.String r0 = java.lang.String.valueOf(r3)     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> L7d
            android.content.SharedPreferences$Editor r0 = r1.putString(r6, r0)     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> L7d
            r0.apply()     // Catch: java.lang.Exception -> L6c java.lang.Throwable -> L7d
            goto L4c
        L6c:
            r4 = move-exception
            java.lang.String r3 = "c.b.news.com.set1.api.exposed.ExposedManager"
            java.lang.String r2 = "markExposed"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L7d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L7d
            goto L4c
        L7c:
            return
        L7d:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7d
            throw r0
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.news.common.settings.api.exposed.ExposedManager.markExposed(java.lang.String):void");
    }
}
