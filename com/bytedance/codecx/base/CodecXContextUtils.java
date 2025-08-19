package com.bytedance.codecx.base;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import dalvik.system.BaseDexClassLoader;

/* loaded from: classes3.dex */
public class CodecXContextUtils {
    public static Context applicationContext;

    public static Context getApplicationContext() {
        return applicationContext;
    }

    public static String getAppPath() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, "").toString();
    }

    public static void initialize(Context context) {
        if (context != null) {
            applicationContext = context;
            return;
        }
        throw new IllegalArgumentException("Application context cannot be null for CodecXContextUtils.initialize.");
    }

    public static String getAppLibPath(String str) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String strFindLibrary = ((BaseDexClassLoader) applicationContext.getClassLoader()).findLibrary(str);
            if (strFindLibrary == null) {
                return "";
            }
            return strFindLibrary;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.ba.CodecXContextUtils", "getAppLibPath", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("realx Utils", O.C("getAppLibPath Exception : ", e.getMessage()));
            throw e;
        }
    }
}
