package com.cmic.sso.sdk.a;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.cmic.sso.sdk.e.k;

/* loaded from: classes41.dex */
public class d {
    public static boolean a() {
        if (System.currentTimeMillis() >= k.a("sso_config_xf", "client_valid", 0L)) {
            return true;
        }
        return false;
    }

    public static int a(int i) {
        return k.a("sso_config_xf", "maxFailedLogTimes", i);
    }

    public static int b(int i) {
        return k.a("sso_config_xf", "pauseTime", i);
    }

    public static String b(String str) {
        String strA = k.a("sso_config_xf", "https_get_phone_scrip_host", (String) null);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        return str;
    }

    public static String c(String str) {
        String strA = k.a("sso_config_xf", "logHost", "");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        return str;
    }

    public static boolean d(boolean z) {
        String str;
        if (z) {
            str = "CU";
        } else {
            str = "";
        }
        return k.a("sso_config_xf", "CLOSE_FRIEND_WAPKS", str).contains("CU");
    }

    public static boolean e(boolean z) {
        String str;
        if (z) {
            str = "CT";
        } else {
            str = "";
        }
        return k.a("sso_config_xf", "CLOSE_FRIEND_WAPKS", str).contains("CT");
    }

    public static boolean f(boolean z) {
        String str;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        return ProfileManager.VERSION.equals(k.a("sso_config_xf", "CLOSE_LOGS_VERSION", str));
    }

    public static String a(String str) {
        String strA = k.a("sso_config_xf", "config_host", (String) null);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        return str;
    }

    public static boolean b(boolean z) {
        String str;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        return ProfileManager.VERSION.equals(k.a("sso_config_xf", "CLOSE_IPV6_LIST", str));
    }

    public static boolean c(boolean z) {
        String str;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        if (!ProfileManager.VERSION.equals(k.a("sso_config_xf", "CLOSE_M008_APPID_LIST", str)) && !ProfileManager.VERSION.equals(k.a("sso_config_xf", "CLOSE_M008_SDKVERSION_LIST", str))) {
            return false;
        }
        return true;
    }

    public static boolean a(boolean z) {
        String str;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        return ProfileManager.VERSION.equals(k.a("sso_config_xf", "CLOSE_IPV4_LIST", str));
    }
}
