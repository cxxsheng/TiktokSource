package com.xiaomi.exif;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;

/* loaded from: classes.dex */
public abstract class m {
    public static final Class a;

    public static String a(String str, String str2) {
        try {
            Class cls = a;
            if (cls != null) {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), null, new Object[]{str, str2});
            }
            return null;
        } catch (Exception unused) {
            return str2;
        }
    }

    static {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
        } catch (ClassNotFoundException unused) {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        }
        a = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
    }
}
