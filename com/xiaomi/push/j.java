package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes3.dex */
public class j {
    public static volatile int a = 0;

    /* renamed from: a, reason: collision with other field name */
    public static Map<String, m> f941a = null;
    public static int b = -1;

    public static int a() {
        if (a == 0) {
            try {
                int i = 1;
                if (TextUtils.isEmpty(m1700a("ro.miui.ui.version.code")) && TextUtils.isEmpty(m1700a("ro.miui.ui.version.name"))) {
                    i = 2;
                }
                a = i;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a("get isMIUI failed", th);
                a = 0;
            }
            com.xiaomi.channel.commonutils.logger.b.b("isMIUI's value is: " + a);
        }
        return a;
    }

    public static String a(Intent intent) {
        if (intent == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(intent.toString());
        sb.append(" ");
        sb.append(a(intent.getExtras()));
        return StringBuilderCache.release(sb);
    }

    public static String c() {
        return m1700a("ro.miui.ui.version.name");
    }

    public static String d() {
        return m1700a("ro.build.characteristics");
    }

    public static String e() {
        return m1700a("ro.product.manufacturer");
    }

    /* renamed from: e, reason: collision with other method in class */
    public static boolean m1709e() {
        String strA = "";
        try {
            strA = p.a("ro.miui.ui.version.code", "");
        } catch (Exception unused) {
        }
        return !TextUtils.isEmpty(strA);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1702a() {
        if (a() == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m1706b() {
        if (a() == 2) {
            return true;
        }
        return false;
    }

    /* renamed from: c, reason: collision with other method in class */
    public static boolean m1707c() {
        if (b < 0) {
            b = !m1709e() ? 1 : 0;
        }
        if (b > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: d, reason: collision with other method in class */
    public static boolean m1708d() {
        return !m.China.name().equalsIgnoreCase(a(b()).name());
    }

    public static String b() {
        String strA = p.a("ro.miui.region", "");
        if (TextUtils.isEmpty(strA)) {
            strA = p.a("persist.sys.oppo.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = p.a("ro.oppo.regionmark", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = p.a("ro.vendor.oplus.regionmark", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = p.a("ro.hw.country", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = p.a("ro.csc.countryiso_code", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = m1705b(p.a("ro.product.country.region", ""));
        }
        if (TextUtils.isEmpty(strA)) {
            strA = p.a("gsm.vivo.countrycode", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = p.a("persist.sys.oem.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = p.a("ro.product.locale.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = p.a("persist.sys.country", "");
        }
        if (!TextUtils.isEmpty(strA)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get region from system, region = ");
            sb.append(strA);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        }
        if (TextUtils.isEmpty(strA)) {
            String country = Locale.getDefault().getCountry();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("locale.default.country = ");
            sb2.append(country);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
            return country;
        }
        return strA;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1701a() {
        if (f941a != null) {
            return;
        }
        HashMap map = new HashMap();
        f941a = map;
        map.put("CN", m.China);
        Map<String, m> map2 = f941a;
        m mVar = m.Europe;
        map2.put("FI", mVar);
        f941a.put("SE", mVar);
        f941a.put("NO", mVar);
        f941a.put("FO", mVar);
        f941a.put("EE", mVar);
        f941a.put("LV", mVar);
        f941a.put("LT", mVar);
        f941a.put("BY", mVar);
        f941a.put("MD", mVar);
        f941a.put("UA", mVar);
        f941a.put("PL", mVar);
        f941a.put("CZ", mVar);
        f941a.put("SK", mVar);
        f941a.put("HU", mVar);
        f941a.put("DE", mVar);
        f941a.put("AT", mVar);
        f941a.put("CH", mVar);
        f941a.put("LI", mVar);
        f941a.put("GB", mVar);
        f941a.put("IE", mVar);
        f941a.put("NL", mVar);
        f941a.put("BE", mVar);
        f941a.put("LU", mVar);
        f941a.put("FR", mVar);
        f941a.put("RO", mVar);
        f941a.put("BG", mVar);
        f941a.put("RS", mVar);
        f941a.put("MK", mVar);
        f941a.put("AL", mVar);
        f941a.put("GR", mVar);
        f941a.put("SI", mVar);
        f941a.put("HR", mVar);
        f941a.put("IT", mVar);
        f941a.put("SM", mVar);
        f941a.put("MT", mVar);
        f941a.put("ES", mVar);
        f941a.put("PT", mVar);
        f941a.put("AD", mVar);
        f941a.put("CY", mVar);
        f941a.put("DK", mVar);
        f941a.put("IS", mVar);
        f941a.put("UK", mVar);
        f941a.put("EL", mVar);
        f941a.put("RU", m.Russia);
        f941a.put("IN", m.India);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m1699a() {
        int iA = q.a();
        if (m1702a() && iA > 0) {
            if (iA < 2) {
                return "alpha";
            }
            if (iA < 3) {
                return "development";
            }
            return "stable";
        }
        return "";
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1704a(String str) {
        return "com.xiaomi.xmsf".equals(str);
    }

    public static m a(String str) {
        m mVarB = b(str);
        if (mVarB == null) {
            return m.Global;
        }
        return mVarB;
    }

    public static m b(String str) {
        m1701a();
        return f941a.get(str.toUpperCase());
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1703a(Context context) {
        if (context != null && m1704a(context.getPackageName())) {
            return true;
        }
        return false;
    }

    /* renamed from: b, reason: collision with other method in class */
    public static String m1705b(String str) {
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            if (strArrSplit.length > 0) {
                return strArrSplit[0];
            }
            return str;
        }
        return str;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m1700a(String str) {
        try {
            try {
                return (String) av.a("android.os.SystemProperties", FetchV3Method.METHOD_GET, str, "");
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fail to get property. ");
                sb.append(e);
                com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int b(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.xiaomi.xmsf", 0).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String a(Bundle bundle) {
        StringBuilder sb = new StringBuilder("Bundle[");
        if (bundle == null) {
            sb.append("null");
        } else {
            boolean z = true;
            for (String str : bundle.keySet()) {
                if (!z) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append('=');
                Object obj = bundle.get(str);
                if (obj instanceof int[]) {
                    sb.append(Arrays.toString((int[]) obj));
                } else if (obj instanceof byte[]) {
                    sb.append(Arrays.toString((byte[]) obj));
                } else if (obj instanceof boolean[]) {
                    sb.append(Arrays.toString((boolean[]) obj));
                } else if (obj instanceof short[]) {
                    sb.append(Arrays.toString((short[]) obj));
                } else if (obj instanceof long[]) {
                    sb.append(Arrays.toString((long[]) obj));
                } else if (obj instanceof float[]) {
                    sb.append(Arrays.toString((float[]) obj));
                } else if (obj instanceof double[]) {
                    sb.append(Arrays.toString((double[]) obj));
                } else if (obj instanceof String[]) {
                    sb.append(Arrays.toString((Object[]) obj));
                } else if (obj instanceof CharSequence[]) {
                    sb.append(Arrays.toString((CharSequence[]) obj));
                } else if (obj instanceof Parcelable[]) {
                    sb.append(Arrays.toString((Parcelable[]) obj));
                } else if (obj instanceof Bundle) {
                    sb.append(a((Bundle) obj));
                } else {
                    sb.append(obj);
                }
                z = false;
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static int a(Context context) {
        String strM1700a = m1700a("ro.miui.ui.version.code");
        if (!TextUtils.isEmpty(strM1700a) && TextUtils.isDigitsOnly(strM1700a)) {
            return Integer.parseInt(strM1700a);
        }
        return 0;
    }
}
