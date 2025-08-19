package com.huawei.hms.framework.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.UserManager;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthTdscdma;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.HwTelephonyManager;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.android.os.BuildEx;
import com.huawei.android.telephony.ServiceStateEx;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class NetworkUtil {
    public static final String TAG = "NetworkUtil";

    public static final class NetType {
    }

    public static final class SignalType {
    }

    /* renamed from: com_huawei_hms_framework_common_NetworkUtil_-1872109687_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m697xe70ab628(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1872109687);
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

    /* renamed from: com_huawei_hms_framework_common_NetworkUtil_-2137103867_android_net_wifi_WifiManager_getDhcpInfo, reason: not valid java name */
    public static DhcpInfo m698x38c5c697(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102312, wifiManager)) {
            return wifiManager.getDhcpInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102312, wifiManager, objArr)) {
            return wifiManager.getDhcpInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/net/DhcpInfo;");
        extraInfo.setHashTokenValue(-2137103867);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102312, "android/net/wifi/WifiManager", "getDhcpInfo", wifiManager, objArr, "android.net.DhcpInfo", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102312, "android/net/wifi/WifiManager", "getDhcpInfo", wifiManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (DhcpInfo) resultPreInvoke.getReturnValue();
        }
        DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
        heliosApiHook.postInvoke(102312, "android/net/wifi/WifiManager", "getDhcpInfo", wifiManager, objArr, dhcpInfo, extraInfo, true);
        return dhcpInfo;
    }

    /* renamed from: com_huawei_hms_framework_common_NetworkUtil_-2137103867_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m699x995b8693(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-2137103867);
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

    public static String com_huawei_hms_framework_common_NetworkUtil_1204551712_android_net_wifi_WifiInfo_getBSSID(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(101100, wifiInfo)) {
            return wifiInfo.getBSSID();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101100, wifiInfo, objArr)) {
            return wifiInfo.getBSSID();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1204551712);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101100, "android/net/wifi/WifiInfo", "getBSSID", wifiInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101100, "android/net/wifi/WifiInfo", "getBSSID", wifiInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String bssid = wifiInfo.getBSSID();
        heliosApiHook.postInvoke(101100, "android/net/wifi/WifiInfo", "getBSSID", wifiInfo, objArr, bssid, extraInfo, true);
        return bssid;
    }

    public static int com_huawei_hms_framework_common_NetworkUtil_131785733_android_telephony_TelephonyManager_getSimState(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102048, telephonyManager)) {
            return telephonyManager.getSimState();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102048, telephonyManager, objArr)) {
            return telephonyManager.getSimState();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(131785733);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102048, "android/telephony/TelephonyManager", "getSimState", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getSimState();
    }

    public static int groupNetworkType(int i) {
        if (i == -1) {
            return -1;
        }
        if (i != 1) {
            return (i == 2 || i == 3 || i == 4 || i == 5) ? 6 : 0;
        }
        return 1;
    }

    public static String getNetWorkNSAorSA() {
        try {
            HwTelephonyManager hwTelephonyManager = HwTelephonyManager.getDefault();
            int default4GSlotId = hwTelephonyManager.getDefault4GSlotId();
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("phoneId ");
            sb.append(default4GSlotId);
            Logger.v(str, StringBuilderCache.release(sb));
            boolean zIsNsaState = hwTelephonyManager.isNsaState(default4GSlotId);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isNsa ");
            sb2.append(zIsNsaState);
            Logger.v(str, StringBuilderCache.release(sb2));
            if (zIsNsaState) {
                return "5G_NSA";
            }
            return "5G_SA";
        } catch (Throwable unused) {
            Logger.v(TAG, "isNsaState error");
            return null;
        }
    }

    public static int getNetworkType(NetworkInfo networkInfo) {
        return getNetworkType(networkInfo, null);
    }

    public static boolean isForeground(Context context) {
        return ActivityUtil.isForeground(context);
    }

    public static NetworkInfo.DetailedState networkStatus(Context context) {
        return getNetworkStatus(context);
    }

    public static String getDnsServerIps(Context context) {
        return Arrays.toString(getDnsServerIpsFromConnectionManager(context));
    }

    public static int getNetworkType(Context context) {
        if (context != null) {
            return getNetworkType(getNetworkInfo(context), context);
        }
        return 0;
    }

    public static int getPrimaryNetworkType(NetworkInfo networkInfo) {
        return groupNetworkType(getNetworkType(networkInfo));
    }

    public static int getWifiRssiLevel(Context context) {
        return WifiManager.calculateSignalLevel(getWifiRssi(context), 5);
    }

    public static int getPrimaryNetworkType(Context context) {
        return groupNetworkType(getNetworkType(getNetworkInfo(context), context));
    }

    public static boolean isNetworkAvailable(Context context) {
        NetworkInfo networkInfo;
        if (!ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") || ((networkInfo = getNetworkInfo(context)) != null && networkInfo.isConnected())) {
            return true;
        }
        return false;
    }

    public static boolean isSimReady(Context context) {
        TelephonyManager telephonyManager;
        Object systemService = ContextCompat.getSystemService(context, "phone");
        if ((systemService instanceof TelephonyManager) && (telephonyManager = (TelephonyManager) systemService) != null && com_huawei_hms_framework_common_NetworkUtil_131785733_android_telephony_TelephonyManager_getSimState(telephonyManager) == 5) {
            return true;
        }
        return false;
    }

    public static boolean isUserUnlocked(Context context) {
        UserManager userManager;
        if (Build.VERSION.SDK_INT >= 24 && (userManager = (UserManager) ContextCompat.getSystemService(context, "user")) != null) {
            try {
                return userManager.isUserUnlocked();
            } catch (RuntimeException e) {
                Logger.e(TAG, "dealType rethrowFromSystemServer:", e);
                return true;
            }
        }
        return true;
    }

    public static String getHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new URI(str).getHost();
        } catch (URISyntaxException e) {
            Logger.w(TAG, e.getClass().getSimpleName());
            return "";
        }
    }

    public static int getMobileRsrp(Context context) {
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        try {
            if (Build.VERSION.SDK_INT > 28) {
                return getMobileSingalStrengthUpPPlatfrom(context);
            }
            return getInfoWithReflect(signalStrength, "getDbm");
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDbm: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
            return UserPublishActiveness.INVALID_VALUE;
        }
    }

    public static NetworkInfo getNetworkInfo(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = null;
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") && (connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(context, "connectivity")) != null) {
            try {
                networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager);
                return networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
            } catch (RuntimeException e) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getActiveNetworkInfo failed, exception:");
                sb.append(e.getClass().getSimpleName());
                sb.append(e.getMessage());
                Logger.i(str, StringBuilderCache.release(sb));
            }
        }
        return networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
    }

    public static SignalStrength getSignalStrength(Context context) {
        if (context != null && Build.VERSION.SDK_INT >= 28) {
            Object systemService = ContextCompat.getSystemService(context, "phone");
            if (systemService instanceof TelephonyManager) {
                return ((TelephonyManager) systemService).createForSubscriptionId(SubscriptionManager.getDefaultDataSubscriptionId()).getSignalStrength();
            }
            return null;
        }
        return null;
    }

    public static int netWork(Context context) {
        int networkType = getNetworkType(context);
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newWorkType ");
        sb.append(networkType);
        Logger.v(str, StringBuilderCache.release(sb));
        if (networkType == 4) {
            if (TextUtils.equals("5G_NSA", getNetWorkNSAorSA())) {
                return 7;
            }
            return networkType;
        }
        if (networkType == 5 && TextUtils.equals("5G_SA", getNetWorkNSAorSA())) {
            return 8;
        }
        return networkType;
    }

    public static int readDataSaverMode(Context context) {
        if (context != null && Build.VERSION.SDK_INT >= 24 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
            Object systemService = ContextCompat.getSystemService(context, "connectivity");
            if (systemService instanceof ConnectivityManager) {
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                try {
                    if (connectivityManager.isActiveNetworkMetered()) {
                        return connectivityManager.getRestrictBackgroundStatus();
                    }
                    Logger.v(TAG, "ConnectType is not Mobile Network!");
                    return 0;
                } catch (RuntimeException e) {
                    Logger.e(TAG, "SystemServer error:", e);
                }
            }
        }
        return 0;
    }

    public static int getHwNetworkType(Context context) {
        TelephonyManager telephonyManager;
        ServiceState serviceState;
        int configRadioTechnology = 0;
        if (!ReflectionUtils.checkCompatible("com.huawei.android.os.BuildEx$VERSION")) {
            return 0;
        }
        if (context != null && (telephonyManager = (TelephonyManager) ContextCompat.getSystemService(context, "phone")) != null) {
            try {
                if (BuildEx.VERSION.EMUI_SDK_INT >= 21 && (serviceState = telephonyManager.getServiceState()) != null) {
                    configRadioTechnology = ServiceStateEx.getConfigRadioTechnology(serviceState);
                    return configRadioTechnology;
                }
            } catch (NoClassDefFoundError unused) {
                Logger.w(TAG, "NoClassDefFoundError occur in method getHwNetworkType.");
                return configRadioTechnology;
            } catch (NoSuchMethodError unused2) {
                Logger.w(TAG, "NoSuchMethodError occur in method getHwNetworkType.");
            } catch (SecurityException unused3) {
                Logger.w(TAG, "requires permission maybe missing.");
                return configRadioTechnology;
            }
        }
        return configRadioTechnology;
    }

    public static int getLteCqi(Context context) {
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        try {
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLteCqi: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        if (Build.VERSION.SDK_INT > 28) {
            List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
            if (cellSignalStrengths.size() > 0) {
                return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getCqi();
            }
            return UserPublishActiveness.INVALID_VALUE;
        }
        return getInfoWithReflect(signalStrength, "getLteCqi");
    }

    public static int getLteRsrp(Context context) {
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        try {
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLteRsrp: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        if (Build.VERSION.SDK_INT > 28) {
            List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
            if (cellSignalStrengths.size() > 0) {
                return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRsrp();
            }
            return UserPublishActiveness.INVALID_VALUE;
        }
        return getInfoWithReflect(signalStrength, "getLteRsrp");
    }

    public static int getLteRsrq(Context context) {
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        try {
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLteRsrq: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        if (Build.VERSION.SDK_INT > 28) {
            List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
            if (cellSignalStrengths.size() > 0) {
                return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRsrq();
            }
            return UserPublishActiveness.INVALID_VALUE;
        }
        return getInfoWithReflect(signalStrength, "getLteRsrq");
    }

    public static int getLteRssi(Context context) {
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        try {
            if (Build.VERSION.SDK_INT > 28) {
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
                if (cellSignalStrengths.size() > 0) {
                    return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRssi();
                }
            }
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLteRssi: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public static int getLteRssnr(Context context) {
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        try {
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLteRssnr: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        if (Build.VERSION.SDK_INT > 28) {
            List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
            if (cellSignalStrengths.size() > 0) {
                return ((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRssnr();
            }
            return UserPublishActiveness.INVALID_VALUE;
        }
        return getInfoWithReflect(signalStrength, "getLteRssnr");
    }

    public static NetworkInfo.DetailedState getNetworkStatus(Context context) {
        NetworkInfo.DetailedState detailedState = NetworkInfo.DetailedState.IDLE;
        if (context != null) {
            Object systemService = ContextCompat.getSystemService(context, "connectivity");
            if (systemService instanceof ConnectivityManager) {
                try {
                    if (!ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
                        return detailedState;
                    }
                    NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
                    if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                        return networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getDetailedState();
                    }
                    Logger.i(TAG, "getNetworkStatus networkIsConnected netInfo is null!");
                    return detailedState;
                } catch (RuntimeException e) {
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getNetworkStatus exception");
                    sb.append(e.getClass().getSimpleName());
                    sb.append(e.getMessage());
                    Logger.i(str, StringBuilderCache.release(sb));
                }
            } else {
                Logger.i(TAG, "getNetworkStatus ConnectivityManager is null!");
                return detailedState;
            }
        }
        return detailedState;
    }

    public static int getNrCsiRsrp(Context context) {
        SignalStrength signalStrength;
        try {
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNrCsiRsrp: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        if (Build.VERSION.SDK_INT <= 28 || (signalStrength = getSignalStrength(context)) == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthNr.class);
        if (cellSignalStrengths.size() > 0) {
            return ((CellSignalStrengthNr) cellSignalStrengths.get(0)).getCsiRsrp();
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public static int getNrCsiRsrq(Context context) {
        SignalStrength signalStrength;
        try {
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNrCsiRsrq: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        if (Build.VERSION.SDK_INT <= 28 || (signalStrength = getSignalStrength(context)) == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthNr.class);
        if (cellSignalStrengths.size() > 0) {
            return ((CellSignalStrengthNr) cellSignalStrengths.get(0)).getCsiRsrq();
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public static int getNrCsiSinr(Context context) {
        SignalStrength signalStrength;
        try {
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNrCsiSinr: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        if (Build.VERSION.SDK_INT <= 28 || (signalStrength = getSignalStrength(context)) == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthNr.class);
        if (cellSignalStrengths.size() > 0) {
            return ((CellSignalStrengthNr) cellSignalStrengths.get(0)).getCsiSinr();
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public static int getNrSsRsrp(Context context) {
        SignalStrength signalStrength;
        try {
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNrSsRsrp: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        if (Build.VERSION.SDK_INT <= 28 || (signalStrength = getSignalStrength(context)) == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthNr.class);
        if (cellSignalStrengths.size() > 0) {
            return ((CellSignalStrengthNr) cellSignalStrengths.get(0)).getSsRsrp();
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public static int getNrSsRsrq(Context context) {
        SignalStrength signalStrength;
        try {
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNrSsRsrq: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        if (Build.VERSION.SDK_INT <= 28 || (signalStrength = getSignalStrength(context)) == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthNr.class);
        if (cellSignalStrengths.size() > 0) {
            return ((CellSignalStrengthNr) cellSignalStrengths.get(0)).getSsRsrq();
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public static int getNrSsSinr(Context context) {
        SignalStrength signalStrength;
        try {
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNrSsSinr: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        if (Build.VERSION.SDK_INT <= 28 || (signalStrength = getSignalStrength(context)) == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthNr.class);
        if (cellSignalStrengths.size() > 0) {
            return ((CellSignalStrengthNr) cellSignalStrengths.get(0)).getSsSinr();
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public static String getWifiGatewayIp(Context context) {
        String strM699x995b8693 = " ";
        if (context != null) {
            Object systemService = ContextCompat.getSystemService(context.getApplicationContext(), "wifi");
            if (systemService instanceof WifiManager) {
                try {
                    int i = m698x38c5c697((WifiManager) systemService).gateway;
                    strM699x995b8693 = m699x995b8693(InetAddress.getByAddress(new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255)}));
                    return strM699x995b8693;
                } catch (RuntimeException | UnknownHostException e) {
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getWifiGatewayIp error!");
                    sb.append(e.getClass().getSimpleName());
                    sb.append(e.getMessage());
                    Logger.i(str, StringBuilderCache.release(sb));
                }
            }
        }
        return strM699x995b8693;
    }

    public static int getWifiRssi(Context context) {
        int rssi = -127;
        if (context != null) {
            Object systemService = ContextCompat.getSystemService(context.getApplicationContext(), "wifi");
            if (systemService instanceof WifiManager) {
                try {
                    WifiInfo wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo((WifiManager) systemService);
                    if (wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo != null && com_huawei_hms_framework_common_NetworkUtil_1204551712_android_net_wifi_WifiInfo_getBSSID(wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo) != null) {
                        rssi = wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo.getRssi();
                        return rssi;
                    }
                } catch (RuntimeException e) {
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getWifiRssiLevel did not has permission!");
                    sb.append(e.getClass().getSimpleName());
                    sb.append(e.getMessage());
                    Logger.i(str, StringBuilderCache.release(sb));
                }
            }
        }
        return rssi;
    }

    public static String[] getDnsServerIpsFromConnectionManager(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo;
        LinkProperties linkProperties;
        LinkedList linkedList = new LinkedList();
        if (context != null && (connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(context, "connectivity")) != null) {
            try {
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager);
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                    for (Network network : connectivityManager.getAllNetworks()) {
                        if (network != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, network)) != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.getType() == networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() && (linkProperties = connectivityManager.getLinkProperties(network)) != null) {
                            Iterator<InetAddress> it = linkProperties.getDnsServers().iterator();
                            while (it.hasNext()) {
                                linkedList.add(m697xe70ab628(it.next()));
                            }
                        }
                    }
                }
            } catch (SecurityException e) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getActiveNetworkInfo failed, exception:");
                sb.append(e.getClass().getSimpleName());
                Logger.i(str, StringBuilderCache.release(sb));
            } catch (RuntimeException e2) {
                String str2 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getActiveNetworkInfo failed, exception:");
                sb2.append(e2.getClass().getSimpleName());
                Logger.i(str2, StringBuilderCache.release(sb2));
            }
        }
        if (linkedList.isEmpty()) {
            return new String[0];
        }
        return (String[]) linkedList.toArray(new String[linkedList.size()]);
    }

    public static Map<String, Integer> getLteSignalInfo(Context context) {
        HashMap map = new HashMap();
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength == null) {
            return map;
        }
        try {
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLteRssi: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        if (Build.VERSION.SDK_INT > 28) {
            List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
            if (cellSignalStrengths.size() > 0) {
                map.put("lteDbm", Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getDbm()));
                map.put("lteRsrp", Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRsrp()));
                map.put("lteRsrq", Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRsrq()));
                map.put("lteRssnr", Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRssnr()));
                map.put("lteCqi", Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getCqi()));
                map.put("lteRssi", Integer.valueOf(((CellSignalStrengthLte) cellSignalStrengths.get(0)).getRssi()));
                return map;
            }
            return map;
        }
        map.put("lteDbm", Integer.valueOf(getInfoWithReflect(signalStrength, "getDbm")));
        map.put("lteRsrp", Integer.valueOf(getInfoWithReflect(signalStrength, "getLteRsrp")));
        map.put("lteRsrq", Integer.valueOf(getInfoWithReflect(signalStrength, "getLteRsrq")));
        map.put("lteRssnr", Integer.valueOf(getInfoWithReflect(signalStrength, "getLteRssnr")));
        map.put("lteCqi", Integer.valueOf(getInfoWithReflect(signalStrength, "getLteCqi")));
        return map;
    }

    public static String getMNC(Context context) {
        TelephonyManager telephonyManager;
        if (context == null || !isSimReady(context)) {
            return "unknown";
        }
        Object systemService = ContextCompat.getSystemService(context, "phone");
        if ((systemService instanceof TelephonyManager) && (telephonyManager = (TelephonyManager) systemService) != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            if (!"46001".equals(networkOperator) && !"46006".equals(networkOperator) && !"46009".equals(networkOperator)) {
                if (!"46000".equals(networkOperator) && !"46002".equals(networkOperator) && !"46004".equals(networkOperator) && !"46007".equals(networkOperator)) {
                    if (!"46003".equals(networkOperator) && !"46005".equals(networkOperator) && !"46011".equals(networkOperator)) {
                        return "other";
                    }
                    return "China_Telecom";
                }
                return "China_Mobile";
            }
            return "China_Unicom";
        }
        Logger.e(TAG, "getSubscriptionOperatorType: other error!");
        return "unknown";
    }

    public static int getMobileSingalStrengthUpPPlatfrom(Context context) {
        SignalStrength signalStrength;
        if (Build.VERSION.SDK_INT <= 28 || (signalStrength = getSignalStrength(context)) == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        int networkType = getNetworkType(context);
        try {
            if (networkType != 3) {
                if (networkType != 4) {
                    if (networkType == 5) {
                        List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthNr.class);
                        if (cellSignalStrengths.size() > 0) {
                            return ((CellSignalStrengthNr) cellSignalStrengths.get(0)).getDbm();
                        }
                    }
                } else {
                    List cellSignalStrengths2 = signalStrength.getCellSignalStrengths(CellSignalStrengthLte.class);
                    if (cellSignalStrengths2.size() > 0) {
                        return ((CellSignalStrengthLte) cellSignalStrengths2.get(0)).getDbm();
                    }
                }
            } else {
                List cellSignalStrengths3 = signalStrength.getCellSignalStrengths(CellSignalStrengthCdma.class);
                if (cellSignalStrengths3.size() > 0) {
                    return ((CellSignalStrengthCdma) cellSignalStrengths3.get(0)).getDbm();
                }
                List cellSignalStrengths4 = signalStrength.getCellSignalStrengths(CellSignalStrengthTdscdma.class);
                if (cellSignalStrengths4.size() > 0) {
                    return ((CellSignalStrengthTdscdma) cellSignalStrengths4.get(0)).getDbm();
                }
                List cellSignalStrengths5 = signalStrength.getCellSignalStrengths(CellSignalStrengthWcdma.class);
                if (cellSignalStrengths5.size() > 0) {
                    return ((CellSignalStrengthWcdma) cellSignalStrengths5.get(0)).getDbm();
                }
            }
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMobileSingalStrength: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public static Map<String, Integer> getNrSignalInfo(Context context) {
        HashMap map = new HashMap();
        SignalStrength signalStrength = getSignalStrength(context);
        if (signalStrength == null) {
            return map;
        }
        try {
            if (Build.VERSION.SDK_INT > 28) {
                List cellSignalStrengths = signalStrength.getCellSignalStrengths(CellSignalStrengthNr.class);
                if (cellSignalStrengths.size() > 0) {
                    map.put("nrDbm", Integer.valueOf(((CellSignalStrengthNr) cellSignalStrengths.get(0)).getDbm()));
                    map.put("nrCSIRsrp", Integer.valueOf(((CellSignalStrengthNr) cellSignalStrengths.get(0)).getCsiRsrp()));
                    map.put("nrCSIRsrq", Integer.valueOf(((CellSignalStrengthNr) cellSignalStrengths.get(0)).getCsiRsrq()));
                    map.put("nrCSISinr", Integer.valueOf(((CellSignalStrengthNr) cellSignalStrengths.get(0)).getCsiSinr()));
                    map.put("nrSSRsrp", Integer.valueOf(((CellSignalStrengthNr) cellSignalStrengths.get(0)).getSsRsrp()));
                    map.put("nrSSRsrq", Integer.valueOf(((CellSignalStrengthNr) cellSignalStrengths.get(0)).getSsRsrq()));
                    map.put("nrSSSinr", Integer.valueOf(((CellSignalStrengthNr) cellSignalStrengths.get(0)).getSsSinr()));
                    return map;
                }
            }
        } catch (Throwable th) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLteRssi: throwable:");
            sb.append(th.getClass());
            Logger.i(str, StringBuilderCache.release(sb));
        }
        return map;
    }

    public static boolean isChangeToConnected(NetworkInfo networkInfo, NetworkInfo networkInfo2) {
        if ((networkInfo == null || !networkInfo.isConnected()) && networkInfo2.isConnected()) {
            Logger.v(TAG, "Find network state changed to connected");
            return true;
        }
        return false;
    }

    public static boolean isConnectTypeChange(NetworkInfo networkInfo, NetworkInfo networkInfo2) {
        if (networkInfo != null && networkInfo.isConnected() && networkInfo2.isConnected() && getPrimaryNetworkType(networkInfo) != getPrimaryNetworkType(networkInfo2)) {
            Logger.v(TAG, "Find activity network changed");
            return true;
        }
        return false;
    }

    public static int getNetworkType(NetworkInfo networkInfo, Context context) {
        if (networkInfo != null && networkInfo.isConnected()) {
            int type = networkInfo.getType();
            if (1 == type || 13 == type) {
                return 1;
            }
            if (type != 0) {
                return 0;
            }
            int hwNetworkType = getHwNetworkType(context);
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getHwNetworkType return is: ");
            sb.append(hwNetworkType);
            Logger.v(str, StringBuilderCache.release(sb));
            if (hwNetworkType == 0) {
                hwNetworkType = networkInfo.getSubtype();
            }
            if (hwNetworkType != 20) {
                switch (hwNetworkType) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return 3;
                    case 13:
                        return 4;
                    default:
                        if (Build.VERSION.SDK_INT < 25) {
                            return 0;
                        }
                        if (hwNetworkType != 16) {
                            if (hwNetworkType != 17) {
                                return 0;
                            }
                            return 3;
                        }
                        return 2;
                }
            }
            return 5;
        }
        return -1;
    }

    public static int getInfoWithReflect(SignalStrength signalStrength, String str) {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                final Method declaredMethod = SignalStrength.class.getDeclaredMethod(str, new Class[0]);
                AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.framework.common.NetworkUtil.1
                    @Override // java.security.PrivilegedAction
                    public Object run() throws SecurityException {
                        declaredMethod.setAccessible(true);
                        return null;
                    }
                });
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, signalStrength, new Object[0])).intValue();
            }
            return UserPublishActiveness.INVALID_VALUE;
        } catch (IllegalAccessException unused) {
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" : cannot access");
            Logger.i(str2, StringBuilderCache.release(sb));
            return UserPublishActiveness.INVALID_VALUE;
        } catch (NoSuchMethodException unused2) {
            String str3 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" : function not found");
            Logger.i(str3, StringBuilderCache.release(sb2));
            return UserPublishActiveness.INVALID_VALUE;
        } catch (InvocationTargetException unused3) {
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append(" : InvocationTargetException");
            Logger.i(str4, StringBuilderCache.release(sb3));
            return UserPublishActiveness.INVALID_VALUE;
        } catch (Throwable th) {
            String str5 = TAG;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append(" : throwable:");
            sb4.append(th.getClass());
            Logger.i(str5, StringBuilderCache.release(sb4));
            return UserPublishActiveness.INVALID_VALUE;
        }
    }
}
