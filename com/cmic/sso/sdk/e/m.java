package com.cmic.sso.sdk.e;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class m {
    public static final String a = Build.BRAND;
    public static final String b = Build.MODEL;
    public static final String c;
    public static final boolean d;
    public static final String e;

    /* renamed from: com_cmic_sso_sdk_e_m_-1176045642_android_telephony_TelephonyManager_isDataEnabled, reason: not valid java name */
    public static boolean m679xedcb08e8(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102050, telephonyManager)) {
            return telephonyManager.isDataEnabled();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102050, telephonyManager, objArr)) {
            return telephonyManager.isDataEnabled();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Z");
        extraInfo.setHashTokenValue(-1176045642);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102050, "android/telephony/TelephonyManager", "isDataEnabled", telephonyManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : telephonyManager.isDataEnabled();
    }

    public static int com_cmic_sso_sdk_e_m_1777838217_android_telephony_TelephonyManager_getSimState(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102048, telephonyManager)) {
            return telephonyManager.getSimState();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102048, telephonyManager, objArr)) {
            return telephonyManager.getSimState();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1777838217);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102048, "android/telephony/TelephonyManager", "getSimState", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getSimState();
    }

    public static String a() {
        return a;
    }

    public static String b() {
        return b;
    }

    public static String c() {
        return c;
    }

    public static boolean d() {
        return d;
    }

    public static boolean e() {
        String str = e;
        c.a(Constants.PHONE_BRAND, str);
        return "HUAWEI".equalsIgnoreCase(str);
    }

    static {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android");
        sb.append(Build.VERSION.RELEASE);
        c = StringBuilderCache.release(sb);
        if (Build.VERSION.SDK_INT <= 28) {
            z = true;
        } else {
            z = false;
        }
        d = z;
        e = Build.MANUFACTURER;
    }

    public static boolean a(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null || 1 != com_cmic_sso_sdk_e_m_1777838217_android_telephony_TelephonyManager_getSimState(telephonyManager)) {
            return true;
        }
        return false;
    }

    public static boolean a(ConnectivityManager connectivityManager, Context context, com.cmic.sso.sdk.a aVar) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            boolean zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, connectivityManager, new Object[0])).booleanValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data is on ---------");
            sb.append(zBooleanValue);
            c.b("TelephonyUtils", StringBuilderCache.release(sb));
            if (Build.VERSION.SDK_INT >= 26) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null && g.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
                    if (m679xedcb08e8(telephonyManager.createForSubscriptionId(SubscriptionManager.getDefaultSubscriptionId()))) {
                        aVar.a("networkTypeByAPI", ProfileManager.VERSION);
                        return zBooleanValue;
                    }
                    aVar.a("networkTypeByAPI", "0");
                    return zBooleanValue;
                }
            } else {
                aVar.a("networkTypeByAPI", GeckoXAdapter.INVALID_BUCKET_ID);
            }
            return zBooleanValue;
        } catch (Exception unused) {
            c.a("TelephonyUtils", "isMobileEnabled ----反射出错-----");
            return false;
        }
    }

    public static int a(Context context, boolean z, com.cmic.sso.sdk.a aVar) {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        try {
            connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        } catch (Exception e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (connectivityManager == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
            return 0;
        }
        int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
        if (type == 1) {
            c.b("TelephonyUtils", "WIFI");
            boolean zA = g.a(context, "android.permission.CHANGE_NETWORK_STATE");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CHANGE_NETWORK_STATE=");
            sb.append(zA);
            c.a("TelephonyUtils", StringBuilderCache.release(sb));
            if (zA && z && a(connectivityManager, context, aVar)) {
                c.b("TelephonyUtils", "流量数据 WIFI 同开");
                return 3;
            }
            return 2;
        }
        if (type == 0) {
            c.b("TelephonyUtils", "流量");
            return 1;
        }
        return 0;
    }
}
