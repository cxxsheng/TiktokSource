package com.ta.utdid2.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.util.Random;

/* loaded from: classes3.dex */
public class c {
    public static String j() {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]), null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String i() {
        String str = e.get("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(str)) {
            str = e.get("ro.sys.aliyun.clouduuid", "");
        }
        if (TextUtils.isEmpty(str)) {
            return j();
        }
        return str;
    }

    public static String h() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        int iNextInt = new Random().nextInt();
        int iNextInt2 = new Random().nextInt();
        byte[] bytes = b.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = b.getBytes(iNanoTime);
        byte[] bytes3 = b.getBytes(iNextInt);
        byte[] bytes4 = b.getBytes(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, 4);
        System.arraycopy(bytes2, 0, bArr, 4, 4);
        System.arraycopy(bytes3, 0, bArr, 8, 4);
        System.arraycopy(bytes4, 0, bArr, 12, 4);
        return a.encodeToString(bArr, 2);
    }

    public static String d(Context context) {
        String strE = null;
        if (d.b(null)) {
            strE = i();
        }
        if (d.b(strE)) {
            strE = e(context);
        }
        if (d.b(strE)) {
            return h();
        }
        return strE;
    }

    public static String e(Context context) {
        try {
            String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getContentResolver(), "android_id");
            try {
                if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString) || strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.equalsIgnoreCase("a5f5faddde9e9f02") || strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.equalsIgnoreCase("8e17f7422b35fbea") || strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.equalsIgnoreCase("ece1e988e8bf71f2") || strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.equalsIgnoreCase("9e3ecdf2be3b9a69")) {
                    return "";
                }
                if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString.equalsIgnoreCase("0000000000000000")) {
                    return "";
                }
                return strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
            } catch (Throwable unused) {
                return strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }
}
