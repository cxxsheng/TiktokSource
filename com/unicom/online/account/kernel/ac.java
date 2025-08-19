package com.unicom.online.account.kernel;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import org.bouncycastle.crypto.digests.SM3Digest;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class ac {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static int b = 3;

    public static int a(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        try {
            connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            aa.b("android version:" + Build.VERSION.SDK_INT);
            networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
            return -1;
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 1) {
            if (a(connectivityManager)) {
                aa.b("Data and WIFI");
                return 1;
            }
            aa.b("Only WIFI");
            return 2;
        }
        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 0) {
            aa.b("Only Data");
            String strM1100x19bb428d = m1100x19bb428d(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo);
            if (TextUtils.isEmpty(strM1100x19bb428d)) {
                return 0;
            }
            ab.d(strM1100x19bb428d);
            ab.a(ab.e(strM1100x19bb428d));
            return 0;
        }
        return -1;
    }

    public static String a() {
        return ab.d();
    }

    public static String a(int i) {
        return aa.a(i);
    }

    public static String a(Context context, String str) {
        try {
            return b(b(context, str));
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static String a(Context context, String str, String str2) {
        try {
            return a(b(context, str), str2.toLowerCase());
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static String a(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer("");
            for (int i = 0; i < bArrDigest.length; i++) {
                int i2 = bArrDigest[i];
                if (i2 < 0) {
                    i2 += 256;
                }
                if (i2 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i2));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static String a(String str, String str2, String str3) {
        return g.a(str, str2, str3);
    }

    public static String a(List<String> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        if (list.size() == 0) {
            return "{\"privateIp\":\"0.0.0.0\"}";
        }
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            String strSubstring = str.substring(0, 3);
            try {
                byte[] bArrM1099x1e9c1166 = m1099x1e9c1166(InetAddress.getByName(str));
                if (str.length() != 0) {
                    if (bArrM1099x1e9c1166.length == 4) {
                        if (!strSubstring.equals("127") && !strSubstring.equals("192")) {
                            stringBuffer.append(str);
                            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        }
                    } else if (!str.contains("%") && !"::1".equals(str)) {
                        stringBuffer2.append(str);
                        stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    }
                }
            } catch (UnknownHostException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (stringBuffer.length() != 0 && '-' == stringBuffer.charAt(stringBuffer.length() - 1)) {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            int iMin = Math.min(stringBuffer2.length(), 5);
            for (int i2 = 0; i2 < iMin; i2++) {
                jSONObject.put("privateIp", stringBuffer);
            }
        }
        if (stringBuffer2.length() != 0 && '-' == stringBuffer2.charAt(stringBuffer2.length() - 1)) {
            stringBuffer2.deleteCharAt(stringBuffer2.length() - 1);
            int iMin2 = Math.min(stringBuffer2.length(), 5);
            for (int i3 = 0; i3 < iMin2; i3++) {
                jSONObject.put("privateIp_v6", stringBuffer2);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static String a(byte[] bArr) {
        String strRelease = "";
        for (int i = 0; i < bArr.length; i++) {
            if (i != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(Constants.COLON_SEPARATOR);
                strRelease = StringBuilderCache.release(sb);
            }
            String hexString = Integer.toHexString(bArr[i] & 255);
            if (hexString.length() == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("0");
                strRelease = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(hexString);
            strRelease = StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    public static String a(byte[] bArr, String str) {
        try {
            return a(MessageDigest.getInstance(str).digest(bArr));
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static boolean a(ConnectivityManager connectivityManager) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, connectivityManager, new Object[0])).booleanValue();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return true;
        }
    }

    public static String b() {
        ab.c(g.a());
        return ab.d();
    }

    public static String b(int i) throws JSONException {
        int i2;
        if (2 == i) {
            try {
                return a(h());
            } catch (JSONException unused) {
                return "{\"privateIp\":\"0.0.0.0\"}";
            }
        }
        if (ab.c != null) {
            return d.a();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            Enumeration enumerationCom_unicom_online_account_kernel_ac_735640282_java_net_NetworkInterface_getNetworkInterfaces = com_unicom_online_account_kernel_ac_735640282_java_net_NetworkInterface_getNetworkInterfaces();
            while (true) {
                if (!enumerationCom_unicom_online_account_kernel_ac_735640282_java_net_NetworkInterface_getNetworkInterfaces.hasMoreElements()) {
                    break;
                }
                NetworkInterface networkInterface = (NetworkInterface) enumerationCom_unicom_online_account_kernel_ac_735640282_java_net_NetworkInterface_getNetworkInterfaces.nextElement();
                if (networkInterface.getName().toLowerCase().contains("rmnet")) {
                    Enumeration enumerationCom_unicom_online_account_kernel_ac_735640282_java_net_NetworkInterface_getInetAddresses = com_unicom_online_account_kernel_ac_735640282_java_net_NetworkInterface_getInetAddresses(networkInterface);
                    while (enumerationCom_unicom_online_account_kernel_ac_735640282_java_net_NetworkInterface_getInetAddresses.hasMoreElements()) {
                        InetAddress inetAddress = (InetAddress) enumerationCom_unicom_online_account_kernel_ac_735640282_java_net_NetworkInterface_getInetAddresses.nextElement();
                        if (!inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress() && !inetAddress.isMulticastAddress() && !inetAddress.isAnyLocalAddress()) {
                            if (inetAddress instanceof Inet4Address) {
                                hashSet.add(com_unicom_online_account_kernel_ac_735640282_java_net_InetAddress_getHostAddress(inetAddress));
                            }
                            if (inetAddress instanceof Inet6Address) {
                                String strCom_unicom_online_account_kernel_ac_735640282_java_net_InetAddress_getHostAddress = com_unicom_online_account_kernel_ac_735640282_java_net_InetAddress_getHostAddress(inetAddress);
                                if (strCom_unicom_online_account_kernel_ac_735640282_java_net_InetAddress_getHostAddress.contains("%")) {
                                    strCom_unicom_online_account_kernel_ac_735640282_java_net_InetAddress_getHostAddress = strCom_unicom_online_account_kernel_ac_735640282_java_net_InetAddress_getHostAddress.substring(0, strCom_unicom_online_account_kernel_ac_735640282_java_net_InetAddress_getHostAddress.indexOf("%"));
                                }
                                hashSet2.add(strCom_unicom_online_account_kernel_ac_735640282_java_net_InetAddress_getHostAddress);
                            }
                        }
                    }
                }
            }
            if (hashSet.size() > 0) {
                Object[] array = hashSet.toArray();
                int iMin = Math.min(array.length, 5);
                for (int i3 = 0; i3 < iMin; i3++) {
                    sb.append((String) array[i3]);
                    if (i3 < iMin - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    }
                }
                sb3.append("&private_ip=".concat(String.valueOf(sb)));
                jSONObject.put("privateIp", sb.toString());
            }
            if (hashSet2.size() > 0) {
                Object[] array2 = hashSet2.toArray();
                int iMin2 = Math.min(array2.length, 5);
                for (i2 = 0; i2 < iMin2; i2++) {
                    sb2.append((String) array2[i2]);
                    if (i2 < iMin2 - 1) {
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    }
                }
                sb3.append("&private_ip_v6=".concat(String.valueOf(sb2)));
                jSONObject.put("privateIp_v6", sb2.toString());
            }
            return 1 == i ? sb.length() != 0 ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject) : "{\"privateIp\":\"0.0.0.0\"}" : sb3.toString();
        } catch (Exception unused2) {
            return "{\"privateIp\":\"0.0.0.0\"}";
        }
    }

    public static String b(Context context) {
        try {
            return (String) context.getPackageManager().getApplicationLabel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 0));
        } catch (Exception unused) {
            return "";
        }
    }

    public static String b(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer("");
            for (int i = 0; i < bArrDigest.length; i++) {
                int i2 = bArrDigest[i];
                if (i2 < 0) {
                    i2 += 256;
                }
                if (i2 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i2));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static String b(String str, String str2, String str3) {
        return g.b(str, str2, str3);
    }

    public static String b(byte[] bArr) {
        try {
            SM3Digest sM3Digest = new SM3Digest();
            sM3Digest.update(bArr, 0, bArr.length);
            byte[] bArr2 = new byte[sM3Digest.getDigestSize()];
            sM3Digest.doFinal(bArr2, 0);
            return a(bArr2);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static byte[] b(Context context, String str) {
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 64);
            if (m1098xc91674a7(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo).equals(str)) {
                return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures[0].toByteArray();
            }
            return null;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String c(String str) {
        SM3Digest sM3Digest = new SM3Digest();
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        sM3Digest.update(bytes, 0, bytes.length);
        byte[] bArr = new byte[sM3Digest.getDigestSize()];
        sM3Digest.doFinal(bArr, 0);
        return m.a(bArr);
    }

    public static void c() {
        aa.a();
    }

    /* renamed from: com_unicom_online_account_kernel_ac_-1894081380_java_net_InetAddress_getAddress, reason: not valid java name */
    public static byte[] m1094x779b7385(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(100029, inetAddress)) {
            return inetAddress.getAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100029, inetAddress, objArr)) {
            return inetAddress.getAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
        extraInfo.setHashTokenValue(-1894081380);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, "byte[]", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (byte[]) resultPreInvoke.getReturnValue();
        }
        byte[] address = inetAddress.getAddress();
        heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, address, extraInfo, true);
        return address;
    }

    /* renamed from: com_unicom_online_account_kernel_ac_-1915934496_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m1095xa61c011c(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1915934496);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    /* renamed from: com_unicom_online_account_kernel_ac_-1915934496_java_net_NetworkInterface_getInetAddresses, reason: not valid java name */
    public static Enumeration m1096x6eefaf25(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-1915934496);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    /* renamed from: com_unicom_online_account_kernel_ac_-1915934496_java_net_NetworkInterface_getNetworkInterfaces, reason: not valid java name */
    public static Enumeration m1097x9b45ed5f() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-1915934496);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    /* renamed from: com_unicom_online_account_kernel_ac_-2083845592_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m1098xc91674a7(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-2083845592);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    /* renamed from: com_unicom_online_account_kernel_ac_-57337439_java_net_InetAddress_getAddress, reason: not valid java name */
    public static byte[] m1099x1e9c1166(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(100029, inetAddress)) {
            return inetAddress.getAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100029, inetAddress, objArr)) {
            return inetAddress.getAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
        extraInfo.setHashTokenValue(-57337439);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, "byte[]", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (byte[]) resultPreInvoke.getReturnValue();
        }
        byte[] address = inetAddress.getAddress();
        heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, address, extraInfo, true);
        return address;
    }

    /* renamed from: com_unicom_online_account_kernel_ac_-727959411_android_net_NetworkInfo_getExtraInfo, reason: not valid java name */
    public static String m1100x19bb428d(NetworkInfo networkInfo) {
        if (HeliosOptimize.shouldSkip(102026, networkInfo)) {
            return networkInfo.getExtraInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102026, networkInfo, objArr)) {
            return networkInfo.getExtraInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-727959411);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String extraInfo2 = networkInfo.getExtraInfo();
        heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, extraInfo2, extraInfo, true);
        return extraInfo2;
    }

    public static String com_unicom_online_account_kernel_ac_735640282_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(735640282);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static Enumeration com_unicom_online_account_kernel_ac_735640282_java_net_NetworkInterface_getInetAddresses(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(735640282);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static Enumeration com_unicom_online_account_kernel_ac_735640282_java_net_NetworkInterface_getNetworkInterfaces() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(735640282);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static int d() {
        b = 3;
        return 3;
    }

    public static int d(String str) {
        try {
            byte[] bArrM1094x779b7385 = m1094x779b7385(InetAddress.getByName(str));
            return (bArrM1094x779b7385[0] & 255) | ((bArrM1094x779b7385[3] & 255) << 24) | ((bArrM1094x779b7385[2] & 255) << 16) | ((bArrM1094x779b7385[1] & 255) << 8);
        } catch (UnknownHostException unused) {
            return -1;
        }
    }

    public static int e() {
        return b;
    }

    public static void e(String str) {
        aa.a(str);
    }

    public static int f() {
        int i = b;
        if (i <= 0 || i > 10) {
            return 0;
        }
        int i2 = i - 1;
        b = i2;
        return i2;
    }

    public static String g() {
        return b(0);
    }

    public static List<String> h() {
        Enumeration enumerationM1096x6eefaf25;
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration enumerationM1097x9b45ed5f = m1097x9b45ed5f();
            if (enumerationM1097x9b45ed5f != null) {
                while (enumerationM1097x9b45ed5f.hasMoreElements()) {
                    NetworkInterface networkInterface = (NetworkInterface) enumerationM1097x9b45ed5f.nextElement();
                    if (!networkInterface.isVirtual() && networkInterface.isUp() && (enumerationM1096x6eefaf25 = m1096x6eefaf25(networkInterface)) != null) {
                        while (enumerationM1096x6eefaf25.hasMoreElements()) {
                            InetAddress inetAddress = (InetAddress) enumerationM1096x6eefaf25.nextElement();
                            if (!inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress() && !inetAddress.isMulticastAddress() && !inetAddress.isAnyLocalAddress() && ((inetAddress instanceof Inet4Address) || (inetAddress instanceof Inet6Address))) {
                                arrayList.add(m1095xa61c011c(inetAddress));
                            }
                        }
                    }
                }
            }
        } catch (SocketException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return arrayList;
    }
}
