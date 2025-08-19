package com.cmic.sso.sdk.e;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class j {
    public static j b;
    public final Context a;

    /* renamed from: com_cmic_sso_sdk_e_j_-311333796_android_telephony_TelephonyManager_getSimOperator, reason: not valid java name */
    public static String m678x9dce95c1(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102021, telephonyManager)) {
            return telephonyManager.getSimOperator();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102021, telephonyManager, objArr)) {
            return telephonyManager.getSimOperator();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-311333796);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102021, "android/telephony/TelephonyManager", "getSimOperator", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getSimOperator();
    }

    public static j a() {
        return b;
    }

    public String b() {
        try {
            int iA = com.cmic.sso.sdk.b.a.a().b().a();
            if (iA >= 0) {
                return Integer.toString(iA);
            }
            return "";
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public String c() {
        TelephonyManager telephonyManager = (TelephonyManager) this.a.getSystemService("phone");
        if (telephonyManager != null) {
            String strM678x9dce95c1 = m678x9dce95c1(telephonyManager);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SysOperator= ");
            sb.append(strM678x9dce95c1);
            c.b("SIMUtils", StringBuilderCache.release(sb));
            return strM678x9dce95c1;
        }
        return "";
    }

    public j(Context context) {
        this.a = context;
    }

    public static void a(Context context) {
        b = new j(context);
    }

    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = c();
        }
        return b(str);
    }

    private String b(String str) {
        str.getClass();
        switch (str) {
            case "46000":
            case "46002":
            case "46004":
            case "46007":
                c.a("SIMUtils", "中国移动");
                return ProfileManager.VERSION;
            case "46001":
            case "46006":
            case "46009":
                c.a("SIMUtils", "中国联通");
                return "2";
            case "46003":
            case "46005":
            case "46011":
                c.a("SIMUtils", "中国电信");
                return "3";
            default:
                return "0";
        }
    }
}
