package com.bytedance.ott.cast.utils.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.cast.entity.log.CastLoggerManager;
import com.bytedance.ott.cast.entity.utils.encrypt.Sha256Util;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class CastNetUtils {
    public static final CastNetUtils INSTANCE = new CastNetUtils();
    public static long LIZ;
    public static long LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static String LJ;
    public static ConnectivityManager LJFF;
    public static WifiManager LJI;
    public static boolean LJII;
    public static long LJIIIIZZ;
    public static Method LJIIIZ;

    public static DhcpInfo LIZ(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102312, wifiManager)) {
            return wifiManager.getDhcpInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102312, wifiManager, objArr)) {
            return wifiManager.getDhcpInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/net/DhcpInfo;");
        extraInfo.setHashTokenValue(-1819063869);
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

    public static DhcpInfo LIZIZ(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102312, wifiManager)) {
            return wifiManager.getDhcpInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102312, wifiManager, objArr)) {
            return wifiManager.getDhcpInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/net/DhcpInfo;");
        extraInfo.setHashTokenValue(-398300450);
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

    public static Enumeration LIZJ() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1586743156);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static String LIZLLL(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(101000, wifiInfo)) {
            return wifiInfo.getSSID();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101000, wifiInfo, objArr)) {
            return wifiInfo.getSSID();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(497859923);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101000, "android/net/wifi/WifiInfo", "getSSID", wifiInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101000, "android/net/wifi/WifiInfo", "getSSID", wifiInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String ssid = wifiInfo.getSSID();
        heliosApiHook.postInvoke(101000, "android/net/wifi/WifiInfo", "getSSID", wifiInfo, objArr, ssid, extraInfo, true);
        return ssid;
    }

    public static DhcpInfo LJ(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102312, wifiManager)) {
            return wifiManager.getDhcpInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102312, wifiManager, objArr)) {
            return wifiManager.getDhcpInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/net/DhcpInfo;");
        extraInfo.setHashTokenValue(666338273);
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

    public final boolean isUsingVpn() {
        if (SystemClock.uptimeMillis() - LJIIIIZZ < LivePhotoEditExperiments.DEFAULT) {
            return LJII;
        }
        LJIIIIZZ = SystemClock.uptimeMillis();
        try {
            if (LIZJ() != null) {
                ArrayList list = Collections.list(LIZJ());
                Intrinsics.checkExpressionValueIsNotNull(list, "Collections.list(Network…e.getNetworkInterfaces())");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    NetworkInterface networkInterface = (NetworkInterface) it.next();
                    if (TextUtils.equals("tun0", networkInterface.getName()) || TextUtils.equals("ppp0", networkInterface.getName())) {
                        LJII = true;
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ott.cas.ut.ne.CastNetUtils", "isUsingVpn", "java/lang/Throwable", ProfileManager.VERSION);
            CastLoggerManager.INSTANCE.d("NetUtils", "isVpnInUse e : " + th);
        }
        LJII = false;
        return false;
    }

    public final String getNetworkEventType(Context context) {
        if (isWifi(context)) {
            return "wifi";
        }
        if (isNetworkConnected(context)) {
            return "mobile";
        }
        return "off_line";
    }

    public final int getIpAddress(Context context) {
        DhcpInfo dhcpInfoLIZIZ;
        int i = 0;
        if (context != null) {
            try {
                Object systemService = context.getApplicationContext().getSystemService("wifi");
                if (!(systemService instanceof WifiManager)) {
                    systemService = null;
                }
                WifiManager wifiManager = (WifiManager) systemService;
                if (wifiManager != null && (dhcpInfoLIZIZ = LIZIZ(wifiManager)) != null) {
                    i = dhcpInfoLIZIZ.ipAddress;
                    return i;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ott.cas.ut.ne.CastNetUtils", "getIpAddress", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return i;
    }

    public final int getNetMaskInt(Context context) {
        DhcpInfo dhcpInfoLIZ;
        int i = 0;
        if (context != null) {
            try {
                Object systemService = context.getApplicationContext().getSystemService("wifi");
                if (!(systemService instanceof WifiManager)) {
                    systemService = null;
                }
                WifiManager wifiManager = (WifiManager) systemService;
                if (wifiManager != null && (dhcpInfoLIZ = LIZ(wifiManager)) != null) {
                    i = dhcpInfoLIZ.netmask;
                    return i;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ott.cas.ut.ne.CastNetUtils", "getNetMaskInt", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return i;
    }

    public final boolean isNetworkConnected(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        if (context != null) {
            try {
                Object systemService = context.getSystemService("connectivity");
                if (!(systemService instanceof ConnectivityManager)) {
                    systemService = null;
                }
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                if (connectivityManager == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) == null) {
                    return false;
                }
                return networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ott.cas.ut.ne.CastNetUtils", "isNetworkConnected", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public final String getNetMask(Context context) {
        DhcpInfo dhcpInfoLJ;
        Object obj = null;
        if (context == null) {
            return null;
        }
        int i = 0;
        try {
            Object systemService = context.getApplicationContext().getSystemService("wifi");
            if (systemService instanceof WifiManager) {
                obj = systemService;
            }
            WifiManager wifiManager = (WifiManager) obj;
            if (wifiManager != null && (dhcpInfoLJ = LJ(wifiManager)) != null) {
                i = dhcpInfoLJ.netmask;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ott.cas.ut.ne.CastNetUtils", "getNetMask", "java/lang/Throwable", ProfileManager.VERSION);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(i & 255));
        sb.append(".");
        sb.append((i >> 8) & 255);
        sb.append(".");
        sb.append((i >> 16) & 255);
        sb.append(".");
        sb.append((i >> 24) & 255);
        return StringBuilderCache.release(sb);
    }

    public final WifiInfo getWifiInfo(Context context) {
        Context applicationContext;
        WifiInfo wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo;
        NetworkInfo.State state;
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            try {
                if (LJI == null) {
                    Object systemService = applicationContext.getSystemService("wifi");
                    if (!(systemService instanceof WifiManager)) {
                        systemService = null;
                    }
                    LJI = (WifiManager) systemService;
                }
                WifiManager wifiManager = LJI;
                if (wifiManager != null && (wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(wifiManager)) != null) {
                    if (LJFF == null) {
                        Object systemService2 = applicationContext.getSystemService("connectivity");
                        if (!(systemService2 instanceof ConnectivityManager)) {
                            systemService2 = null;
                        }
                        LJFF = (ConnectivityManager) systemService2;
                    }
                    ConnectivityManager connectivityManager = LJFF;
                    if (connectivityManager != null) {
                        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, 1);
                        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo != null) {
                            state = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo.getState();
                        } else {
                            state = null;
                        }
                        if (state == NetworkInfo.State.CONNECTED) {
                            if (LIZLLL(wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo) != null) {
                                return wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo;
                            }
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ott.cas.ut.ne.CastNetUtils", "gwifi", "java/lang/Throwable", ProfileManager.VERSION);
                CastLoggerManager.INSTANCE.d("NetUtils", th.toString());
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isWifi(android.content.Context r8) {
        /*
            r7 = this;
            r6 = 0
            if (r8 == 0) goto L60
            java.lang.String r5 = "current net type is "
            java.lang.String r0 = "connectivity"
            java.lang.Object r1 = r8.getSystemService(r0)     // Catch: java.lang.Throwable -> L3f
            boolean r0 = r1 instanceof android.net.ConnectivityManager     // Catch: java.lang.Throwable -> L3f
            if (r0 != 0) goto L10
            r1 = 0
        L10:
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L4b
            android.net.NetworkInfo r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(r1)     // Catch: java.lang.Throwable -> L3f
            if (r4 == 0) goto L4b
            com.bytedance.ott.cast.entity.log.CastLoggerManager r3 = com.bytedance.ott.cast.entity.log.CastLoggerManager.INSTANCE     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = "NetUtils"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L3f
            int r0 = r4.getType()     // Catch: java.lang.Throwable -> L3f
            r1.append(r0)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L3f
            r3.d(r2, r0)     // Catch: java.lang.Throwable -> L3f
            boolean r0 = r4.isAvailable()     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L4b
            int r1 = r4.getType()     // Catch: java.lang.Throwable -> L3f
            r0 = 1
            if (r1 == r0) goto L5f
            goto L4b
        L3f:
            r4 = move-exception
            java.lang.String r3 = "c.b.ott.cas.ut.ne.CastNetUtils"
            java.lang.String r2 = "getNetType"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L4b:
            com.bytedance.ott.cast.entity.utils.context.SettingContext r0 = com.bytedance.ott.cast.entity.utils.context.SettingContext.INSTANCE
            boolean r0 = r0.enableCastJudgeHotspot()
            if (r0 == 0) goto L60
            boolean r0 = r7.isNetworkConnected(r8)
            if (r0 == 0) goto L60
            boolean r0 = r7.isWifiAp(r8)
            if (r0 == 0) goto L60
        L5f:
            r6 = 1
        L60:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ott.cast.utils.net.CastNetUtils.isWifi(android.content.Context):boolean");
    }

    public final boolean isWifiAp(Context context) throws NoSuchMethodException, SecurityException {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        if (context != null) {
            try {
                Object systemService = context.getApplicationContext().getSystemService("wifi");
                if (!(systemService instanceof WifiManager)) {
                    systemService = null;
                }
                WifiManager wifiManager = (WifiManager) systemService;
                if (wifiManager == null) {
                    return false;
                }
                if (LJIIIZ == null) {
                    Method declaredMethod = wifiManager.getClass().getDeclaredMethod("isWifiApEnabled", new Class[0]);
                    LJIIIZ = declaredMethod;
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(true);
                    }
                }
                Method method = LJIIIZ;
                if (method != null && (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, wifiManager, new Object[0])) != null) {
                    if (((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue()) {
                        return true;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.cas.ut.ne.CastNetUtils", "isWifiAp", "java/lang/Exception", ProfileManager.VERSION);
                CastLoggerManager.INSTANCE.d("NetUtils", "isWifiAp e : " + e);
            }
        }
        return false;
    }

    public final int stringIp2IntIp(String str) {
        int i = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 4) {
                return 0;
            }
            i = 0 + (Integer.parseInt((String) listSplit$default.get(0)) << 24) + (Integer.parseInt((String) listSplit$default.get(1)) << 16) + (Integer.parseInt((String) listSplit$default.get(2)) << 8) + Integer.parseInt((String) listSplit$default.get(3));
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ott.cas.ut.ne.CastNetUtils", "stringIp2IntIp", "java/lang/Exception", ProfileManager.VERSION);
            CastLoggerManager castLoggerManager = CastLoggerManager.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception ip: ");
            sb.append(str);
            castLoggerManager.e("stringIp2IntIp", StringBuilderCache.release(sb));
            return i;
        }
    }

    public final String getWifiMacAddressEncrypt(Context context, Boolean bool) {
        String string = null;
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return null;
        }
        if (LIZLLL == null) {
            String wifiMacAddress = getWifiMacAddress(context, bool, false);
            Sha256Util.LIZ.getClass();
            if (wifiMacAddress != null) {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(charsetName)");
                    byte[] bytes = wifiMacAddress.getBytes(charsetForName);
                    Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                    messageDigest.update(bytes);
                    byte[] bArrDigest = messageDigest.digest();
                    Intrinsics.checkExpressionValueIsNotNull(bArrDigest, "messageDigest.digest()");
                    if (bArrDigest.length > 0) {
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            String hexString = Integer.toHexString((byte) (b & ((byte) 255)));
                            Intrinsics.checkExpressionValueIsNotNull(hexString, "Integer.toHexString((it …(0xFF).toByte()).toInt())");
                            if (hexString.length() == 1) {
                                sb.append("0");
                            }
                            sb.append(hexString);
                        }
                        string = sb.toString();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ott.cas.ent1.ut.enc2.Sha256Util", "getSHA256", "java/lang/Throwable", ProfileManager.VERSION);
                    CastLoggerManager.INSTANCE.e("Sha256Util", "getSHA256 failed, e: " + th);
                }
            }
            LIZLLL = string;
        }
        return LIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getWifiMacAddress(android.content.Context r11, java.lang.Boolean r12, boolean r13) {
        /*
            r10 = this;
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r5)
            r0 = r0 ^ 1
            r9 = 0
            if (r0 == 0) goto Lc
            return r9
        Lc:
            long r7 = android.os.SystemClock.uptimeMillis()
            if (r13 != 0) goto L30
            java.lang.String r6 = com.bytedance.ott.cast.utils.net.CastNetUtils.LIZJ
            if (r6 == 0) goto L22
            long r0 = com.bytedance.ott.cast.utils.net.CastNetUtils.LIZIZ
            long r3 = r7 - r0
            r0 = 300000(0x493e0, float:4.2039E-40)
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L30
        L22:
            if (r6 != 0) goto L7d
            long r0 = com.bytedance.ott.cast.utils.net.CastNetUtils.LIZIZ
            long r3 = r7 - r0
            r0 = 60000(0xea60, float:8.4078E-41)
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L7d
        L30:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r5)
            r0 = r0 ^ 1
            if (r0 != 0) goto L76
            com.bytedance.ott.cast.entity.log.CastLoggerManager r1 = com.bytedance.ott.cast.entity.log.CastLoggerManager.INSTANCE
            java.lang.String r0 = "NetUtils"
            java.lang.String r4 = "getWifiBSSID"
            r1.d(r0, r4)
            android.net.wifi.WifiInfo r5 = r10.getWifiInfo(r11)
            if (r5 == 0) goto L76
            boolean r0 = r5.getHiddenSSID()
            if (r0 != 0) goto L76
            java.lang.String r0 = "android.net.wifi.WifiInfo"
            java.lang.Class r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = "getBSSID"
            r2 = 0
            java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L6c
            java.lang.reflect.Method r1 = r3.getDeclaredMethod(r1, r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r5, r0)     // Catch: java.lang.Throwable -> L6c
            boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L67
            r1 = r9
        L67:
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L76
            goto L77
        L6c:
            r3 = move-exception
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ott.cas.ut.ne.CastNetUtils"
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r4, r0, r2)
        L76:
            r1 = r9
        L77:
            com.bytedance.ott.cast.utils.net.CastNetUtils.LIZJ = r1
            com.bytedance.ott.cast.utils.net.CastNetUtils.LIZLLL = r9
            com.bytedance.ott.cast.utils.net.CastNetUtils.LIZIZ = r7
        L7d:
            java.lang.String r0 = com.bytedance.ott.cast.utils.net.CastNetUtils.LIZJ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ott.cast.utils.net.CastNetUtils.getWifiMacAddress(android.content.Context, java.lang.Boolean, boolean):java.lang.String");
    }

    public final boolean isInSameLan(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            return false;
        }
        if (str == null) {
            Intrinsics.throwNpe();
        }
        int iStringIp2IntIp = stringIp2IntIp(str);
        if (str2 == null) {
            Intrinsics.throwNpe();
        }
        int iStringIp2IntIp2 = stringIp2IntIp(str2);
        if (str3 == null) {
            Intrinsics.throwNpe();
        }
        int iStringIp2IntIp3 = stringIp2IntIp(str3);
        if (str4 == null) {
            Intrinsics.throwNpe();
        }
        int iStringIp2IntIp4 = stringIp2IntIp(str4);
        if (iStringIp2IntIp == 0 || iStringIp2IntIp2 == 0 || iStringIp2IntIp3 == 0 || iStringIp2IntIp4 == 0 || (iStringIp2IntIp & iStringIp2IntIp2) != (iStringIp2IntIp3 & iStringIp2IntIp4)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getWifiName$default(com.bytedance.ott.cast.utils.net.CastNetUtils r17, android.content.Context r18, java.lang.Boolean r19, boolean r20, int r21, java.lang.Object r22) {
        /*
            r7 = r19
            r0 = r21 & 2
            if (r0 == 0) goto L8
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
        L8:
            r0 = r21 & 4
            r4 = 0
            if (r0 == 0) goto Lf
            r20 = 0
        Lf:
            r3 = r17
            r3.getClass()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            r0 = r0 ^ 1
            java.lang.String r13 = "unknown"
            if (r0 != 0) goto Ld5
            java.lang.String r0 = com.bytedance.ott.cast.utils.net.CastNetUtils.LJ
            long r11 = android.os.SystemClock.uptimeMillis()
            if (r20 != 0) goto L44
            if (r0 == 0) goto L38
            long r1 = com.bytedance.ott.cast.utils.net.CastNetUtils.LIZ
            long r9 = r11 - r1
            r1 = 300000(0x493e0, float:4.2039E-40)
            long r1 = (long) r1
            int r5 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r5 > 0) goto L44
            return r0
        L38:
            long r0 = com.bytedance.ott.cast.utils.net.CastNetUtils.LIZ
            long r5 = r11 - r0
            r0 = 60000(0xea60, float:8.4078E-41)
            long r1 = (long) r0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto Ld5
        L44:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            r0 = r0 ^ 1
            if (r0 != 0) goto Ld3
            r0 = r18
            android.net.wifi.WifiInfo r3 = r3.getWifiInfo(r0)
            if (r3 == 0) goto Ld3
            boolean r0 = r3.getHiddenSSID()
            if (r0 != 0) goto Ld3
            r1 = 101000(0x18a88, float:1.41531E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r3)
            if (r0 != 0) goto Lce
            java.lang.Object[] r2 = new java.lang.Object[r4]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r3, r2)
            if (r0 != 0) goto Lce
            com.bytedance.helios.statichook.api.HeliosApiHook r14 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r14.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r1 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r1.<init>(r4, r0)
            r0 = -1585496627(0xffffffffa17f3dcd, float:-8.6479153E-19)
            r1.setHashTokenValue(r0)
            r1.psm = r4
            r15 = 101000(0x18a88, float:1.41531E-40)
            java.lang.String r16 = "android/net/wifi/WifiInfo"
            java.lang.String r17 = "getSSID"
            java.lang.String r20 = "java.lang.String"
            r19 = r2
            r21 = r1
            r18 = r3
            com.bytedance.helios.statichook.api.Result r4 = r14.preInvoke(r15, r16, r17, r18, r19, r20, r21)
            boolean r0 = r4.isIntercept()
            if (r0 == 0) goto Lb8
            java.lang.String r16 = "android/net/wifi/WifiInfo"
            java.lang.String r17 = "getSSID"
            java.lang.Object r20 = r4.getReturnValue()
            r22 = 0
            r19 = r2
            r21 = r1
            r18 = r3
            r14.postInvoke(r15, r16, r17, r18, r19, r20, r21, r22)
            java.lang.Object r0 = r4.getReturnValue()
            java.lang.String r0 = (java.lang.String) r0
        Lb1:
            com.bytedance.ott.cast.utils.net.CastNetUtils.LJ = r0
            com.bytedance.ott.cast.utils.net.CastNetUtils.LIZ = r11
            if (r0 == 0) goto Ld5
            return r0
        Lb8:
            java.lang.String r0 = r3.getSSID()
            java.lang.String r16 = "android/net/wifi/WifiInfo"
            java.lang.String r17 = "getSSID"
            r22 = 1
            r19 = r2
            r20 = r0
            r21 = r1
            r18 = r3
            r14.postInvoke(r15, r16, r17, r18, r19, r20, r21, r22)
            goto Lb1
        Lce:
            java.lang.String r0 = r3.getSSID()
            goto Lb1
        Ld3:
            r0 = 0
            goto Lb1
        Ld5:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ott.cast.utils.net.CastNetUtils.getWifiName$default(com.bytedance.ott.cast.utils.net.CastNetUtils, android.content.Context, java.lang.Boolean, boolean, int, java.lang.Object):java.lang.String");
    }
}
