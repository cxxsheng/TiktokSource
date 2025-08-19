package com.bytedance.common.utility.android;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class ManifestData {
    public static Object get(Context context, String str) {
        return readKey(context, str);
    }

    public static Boolean getBoolean(Context context, String str) {
        Object key = readKey(context, str);
        if (key == null) {
            return null;
        }
        return (Boolean) key;
    }

    public static int getInt(Context context, String str) {
        Object key = readKey(context, str);
        if (key == null) {
            return -1;
        }
        return ((Integer) key).intValue();
    }

    public static String getString(Context context, String str) {
        Object key = readKey(context, str);
        if (key == null) {
            return null;
        }
        return (String) key;
    }

    public static Object readKey(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128).metaData.get(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.a.ManifestData", "reak", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
