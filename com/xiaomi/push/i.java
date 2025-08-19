package com.xiaomi.push;

import O.O;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.PowerManager;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class i {
    public static String a = null;

    /* renamed from: a, reason: collision with other field name */
    public static final Set<String> f934a;

    /* renamed from: a, reason: collision with other field name */
    public static boolean f935a = false;
    public static String b = null;
    public static String c = "";
    public static String d;
    public static String e;
    public static final String f = String.valueOf((char) 2);

    /* renamed from: a, reason: collision with other field name */
    public static final String[] f936a = {"--", "a-", "u-", "v-", "o-", "g-", "d-"};

    public static double a(double d2) {
        int i = 1;
        while (true) {
            double d3 = i;
            if (d3 >= d2) {
                return d3;
            }
            i <<= 1;
        }
    }

    public static String a(Context context) {
        return null;
    }

    public static String b(Context context) {
        String strLJI = ToolUtils.LJI(context);
        b = strLJI;
        return strLJI;
    }

    public static String c(Context context) {
        return null;
    }

    /* renamed from: com_xiaomi_push_i_-1992896773_android_os_StatFs_getBlockCountLong, reason: not valid java name */
    public static long m1689xfbc33079(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104015, statFs)) {
            return statFs.getBlockCountLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104015, statFs, objArr)) {
            return statFs.getBlockCountLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-1992896773);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long blockCountLong = statFs.getBlockCountLong();
        heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, Long.valueOf(blockCountLong), extraInfo, true);
        return blockCountLong;
    }

    public static String com_xiaomi_push_i_593937904_android_telephony_TelephonyManager_getSimOperatorName(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102147, telephonyManager)) {
            return telephonyManager.getSimOperatorName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102147, telephonyManager, objArr)) {
            return telephonyManager.getSimOperatorName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(593937904);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102147, "android/telephony/TelephonyManager", "getSimOperatorName", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102147, "android/telephony/TelephonyManager", "getSimOperatorName", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String simOperatorName = telephonyManager.getSimOperatorName();
        heliosApiHook.postInvoke(102147, "android/telephony/TelephonyManager", "getSimOperatorName", telephonyManager, objArr, simOperatorName, extraInfo, true);
        return simOperatorName;
    }

    public static String d(Context context) {
        return null;
    }

    public static String e(Context context) {
        return null;
    }

    public static String f(Context context) {
        return "";
    }

    public static String j(Context context) {
        return "";
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m1690a() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a(b()));
        sb.append("GB");
        return StringBuilderCache.release(sb);
    }

    public static long a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return statFs.getBlockSizeLong() * m1689xfbc33079(statFs);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1693a(Context context) {
        Intent intentA = l.a(context, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), (String) null, (Handler) null);
        if (intentA == null) {
            return false;
        }
        int intExtra = intentA.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    public static void a(Context context, String str) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "device_info", 0);
        if (TextUtils.isEmpty(sharedPreferences.getString("default_id", null))) {
            sharedPreferences.edit().putString("default_id", str).apply();
        } else {
            com.xiaomi.channel.commonutils.logger.b.m1119a("default_id exist,do not change it.");
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1692a() {
        if (a() <= 0) {
            return true;
        }
        return false;
    }

    public static String c() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(b());
        sb.append("KB");
        return StringBuilderCache.release(sb);
    }

    public static String d() {
        long jA = a(Environment.getDataDirectory());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jA / 1024);
        sb.append("KB");
        return StringBuilderCache.release(sb);
    }

    static {
        HashSet hashSet = new HashSet();
        f934a = hashSet;
        hashSet.add("com.xiaomi.xmsf");
        hashSet.add("com.xiaomi.finddevice");
        hashSet.add("com.miui.securitycenter");
        f935a = true;
    }

    public static int b() throws IOException {
        BufferedReader bufferedReader;
        String[] strArrSplit;
        int i = 0;
        if (new File("/proc/meminfo").exists()) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
                } catch (IOException unused) {
                }
            } catch (Exception unused2) {
                if (0 != 0) {
                }
            } catch (Throwable th) {
                throw th;
            }
            try {
                String line = bufferedReader.readLine();
                if (!TextUtils.isEmpty(line) && (strArrSplit = line.split("\\s+")) != null && strArrSplit.length >= 2 && TextUtils.isDigitsOnly(strArrSplit[1])) {
                    i = Integer.parseInt(strArrSplit[1]);
                }
                bufferedReader.close();
                return i;
            } catch (Exception unused3) {
                bufferedReader2 = bufferedReader;
                bufferedReader2.close();
                return 0;
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                    throw th2;
                } catch (IOException unused4) {
                    throw th2;
                }
            }
        }
        return 0;
    }

    /* renamed from: b, reason: collision with other method in class */
    public static String m1695b() {
        double dA = a(((a(Environment.getDataDirectory()) / 1024.0d) / 1024.0d) / 1024.0d);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dA);
        sb.append("GB");
        return StringBuilderCache.release(sb);
    }

    public static int a() {
        Object objA = av.a("android.os.UserHandle", "myUserId", new Object[0]);
        if (objA == null) {
            return -1;
        }
        return ((Integer) Integer.class.cast(objA)).intValue();
    }

    public static String i(Context context) {
        return com_xiaomi_push_i_593937904_android_telephony_TelephonyManager_getSimOperatorName((TelephonyManager) context.getSystemService("phone"));
    }

    public static float a(int i) {
        float f2 = ((((((i + 102400) / 524288) + 1) * 512) * 1024) / 1024.0f) / 1024.0f;
        double d2 = f2;
        if (d2 > 0.5d) {
            return (float) Math.ceil(d2);
        }
        return f2;
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m1696b(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager != null && !powerManager.isScreenOn()) {
            return false;
        }
        return true;
    }

    public static synchronized String h(Context context) {
        StringBuilder sb;
        String strB = b(context);
        sb = StringBuilderCache.get();
        sb.append(strB);
        sb.append((String) null);
        return ba.b(StringBuilderCache.release(sb));
    }

    public static String k(Context context) {
        String string = KevaSpAopHook.getSharedPreferences(context, "device_info", 0).getString("default_id", null);
        if (TextUtils.isEmpty(string)) {
            String strL = l(context);
            a(context, strL);
            return strL;
        }
        return string;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m1691a(int i) {
        if (i > 0) {
            String[] strArr = f936a;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return f936a[0];
    }

    public static boolean b(String str) {
        if (str == null) {
            return true;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0 || strTrim.equalsIgnoreCase("null") || strTrim.equalsIgnoreCase("unknown")) {
            return true;
        }
        return false;
    }

    public static synchronized String g(Context context) {
        String str = e;
        if (str != null) {
            return str;
        }
        String strB = b(context);
        String strA = a(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strB);
        sb.append(strA);
        String strB2 = ba.b(StringBuilderCache.release(sb));
        e = strB2;
        return strB2;
    }

    public static String l(Context context) {
        String str = Build.BRAND;
        String str2 = Build.MODEL;
        int i = Build.VERSION.SDK_INT;
        String str3 = Build.VERSION.RELEASE;
        String str4 = Build.VERSION.INCREMENTAL;
        int iA = a();
        String packageName = context.getPackageName();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = ba.a(16);
        new StringBuilder();
        return ax.a(O.C(str, "_", str2, "_", Integer.valueOf(i), "_", str3, "_", str4, "_", Integer.valueOf(iA), "_", packageName, "_", Long.valueOf(jCurrentTimeMillis), "_", strA));
    }

    /* renamed from: c, reason: collision with other method in class */
    public static boolean m1697c(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        ApplicationInfo applicationInfo;
        Bundle bundle2;
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            return true;
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 128);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && (applicationInfo = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo) != null && (bundle2 = applicationInfo.metaData) != null && bundle2.containsKey("supportGetAndroidID")) {
                boolean z = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.metaData.getBoolean("supportGetAndroidID", true);
                com.xiaomi.channel.commonutils.logger.b.m1124b("DeviceInfo", "Get supportGetAndroidID from app metaData: " + z);
                return z;
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.c("DeviceInfo", "Check supportGetAndroidID from app metaData error: " + e2.getMessage());
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = new ComponentName(context.getPackageName(), "com.xiaomi.push.service.XMPushService");
            intent.setComponent(componentName);
            ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(componentName, 128);
            if (serviceInfo != null && (bundle = serviceInfo.metaData) != null && bundle.containsKey("supportGetAndroidID")) {
                com.xiaomi.channel.commonutils.logger.b.m1124b("DeviceInfo", "The metaData of XMPushService contains key supportGetAndroidID,so return false.");
                return false;
            }
        } catch (Exception e3) {
            com.xiaomi.channel.commonutils.logger.b.c("DeviceInfo", "Check supportGetAndroidID from XMPushService metaData error: " + e3.getMessage());
        }
        com.xiaomi.channel.commonutils.logger.b.m1124b("DeviceInfo", "Not configure the metaData key of supportGetAndroidID，return true by default.");
        return true;
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int i = 0;
        while (true) {
            String[] strArr = f936a;
            if (i >= strArr.length) {
                return false;
            }
            if (str.startsWith(strArr[i])) {
                return true;
            }
            i++;
        }
    }

    public static synchronized String a(Context context, boolean z) {
        boolean z2;
        if (d == null) {
            String strB = b(context);
            String strJ = "";
            if (!j.m1708d()) {
                if (z) {
                    strJ = c(context);
                } else {
                    strJ = j(context);
                }
            }
            String strA = a(context);
            int i = 1;
            if (Build.VERSION.SDK_INT < 26) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && b(strJ) && b(strA)) {
                String strB2 = am.a(context).b();
                if (!TextUtils.isEmpty(strB2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strB2);
                    sb.append(strB);
                    strB = StringBuilderCache.release(sb);
                    i = 2;
                } else {
                    String strMo1210a = am.a(context).mo1210a();
                    if (!TextUtils.isEmpty(strMo1210a) && !strMo1210a.startsWith("00000000-0000-0000-0000-000000000000")) {
                        i = 4;
                        strB = strMo1210a;
                    } else if (!TextUtils.isEmpty(strB)) {
                        i = 5;
                    } else {
                        strB = k(context);
                        i = 6;
                    }
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strJ);
                sb2.append(strB);
                sb2.append(strA);
                strB = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("devid rule select:");
            sb3.append(i);
            com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb3));
            if (i == 3) {
                d = strB;
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(m1691a(i));
                sb4.append(ba.b(strB));
                d = StringBuilderCache.release(sb4);
            }
        }
        return d;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1694a(Context context, String str) {
        ApplicationInfo applicationInfo;
        PackageInfo packageInfo = (PackageInfo) av.a((Object) context.getPackageManager(), "getPackageInfoAsUser", str, 0, 999);
        if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null && (applicationInfo.flags & 8388608) == 8388608) {
            return false;
        }
        return true;
    }
}
