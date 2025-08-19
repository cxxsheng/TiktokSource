package com.cmic.sso.sdk.e;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;

/* loaded from: classes3.dex */
public class p {
    public static String com_cmic_sso_sdk_e_p_1929761443_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1929761443);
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

    public static Enumeration com_cmic_sso_sdk_e_p_1929761443_java_net_NetworkInterface_getInetAddresses(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1929761443);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static Enumeration com_cmic_sso_sdk_e_p_1929761443_java_net_NetworkInterface_getNetworkInterfaces() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1929761443);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static String[] a(boolean z) {
        String[] strArr = {"", ""};
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        try {
            Enumeration enumerationCom_cmic_sso_sdk_e_p_1929761443_java_net_NetworkInterface_getNetworkInterfaces = com_cmic_sso_sdk_e_p_1929761443_java_net_NetworkInterface_getNetworkInterfaces();
            while (enumerationCom_cmic_sso_sdk_e_p_1929761443_java_net_NetworkInterface_getNetworkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterface = (NetworkInterface) enumerationCom_cmic_sso_sdk_e_p_1929761443_java_net_NetworkInterface_getNetworkInterfaces.nextElement();
                if (!z || !networkInterface.getName().toLowerCase().contains("wlan")) {
                    Enumeration enumerationCom_cmic_sso_sdk_e_p_1929761443_java_net_NetworkInterface_getInetAddresses = com_cmic_sso_sdk_e_p_1929761443_java_net_NetworkInterface_getInetAddresses(networkInterface);
                    while (enumerationCom_cmic_sso_sdk_e_p_1929761443_java_net_NetworkInterface_getInetAddresses.hasMoreElements()) {
                        InetAddress inetAddress = (InetAddress) enumerationCom_cmic_sso_sdk_e_p_1929761443_java_net_NetworkInterface_getInetAddresses.nextElement();
                        if (!inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress()) {
                            String strCom_cmic_sso_sdk_e_p_1929761443_java_net_InetAddress_getHostAddress = com_cmic_sso_sdk_e_p_1929761443_java_net_InetAddress_getHostAddress(inetAddress);
                            if (!TextUtils.isEmpty(strCom_cmic_sso_sdk_e_p_1929761443_java_net_InetAddress_getHostAddress)) {
                                if (inetAddress instanceof Inet6Address) {
                                    sb.append(strCom_cmic_sso_sdk_e_p_1929761443_java_net_InetAddress_getHostAddress);
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                } else if (inetAddress instanceof Inet4Address) {
                                    sb2.append(strCom_cmic_sso_sdk_e_p_1929761443_java_net_InetAddress_getHostAddress);
                                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                            }
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(sb)) {
                sb.delete(sb.length() - 1, sb.length());
            }
            if (!TextUtils.isEmpty(sb2)) {
                sb2.delete(sb2.length() - 1, sb2.length());
            }
            strArr[0] = sb2.toString();
            strArr[1] = sb.toString();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onlyMobileDataIp ");
            sb3.append(z);
            sb3.append(" IPV6 ip：");
            sb3.append(sb.toString());
            c.b("UmcIPUtils", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onlyMobileDataIp ");
            sb4.append(z);
            sb4.append(" IPV4 ip：");
            sb4.append(sb2.toString());
            c.b("UmcIPUtils", StringBuilderCache.release(sb4));
            return strArr;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return strArr;
        }
    }
}
