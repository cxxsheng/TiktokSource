package com.taobao.accs.utl;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.taobao.accs.client.GlobalClientInfo;
import com.umeng.mc.Util;
import com.umeng.ut.device.UTDevice;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public class UtilityImpl {
    public static final byte[] a = new byte[0];
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String com_taobao_accs_utl_UtilityImpl_49117498_android_content_ComponentName_getPackageName(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(49117498);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    public static String d() {
        return "null";
    }

    public static boolean a(Context context) {
        String str;
        int i;
        synchronized (a) {
            PackageInfo packageInfo = GlobalClientInfo.getInstance(context).getPackageInfo();
            int i2 = KevaSpAopHook.getSharedPreferences(context, "ACCS_SDK", 0).getInt("appVersionCode", -1);
            String string = KevaSpAopHook.getSharedPreferences(context, "ACCS_SDK", 0).getString("appVersionName", "");
            if (packageInfo != null) {
                i = packageInfo.versionCode;
                str = packageInfo.versionName;
            } else {
                str = null;
                i = 0;
            }
            if (i2 == i && string.equals(str)) {
                return false;
            }
            j(context);
            ALog.i("UtilityImpl", "appVersionChanged", "oldV", Integer.valueOf(i2), "nowV", Integer.valueOf(i), "oldN", string, "nowN", str);
            return true;
        }
    }

    public static boolean a(Context context, String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
            return true;
        } catch (Throwable unused) {
            ALog.e("UtilityImpl", "package not exist", "pkg", str);
            return false;
        }
    }

    public static void a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, str, 4).edit();
            editorEdit.putString("notification_state", str2);
            editorEdit.apply();
        } catch (Exception e) {
            ALog.e("UtilityImpl", "saveNotificationState fail", e, new Object[0]);
        }
    }

    public static int a(String str) {
        int length = 0;
        if (str == null) {
            return 0;
        }
        try {
            length = str.getBytes("utf-8").length;
            return length;
        } catch (UnsupportedEncodingException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return length;
        }
    }

    public static String a(byte[] bArr, byte[] bArr2) {
        try {
            return a(b(bArr, bArr2));
        } catch (Throwable th) {
            ALog.e("UtilityImpl", "hmacSha1Hex", null, "result", "", th);
            return "";
        }
    }

    public static String a(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b2 & 240) >>> 4];
            i = i2 + 1;
            cArr2[i2] = cArr[b2 & 15];
        }
        return new String(cArr2);
    }

    public static long e() {
        return e.a();
    }

    public static String f() {
        return System.getProperty("http.proxyHost");
    }

    public static int b() {
        int iG = -1;
        if (a() == null) {
            return -1;
        }
        try {
            iG = g();
            return iG;
        } catch (NumberFormatException unused) {
            return iG;
        }
    }

    public static int g() {
        try {
            return Integer.parseInt(System.getProperty("http.proxyPort"));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static String a() {
        String strF = f();
        if (TextUtils.isEmpty(strF)) {
            return null;
        }
        return strF;
    }

    public static boolean c() {
        try {
            return !GlobalAppRuntimeInfo.isAppBackground();
        } catch (Throwable th) {
            ALog.e("UtilityImpl", "isForeground error ", th, new Object[0]);
            return false;
        }
    }

    public static String h() {
        String strA;
        try {
            strA = a("ro.build.version.emui", "");
            ALog.d("UtilityImpl", "getEmuiVersion", "result", strA);
        } catch (Exception e) {
            ALog.e("UtilityImpl", "getEmuiVersion", e, new Object[0]);
        }
        if (TextUtils.isEmpty(strA)) {
            return "";
        }
        return strA;
    }

    public static String b(String str) {
        try {
            return URLEncoder.encode(str, "utf-8");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    public static String g(Context context) {
        return UTDevice.getUtdid(context);
    }

    public static String i(Context context) {
        return e.a(context);
    }

    public static boolean isMainProcess(Context context) {
        return Util.isMainProcess(context);
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        return a(bArr, b);
    }

    public static String h(Context context) {
        try {
            return GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static String a(Throwable th) {
        StringBuilder sb = new StringBuilder();
        try {
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace != null && stackTrace.length > 0) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    sb.append(stackTraceElement.toString());
                    sb.append("\n");
                }
            }
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    public static String d(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        try {
            networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        } catch (Throwable unused) {
            networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = null;
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
            return "unknown";
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 1) {
            return "wifi";
        }
        String subtypeName = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtypeName();
        if (TextUtils.isEmpty(subtypeName)) {
            return "";
        }
        return subtypeName.replaceAll(" ", "");
    }

    public static void disableService(Context context) {
        ComponentName componentName = new ComponentName(context, "com.taobao.accs.ChannelService");
        PackageManager packageManager = context.getPackageManager();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disableService, cn=");
            sb.append(componentName.toString());
            ALog.d("UtilityImpl", StringBuilderCache.release(sb), new Object[0]);
            if (packageManager.getServiceInfo(componentName, 128).enabled) {
                packageManager.setComponentEnabledSetting(componentName, 2, 1);
            }
        } catch (Throwable unused) {
        }
    }

    public static void enableService(Context context) {
        ComponentName componentName = new ComponentName(context, "com.taobao.accs.ChannelService");
        ALog.d("UtilityImpl", "enableService", "cn", componentName);
        try {
            context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
        } catch (Exception e) {
            ALog.w("UtilityImpl", "enableService", e, new Object[0]);
        }
    }

    public static boolean f(Context context) {
        if (context != null) {
            try {
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(GlobalClientInfo.getInstance(context).getConnectivityManager());
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                    return networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected();
                }
            } catch (Throwable th) {
                ALog.e("UtilityImpl", "isNetworkConnected", th, new Object[0]);
            }
        }
        return false;
    }

    public static void j(Context context) {
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "ACCS_SDK", 0).edit();
            editorEdit.putInt("appVersionCode", GlobalClientInfo.getInstance(context).getPackageInfo().versionCode);
            editorEdit.putString("appVersionName", GlobalClientInfo.getInstance(context).getPackageInfo().versionName);
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.e("UtilityImpl", "saveAppVersion", th, new Object[0]);
        }
    }

    public static boolean c(Context context) {
        ComponentName componentName = new ComponentName(context, com.taobao.accs.client.a.a());
        PackageManager packageManager = context.getPackageManager();
        if (com_taobao_accs_utl_UtilityImpl_49117498_android_content_ComponentName_getPackageName(componentName).equals("!")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAgooServiceEnabled, exception, cn.getPackageName()=");
            sb.append(com_taobao_accs_utl_UtilityImpl_49117498_android_content_ComponentName_getPackageName(componentName));
            ALog.e("UtilityImpl", StringBuilderCache.release(sb), new Object[0]);
            return false;
        }
        if (!packageManager.getServiceInfo(componentName, 0).enabled) {
            return false;
        }
        return true;
    }

    public static String a(List<String> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append(list.get(i));
            if (i < size - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        return sb.toString();
    }

    public static boolean b(Context context) {
        try {
        } catch (Exception e) {
            ALog.e("UtilityImpl", a(e), new Object[0]);
        }
        if (!context.getPackageManager().getServiceInfo(new ComponentName(context, "com.taobao.accs.ChannelService"), 0).enabled) {
            return false;
        }
        return true;
    }

    public static String e(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        try {
            networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        } catch (Throwable th) {
            ALog.e("UtilityImpl", "getNetworkTypeExt", th, new Object[0]);
            return null;
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
            return "unknown";
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 1) {
            return "wifi";
        }
        switch (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2g";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3g";
            case 13:
                return "4g";
            default:
                String subtypeName = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getSubtypeName();
                if (TextUtils.isEmpty(subtypeName)) {
                    return "unknown";
                }
                if (!subtypeName.equalsIgnoreCase("td-scdma") && !subtypeName.equalsIgnoreCase("td_scdma")) {
                    if (!subtypeName.equalsIgnoreCase("tds_hsdpa")) {
                        return "unknown";
                    }
                }
                return "3g";
        }
        ALog.e("UtilityImpl", "getNetworkTypeExt", th, new Object[0]);
        return null;
    }

    public static Map<String, String> a(Map<String, List<String>> map) {
        HashMap map2 = new HashMap();
        try {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String strA = a(entry.getValue());
                    if (!TextUtils.isEmpty(strA)) {
                        if (!key.startsWith(Constants.COLON_SEPARATOR)) {
                            key = key.toLowerCase(Locale.US);
                        }
                        map2.put(key, strA);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return map2;
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, InvalidKeyException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "HmacSHA256");
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKeySpec);
            return mac.doFinal(bArr2);
        } catch (InvalidKeyException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static boolean b(String str, Context context) {
        boolean z;
        boolean z2;
        try {
            try {
                synchronized (a) {
                    try {
                        String strA = e.a(context);
                        if (!KevaSpAopHook.getSharedPreferences(context, str, 0).getString("notification_state", strA).equals(strA)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return z2;
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                            ALog.e("UtilityImpl", "notificationStateChanged", th, new Object[0]);
                            return z;
                        }
                    }
                }
            } catch (Throwable th3) {
                while (true) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
    }

    public static void c(String str, Context context) {
        try {
            synchronized (a) {
                SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, str, 0).edit();
                editorEdit.putString("utdid", UTDevice.getUtdid(context));
                editorEdit.apply();
            }
        } catch (Throwable th) {
            ALog.e("UtilityImpl", "saveUtdid", th, new Object[0]);
        }
    }

    public static String a(String str, String str2) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str, str2});
        } catch (Exception unused) {
            return str2;
        }
    }

    public static void b(Context context, String str) {
        try {
            synchronized (a) {
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "ACCS_SDK", 0);
                String string = sharedPreferences.getString("appkey", "");
                if (!TextUtils.isEmpty(str) && !string.contains(str)) {
                    if (!TextUtils.isEmpty(string)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(string);
                        sb.append("|");
                        sb.append(str);
                        str = StringBuilderCache.release(sb);
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString("appkey", str);
                    editorEdit.apply();
                }
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static String d(String str, Context context) {
        String string;
        try {
            synchronized (a) {
                string = KevaSpAopHook.getSharedPreferences(context, str, 0).getString("utdid", UTDevice.getUtdid(context));
            }
            return string;
        } catch (Throwable th) {
            ALog.e("UtilityImpl", "getUtdid", th, new Object[0]);
            return "";
        }
    }

    public static boolean a(String str, Context context) {
        boolean z;
        boolean z2;
        try {
            try {
                synchronized (a) {
                    try {
                        String utdid = UTDevice.getUtdid(context);
                        if (!KevaSpAopHook.getSharedPreferences(context, str, 0).getString("utdid", utdid).equals(utdid)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return z2;
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                            ALog.e("UtilityImpl", "utdidChanged", th, new Object[0]);
                            return z;
                        }
                    }
                }
            } catch (Throwable th3) {
                while (true) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
    }

    public static String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            ALog.e("UtilityImpl", "getAppsign appkey null", new Object[0]);
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                byte[] bytes = str2.getBytes();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(str3);
                return a(bytes, StringBuilderCache.release(sb).getBytes());
            }
            ALog.e("UtilityImpl", "getAppsign secret null", new Object[0]);
            return null;
        } catch (Throwable th) {
            ALog.e("UtilityImpl", "getAppsign", th, new Object[0]);
            return null;
        }
    }
}
