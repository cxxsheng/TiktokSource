package com.ss.android.ugc.aweme.lancet;

import X.C0HUB;
import X.C709802j7;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class ProcessNameLancet {
    public static volatile String sProcessName;

    public static String getCurProcessNameWithCache() {
        if ((C0HUB.LIZ & 1) == 1) {
            if (!TextUtils.isEmpty(sProcessName)) {
                return sProcessName;
            }
            sProcessName = C709802j7.LIZ();
            return sProcessName;
        }
        return null;
    }

    public static String getProcessNameFromLocal() {
        if (TextUtils.isEmpty(sProcessName)) {
            getCurProcessNameWithCache();
        }
        if (TextUtils.isEmpty(sProcessName)) {
            try {
                Object obj = Reflect.on((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread")).call("currentActivityThread").call("getProcessName").get();
                if (obj != null && (obj instanceof String)) {
                    sProcessName = (String) obj;
                    return sProcessName;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.pro126", "gprnafloc", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return sProcessName;
    }

    public static String getCurProcessName(Context context) {
        if (TextUtils.isEmpty(getProcessNameFromLocal())) {
            sProcessName = (String) Origin.call();
        }
        return sProcessName;
    }

    public static String getCurProcessName_ToolUtils(Context context) {
        if (TextUtils.isEmpty(getProcessNameFromLocal())) {
            sProcessName = (String) Origin.call();
        }
        return sProcessName;
    }

    public static String getCurProcessName_alive(Context context) {
        String curProcessNameWithCache = getCurProcessNameWithCache();
        if (TextUtils.isEmpty(curProcessNameWithCache)) {
            return (String) Origin.call();
        }
        return curProcessNameWithCache;
    }

    public static String getCurProcessName_app(Context context) {
        String curProcessNameWithCache = getCurProcessNameWithCache();
        if (TextUtils.isEmpty(curProcessNameWithCache)) {
            return (String) Origin.call();
        }
        return curProcessNameWithCache;
    }

    public static String getCurProcessName_downloader(Context context) {
        String curProcessNameWithCache = getCurProcessNameWithCache();
        if (TextUtils.isEmpty(curProcessNameWithCache)) {
            return (String) Origin.call();
        }
        return curProcessNameWithCache;
    }

    public static String getCurProcessName_message(Context context) {
        if (TextUtils.isEmpty(getProcessNameFromLocal())) {
            sProcessName = (String) Origin.call();
        }
        return sProcessName;
    }

    public static String getCurProcessName_network(Context context) {
        if (TextUtils.isEmpty(getProcessNameFromLocal())) {
            sProcessName = (String) Origin.call();
        }
        return sProcessName;
    }

    public static String getCurProcessName_sdklib(Context context) {
        String curProcessNameWithCache = getCurProcessNameWithCache();
        if (TextUtils.isEmpty(curProcessNameWithCache)) {
            return (String) Origin.call();
        }
        return curProcessNameWithCache;
    }

    public static String getCurProcessName_token(Context context) {
        String curProcessNameWithCache = getCurProcessNameWithCache();
        if (TextUtils.isEmpty(curProcessNameWithCache)) {
            return (String) Origin.call();
        }
        return curProcessNameWithCache;
    }

    public static String getCurProcessName_ttnet(Context context) {
        String curProcessNameWithCache = getCurProcessNameWithCache();
        if (TextUtils.isEmpty(curProcessNameWithCache)) {
            return (String) Origin.call();
        }
        return curProcessNameWithCache;
    }

    public static String getCurProcessName_wschannel(Context context) {
        if (TextUtils.isEmpty(getProcessNameFromLocal())) {
            sProcessName = (String) Origin.call();
        }
        return sProcessName;
    }

    public static String getCurrentProcessName_hotfix(Context context) {
        String curProcessNameWithCache = getCurProcessNameWithCache();
        if (TextUtils.isEmpty(curProcessNameWithCache)) {
            return (String) Origin.call();
        }
        return curProcessNameWithCache;
    }
}
