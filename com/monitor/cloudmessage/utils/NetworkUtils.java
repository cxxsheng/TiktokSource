package com.monitor.cloudmessage.utils;

import X.C01ZD;
import X.C0HRK;
import X.C1283360jON;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.RouteInfo;
import android.net.TrafficStats;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.IDeviceInfoBridge;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class NetworkUtils {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static IDeviceInfoBridge LJ;

    public static String LIZ(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1307088774);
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

    public static Enumeration LIZIZ(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-1307088774);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static String LIZJ(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-2087149435);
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

    public static String LIZLLL(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1942580125);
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

    public static String LJ(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(778540227);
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

    public enum NetworkType {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);

        public final int nativeInt;

        public int getValue() {
            return this.nativeInt;
        }

        NetworkType(int i) {
            this.nativeInt = i;
        }
    }

    public static IDeviceInfoBridge LJFF() {
        if (LJ == null) {
            LJ = (IDeviceInfoBridge) C1283360jON.LIZ(IDeviceInfoBridge.class);
        }
        return LJ;
    }

    public static String LJIIIZ() {
        IDeviceInfoBridge iDeviceInfoBridgeLJFF = LJFF();
        String strLIZ = "none";
        if (iDeviceInfoBridgeLJFF != null) {
            try {
                Enumeration<NetworkInterface> enumerationNetworkInterface_getNetworkInterfaces = iDeviceInfoBridgeLJFF.NetworkInterface_getNetworkInterfaces();
                while (enumerationNetworkInterface_getNetworkInterfaces.hasMoreElements()) {
                    NetworkInterface networkInterfaceNextElement = enumerationNetworkInterface_getNetworkInterfaces.nextElement();
                    String name = networkInterfaceNextElement.getName();
                    if (name != null && (TextUtils.equals(name.toLowerCase(), "eth0") || TextUtils.equals(name.toLowerCase(), "wlan0"))) {
                        Enumeration enumerationLIZIZ = LIZIZ(networkInterfaceNextElement);
                        while (enumerationLIZIZ.hasMoreElements()) {
                            InetAddress inetAddress = (InetAddress) enumerationLIZIZ.nextElement();
                            if ((inetAddress instanceof Inet4Address) && !inetAddress.isLoopbackAddress()) {
                                strLIZ = LIZ(inetAddress);
                            }
                        }
                    }
                }
            } catch (SocketException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return strLIZ;
    }

    public static boolean LJIIL(Context context) {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return false;
            }
            if (1 != networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String LJI(Context context) {
        context.getApplicationInfo();
        long totalRxBytes = TrafficStats.getTotalRxBytes() / 1024;
        if (totalRxBytes == -1) {
            return "UNSUPPORTED";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = ((totalRxBytes - LIZ) * 1000) / (jCurrentTimeMillis - LIZJ);
        LIZJ = jCurrentTimeMillis;
        LIZ = totalRxBytes;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(j));
        sb.append(" KB/s");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIJJI(Context context) {
        context.getApplicationInfo();
        long totalTxBytes = TrafficStats.getTotalTxBytes() / 1024;
        if (totalTxBytes == -1) {
            return "UNSUPPORTED";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = ((totalTxBytes - LIZIZ) * 1000) / (jCurrentTimeMillis - LIZLLL);
        LIZLLL = jCurrentTimeMillis;
        LIZIZ = totalTxBytes;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(j));
        sb.append(" KB/s");
        return StringBuilderCache.release(sb);
    }

    public static List<String> LJIILIIL(String str) throws UnknownHostException {
        ArrayList arrayList = new ArrayList();
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            if (allByName != null && allByName.length > 0) {
                for (InetAddress inetAddress : allByName) {
                    arrayList.add(LIZJ(inetAddress));
                }
            }
        } catch (UnknownHostException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return arrayList;
    }

    public static List<String> LJII(Context context) {
        ArrayList arrayList = new ArrayList();
        if (context != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager);
                for (Network network : connectivityManager.getAllNetworks()) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, network).getType() == networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) {
                        Iterator<RouteInfo> it = connectivityManager.getLinkProperties(network).getRoutes().iterator();
                        while (it.hasNext()) {
                            InetAddress gateway = it.next().getGateway();
                            if (gateway != null) {
                                arrayList.add(LIZLLL(gateway));
                            }
                        }
                    }
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return arrayList;
    }

    public static List<String> LJIIIIZZ(Context context) {
        ArrayList arrayList = new ArrayList();
        if (context != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager);
                for (Network network : connectivityManager.getAllNetworks()) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, network).getType() == networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) {
                        Iterator<InetAddress> it = connectivityManager.getLinkProperties(network).getDnsServers().iterator();
                        while (it.hasNext()) {
                            arrayList.add(LJ(it.next()));
                        }
                    }
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0015, B:9:0x001b, B:11:0x0020, B:13:0x0026, B:14:0x002e, B:16:0x0034, B:17:0x0037, B:18:0x003a, B:15:0x0031, B:19:0x003d, B:20:0x0040), top: B:46:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0067 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIJ(android.content.Context r3) {
        /*
            r2 = 1
            java.lang.String r0 = "connectivity"
            java.lang.Object r0 = r3.getSystemService(r0)     // Catch: java.lang.Throwable -> L43
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Throwable -> L43
            android.net.NetworkInfo r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(r0)     // Catch: java.lang.Throwable -> L43
            if (r1 == 0) goto L40
            boolean r0 = r1.isAvailable()     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L40
            int r0 = r1.getType()     // Catch: java.lang.Throwable -> L43
            if (r2 != r0) goto L1e
            com.monitor.cloudmessage.utils.NetworkUtils$NetworkType r0 = com.monitor.cloudmessage.utils.NetworkUtils.NetworkType.WIFI     // Catch: java.lang.Throwable -> L43
            goto L45
        L1e:
            if (r0 != 0) goto L3d
            com.bytedance.services.apm.api.IDeviceInfoBridge r0 = LJFF()     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L31
            com.bytedance.services.apm.api.IDeviceInfoBridge r0 = LJFF()     // Catch: java.lang.Throwable -> L43
            int r0 = r0.TelephonyManager_getNetworkType(r3)     // Catch: java.lang.Throwable -> L43
            switch(r0) {
                case 1: goto L3a;
                case 2: goto L3a;
                case 3: goto L37;
                case 4: goto L3a;
                case 5: goto L37;
                case 6: goto L37;
                case 7: goto L3a;
                case 8: goto L37;
                case 9: goto L37;
                case 10: goto L37;
                case 11: goto L3a;
                case 12: goto L37;
                case 13: goto L34;
                case 14: goto L37;
                case 15: goto L37;
                default: goto L31;
            }     // Catch: java.lang.Throwable -> L43
        L31:
            com.monitor.cloudmessage.utils.NetworkUtils$NetworkType r0 = com.monitor.cloudmessage.utils.NetworkUtils.NetworkType.MOBILE     // Catch: java.lang.Throwable -> L43
            goto L45
        L34:
            com.monitor.cloudmessage.utils.NetworkUtils$NetworkType r0 = com.monitor.cloudmessage.utils.NetworkUtils.NetworkType.MOBILE_4G     // Catch: java.lang.Throwable -> L43
            goto L45
        L37:
            com.monitor.cloudmessage.utils.NetworkUtils$NetworkType r0 = com.monitor.cloudmessage.utils.NetworkUtils.NetworkType.MOBILE_3G     // Catch: java.lang.Throwable -> L43
            goto L45
        L3a:
            com.monitor.cloudmessage.utils.NetworkUtils$NetworkType r0 = com.monitor.cloudmessage.utils.NetworkUtils.NetworkType.MOBILE_2G     // Catch: java.lang.Throwable -> L43
            goto L45
        L3d:
            com.monitor.cloudmessage.utils.NetworkUtils$NetworkType r0 = com.monitor.cloudmessage.utils.NetworkUtils.NetworkType.MOBILE     // Catch: java.lang.Throwable -> L43
            goto L45
        L40:
            com.monitor.cloudmessage.utils.NetworkUtils$NetworkType r0 = com.monitor.cloudmessage.utils.NetworkUtils.NetworkType.NONE     // Catch: java.lang.Throwable -> L43
            goto L45
        L43:
            com.monitor.cloudmessage.utils.NetworkUtils$NetworkType r0 = com.monitor.cloudmessage.utils.NetworkUtils.NetworkType.MOBILE
        L45:
            int[] r1 = X.C445220HRd.LIZ     // Catch: java.lang.Exception -> L6b
            int r0 = r0.ordinal()     // Catch: java.lang.Exception -> L6b
            r1 = r1[r0]     // Catch: java.lang.Exception -> L6b
            if (r1 == r2) goto L67
            r0 = 2
            if (r1 == r0) goto L64
            r0 = 3
            if (r1 == r0) goto L61
            r0 = 4
            if (r1 == r0) goto L5e
            r0 = 5
            if (r1 != r0) goto L6b
            java.lang.String r0 = "mobile"
            return r0
        L5e:
            java.lang.String r0 = "4g"
            return r0
        L61:
            java.lang.String r0 = "3g"
            return r0
        L64:
            java.lang.String r0 = "2g"
            return r0
        L67:
            java.lang.String r0 = "wifi"
            return r0
        L6b:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.monitor.cloudmessage.utils.NetworkUtils.LJIIJ(android.content.Context):java.lang.String");
    }

    public static boolean LJIILJJIL(String str, JSONObject jSONObject) throws Throwable {
        HttpURLConnection httpURLConnection;
        JSONObject jSONObject2 = new JSONObject();
        boolean z = false;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            String str2 = C0HRK.LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "Charset", "UTF-8");
            int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
            jSONObject2.put("statusCode", iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
            jSONObject2.put("header", C01ZD.LIZ(httpURLConnection.getHeaderFields()));
            jSONObject.put(str, jSONObject2);
            if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                z = true;
            }
            httpURLConnection.disconnect();
            return z;
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = httpURLConnection;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            try {
                jSONObject.put(str, e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return false;
            } catch (JSONException e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }
}
