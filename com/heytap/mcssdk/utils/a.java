package com.heytap.mcssdk.utils;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;

/* loaded from: classes.dex */
public class a {
    public static String a(String str) {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class), null, new Object[]{str});
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a() {
        return "file".equals(a("ro.crypto.type"));
    }
}
