package com.tt.miniapp.suffixmeta;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpEnvVarUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.mmkv.KVUtil;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SuffixMetaStorage {
    public static boolean isOpt() {
        return BdpEnvVarUtils.isSpToFile();
    }

    public static File getFolder() {
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(BdpBaseApp.getApplication()), "bdp/suffix_meta");
    }

    public static String getFileName(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".json");
        return StringBuilderCache.release(sb);
    }

    public static void removeOldVersionFile(Context context, String str) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tma_block_page");
            sb.append(str);
            SharedPreferences sharedPreferences = KVUtil.getSharedPreferences(context, StringBuilderCache.release(sb));
            if (sharedPreferences != null) {
                sharedPreferences.edit().clear().apply();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.suf.suf1", "remolvefi", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("SuffixMetaStorage", th);
        }
    }

    public static String getLocalCache(Context context, String str) {
        if (isOpt()) {
            byte[] bytes = IOUtils.readBytes(new File(getFolder(), getFileName(str)).getAbsolutePath());
            if (bytes == null || bytes.length == 0) {
                return "";
            }
            return new String(bytes);
        }
        SharedPreferences sharedPreferences = KVUtil.getSharedPreferences(context, "appbrand_suffix_meta");
        if (sharedPreferences != null) {
            try {
                return sharedPreferences.getString(str, "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.suf.suf1", "glocca", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("SuffixMetaStorage", e);
            }
        }
        return "";
    }

    public static void saveSuffixMeta(BdpAppContext bdpAppContext, Context context, String str, String str2) {
        if (isOpt()) {
            File folder = getFolder();
            File file = new File(folder, getFileName(str));
            try {
                if (folder.isFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(folder);
                }
                IOUtils.mkdirs(folder);
                IOUtils.writeBytesToFile(file.getAbsolutePath(), str2.getBytes());
                return;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.suf.suf1", "sasufmet1", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("SuffixMetaStorage", "#saveSuffixMeta catch error, file=", file, e);
                SuffixMetaMonitor.saveSuffixMetaFail(bdpAppContext, Log.getStackTraceString(e), str2);
                return;
            }
        }
        try {
            SharedPreferences sharedPreferences = KVUtil.getSharedPreferences(context, "appbrand_suffix_meta");
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(str, str2).apply();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.suf.suf1", "sasufmet1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("SuffixMetaStorage", e2);
            SuffixMetaMonitor.saveSuffixMetaFail(bdpAppContext, Log.getStackTraceString(e2), str2);
        }
    }

    public static void removeProperty(BdpAppContext bdpAppContext, Context context, String str, List<String> list) {
        String str2 = "";
        if (isOpt()) {
            String absolutePath = new File(getFolder(), getFileName(str)).getAbsolutePath();
            byte[] bytes = IOUtils.readBytes(absolutePath);
            if (bytes != null && bytes.length != 0) {
                str2 = new String(bytes);
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            JSONObject jSONObjectSafeToJsonObj = JsonUtils.safeToJsonObj(str2);
            if (jSONObjectSafeToJsonObj.length() == 0) {
                return;
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONObjectSafeToJsonObj.remove(it.next());
            }
            try {
                IOUtils.writeBytesToFile(absolutePath, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSafeToJsonObj).getBytes());
                return;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.suf.suf1", "rempro1", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("SuffixMetaStorage", e);
                SuffixMetaMonitor.removeCachePropertyFail(bdpAppContext, Log.getStackTraceString(e), list);
                return;
            }
        }
        try {
            SharedPreferences sharedPreferences = KVUtil.getSharedPreferences(context, "appbrand_suffix_meta");
            JSONObject jSONObject = new JSONObject(sharedPreferences.getString(str, ""));
            Iterator<String> it2 = list.iterator();
            while (it2.hasNext()) {
                jSONObject.remove(it2.next());
            }
            sharedPreferences.edit().putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.suf.suf1", "rempro1", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("SuffixMetaStorage", e2);
            SuffixMetaMonitor.removeCachePropertyFail(bdpAppContext, Log.getStackTraceString(e2), list);
        }
    }
}
