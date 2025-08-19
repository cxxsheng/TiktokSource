package com.tt.miniapphost.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpEnsureService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.mmkv.KVUtil;
import java.io.File;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class StorageUtil {
    public static SharedPreferences getOldPlatformSeesionSp(Context context) {
        return KVUtil.getSharedPreferences(context, "TmaSession");
    }

    public static SharedPreferences getPlatformSessionSp(Context context) {
        return KVUtil.getSharedPreferences(context, "TmaExpansionSession");
    }

    public static SharedPreferences getSidSp(Context context) {
        return KVUtil.getSharedPreferences(context, "MiniAppSid");
    }

    public static File getExternalCacheDir(Context context) {
        String strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2 == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2 != null) {
            return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2;
        }
        try {
            strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.uti.StorageUtil", "gext2cadir", "java/lang/Exception", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = "";
        }
        BdpLogger.logOrThrow("StorageUtil", "getExternalCacheDir is null externalStorageState:", strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState);
        BdpEnsureService bdpEnsureService = (BdpEnsureService) BdpManager.getInst().getService(BdpEnsureService.class);
        if (bdpEnsureService != null) {
            HashMap map = new HashMap();
            map.put("dirType", "cacheDir");
            map.put("externalStorageState", strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState);
            bdpEnsureService.ensureNotReachHere(new Throwable(), "StorageUtil_getExternalDirException", map);
        }
        try {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = new File(new File(new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.min1.uti.StorageUtil", "gext2cadir", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("StorageUtil", "Environment.getExternalStorageDirectory exception", e2);
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.exists()) {
            BdpLogger.i("StorageUtil", "fallback get external cache dir result", Boolean.valueOf(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.mkdirs()));
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
    }

    public static File getExternalFilesDir(Context context) {
        String strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2 == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2 != null) {
            return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2;
        }
        try {
            strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.uti.StorageUtil", "getExternalFilesDir", "java/lang/Exception", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = "";
        }
        BdpLogger.logOrThrow("StorageUtil", "getExternalFilesDir is null externalStorageState:", strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState);
        BdpEnsureService bdpEnsureService = (BdpEnsureService) BdpManager.getInst().getService(BdpEnsureService.class);
        if (bdpEnsureService != null) {
            HashMap map = new HashMap();
            map.put("dirType", "filesDir");
            map.put("externalStorageState", strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState);
            bdpEnsureService.ensureNotReachHere(new Throwable(), "StorageUtil_getExternalDirException", map);
        }
        try {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = new File(new File(new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "files");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.min1.uti.StorageUtil", "getExternalFilesDir", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("StorageUtil", "Environment.getExternalStorageDirectory exception", e2);
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
            BdpLogger.i("StorageUtil", "fallback get external files dir result", Boolean.valueOf(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs()));
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
    }

    public static String getSidJson(Context context, String str) {
        String string = getSidSp(context).getString(str, "{}");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId:");
            sb.append(str);
            sb.append(", sidJson:");
            sb.append(string);
            BdpLogger.d("StorageUtil", StringBuilderCache.release(sb));
        }
        return string;
    }

    public static long getSessionExpiredTimeByAppid(Context context, String str) {
        long jOptLong;
        BdpLogger.i("StorageUtil", "getSessionExpiredTimeByAppid appId: ", str);
        String string = KVUtil.getSharedPreferences(context, "TmaExpansionSession").getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            BdpLogger.i("StorageUtil", "getSessionExpiredTimeByAppid finish Session");
            try {
                jOptLong = new JSONObject(string).optLong("expiredTime");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.uti.StorageUtil", "getSessionExpiredTimeByAppid", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("StorageUtil", e);
            }
        } else {
            jOptLong = -1;
        }
        BdpLogger.i("StorageUtil", "getSessionExpiredTime expiredTime: ", Long.valueOf(jOptLong));
        return jOptLong;
    }

    public static String getSessionByAppid(Context context, String str) throws JSONException {
        BdpLogger.i("StorageUtil", "getSessionByAppid appId:", str);
        String string = KVUtil.getSharedPreferences(context, "TmaExpansionSession").getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            BdpLogger.i("StorageUtil", "getSessionByAppid finish Session");
            try {
                return new JSONObject(string).optString("session");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.uti.StorageUtil", "getSessionByAppid", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("StorageUtil", e);
            }
        }
        BdpLogger.i("StorageUtil", "getSessionByAppid getDataFrom Sessions");
        String string2 = KVUtil.getSharedPreferences(context, "TmaSession").getString(str, "");
        if (!TextUtils.isEmpty(string2)) {
            BdpLogger.i("StorageUtil", "getSessionByAppid saveSession begin");
            saveSession(context, str, string2, -1L);
            BdpLogger.i("StorageUtil", "getSessionByAppid saveSession end");
            return string2;
        }
        BdpLogger.i("StorageUtil", "getSessionByAppid finish session:", string2);
        return string2;
    }

    public static void saveSidJson(Context context, String str, String str2) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId:");
            sb.append(str);
            sb.append(", sidJson:");
            BdpLogger.d("StorageUtil", StringBuilderCache.release(sb), str2);
        }
        getSidSp(context).edit().putString(str, str2).apply();
    }

    public static void saveSession(Context context, String str, String str2, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("session", str2);
            jSONObject.put("expiredTime", j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.uti.StorageUtil", "saveSession", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("StorageUtil", e);
        }
        KVUtil.getSharedPreferences(context, "TmaExpansionSession").edit().putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).commit();
    }
}
