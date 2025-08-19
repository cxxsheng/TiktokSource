package com.unionpay.utils;

import X.C0HK9;
import X.C460420Hun;
import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.security.MessageDigest;

/* loaded from: classes3.dex */
public class UPUtils {
    public static String LIZIZ(String str) {
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.reset();
            messageDigest.update(bytes);
            return C0HK9.LIZ(messageDigest.digest());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String LIZJ(byte[] bArr) {
        if (bArr != null) {
            try {
                return new String(bArr, "utf-8");
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    public static String LJ(int i, String str) {
        try {
            return LIZJ(forWap(i, str));
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static native synchronized byte[] forCallingAppUrl(int i, boolean z);

    public static native synchronized byte[] forConfig(int i, String str);

    public static native synchronized byte[] forDirectAppsUrl(int i, boolean z);

    public static native synchronized byte[] forScanUrl(int i, boolean z);

    public static native synchronized byte[] forUrl(int i, boolean z);

    public static native synchronized byte[] forWap(int i, String str);

    public static native synchronized String getIssuer(int i);

    public static native synchronized String getSubject(int i);

    public static native synchronized String getTalkingDataIdForAssist(int i);

    public static String LIZ(Context context, String str) {
        String strTrim;
        if (context != null) {
            String string = KevaSpAopHook.getSharedPreferences(context, "UnionPayPluginEx.pref", 0).getString(str, "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("00000000");
            sb.append("23456789abcdef12123456786789abcd");
            try {
                strTrim = new String(C460420Hun.LIZ(0, C0HK9.LIZIZ(StringBuilderCache.release(sb).substring(0, 32)), C0HK9.LIZIZ(string)), "utf-8").trim();
            } catch (Throwable unused) {
                strTrim = "";
            }
            if (strTrim == null || !strTrim.endsWith("00000000")) {
                return "";
            }
            return strTrim.substring(0, strTrim.length() - 8);
        }
        return null;
    }

    public static void LIZLLL(Context context, String str, String str2) {
        String strLIZ;
        String str3 = "";
        if (context != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("00000000");
            sb.append("23456789abcdef12123456786789abcd");
            String strSubstring = StringBuilderCache.release(sb).substring(0, 32);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("00000000");
            try {
                strLIZ = C0HK9.LIZ(C460420Hun.LIZ(1, C0HK9.LIZIZ(strSubstring), StringBuilderCache.release(sb2).getBytes("utf-8")));
            } catch (Throwable unused) {
                strLIZ = "";
            }
            if (strLIZ != null) {
                str3 = strLIZ;
            }
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "UnionPayPluginEx.pref", 0).edit();
            editorEdit.putString(str2, str3);
            editorEdit.commit();
        }
    }
}
