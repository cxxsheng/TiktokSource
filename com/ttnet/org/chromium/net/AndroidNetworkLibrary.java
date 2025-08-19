package com.ttnet.org.chromium.net;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.RouteInfo;
import android.net.TrafficStats;
import android.net.TransportInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ttnet.org.chromium.base.ApiCompatibilityUtils;
import com.ttnet.org.chromium.base.CollectionUtil;
import com.ttnet.org.chromium.base.ContextUtils;
import com.ttnet.org.chromium.base.compat.ApiHelperForM;
import com.ttnet.org.chromium.base.compat.ApiHelperForN;
import com.ttnet.org.chromium.base.compat.ApiHelperForP;
import com.ttnet.org.chromium.base.compat.ApiHelperForQ;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketImpl;
import java.net.URLConnection;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class AndroidNetworkLibrary {
    public static Boolean sHaveAccessLocationState;
    public static Boolean sHaveAccessNetworkState;
    public static Boolean sHaveAccessWifiState;

    public interface Natives {
        void onCellularAlwaysUp(boolean z, int i);
    }

    public static void android_net_ConnectivityManager_fork_by_transmit_requestNetwork(ConnectivityManager connectivityManager, NetworkRequest networkRequest, ConnectivityManager.NetworkCallback networkCallback) {
        if (networkCallback != null) {
            CallbackContextCarrier.captureAndSet(networkCallback);
        }
        connectivityManager.requestNetwork(networkRequest, networkCallback);
    }

    /* renamed from: com_ttnet_org_chromium_net_AndroidNetworkLibrary_-1622552045_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m1084x260be7b3(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1622552045);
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

    /* renamed from: com_ttnet_org_chromium_net_AndroidNetworkLibrary_-1894410260_android_telephony_TelephonyManager_getSimOperator, reason: not valid java name */
    public static String m1085x28cc19ee(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102021, telephonyManager)) {
            return telephonyManager.getSimOperator();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102021, telephonyManager, objArr)) {
            return telephonyManager.getSimOperator();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1894410260);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102021, "android/telephony/TelephonyManager", "getSimOperator", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getSimOperator();
    }

    /* renamed from: com_ttnet_org_chromium_net_AndroidNetworkLibrary_-841182280_java_net_NetworkInterface_getNetworkInterfaces, reason: not valid java name */
    public static Enumeration m1086xc3de12cc() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-841182280);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static List com_ttnet_org_chromium_net_AndroidNetworkLibrary_1115304668_android_net_wifi_WifiManager_getScanResults(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102300, wifiManager)) {
            return wifiManager.getScanResults();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102300, wifiManager, objArr)) {
            return wifiManager.getScanResults();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(1115304668);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102300, "android/net/wifi/WifiManager", "getScanResults", wifiManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102300, "android/net/wifi/WifiManager", "getScanResults", wifiManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ScanResult> scanResults = wifiManager.getScanResults();
        heliosApiHook.postInvoke(102300, "android/net/wifi/WifiManager", "getScanResults", wifiManager, objArr, scanResults, extraInfo, true);
        return scanResults;
    }

    public static DhcpInfo com_ttnet_org_chromium_net_AndroidNetworkLibrary_1645497984_android_net_wifi_WifiManager_getDhcpInfo(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102312, wifiManager)) {
            return wifiManager.getDhcpInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102312, wifiManager, objArr)) {
            return wifiManager.getDhcpInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/net/DhcpInfo;");
        extraInfo.setHashTokenValue(1645497984);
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

    public static String getWifiSSID() {
        return "";
    }

    public static class NetworkSecurityPolicyProxy {
        public static NetworkSecurityPolicyProxy sInstance = new NetworkSecurityPolicyProxy();

        public static NetworkSecurityPolicyProxy getInstance() {
            return sInstance;
        }

        public boolean isCleartextTrafficPermitted() {
            return ApiHelperForM.isCleartextTrafficPermitted();
        }

        public static void setInstanceForTesting(NetworkSecurityPolicyProxy networkSecurityPolicyProxy) {
            sInstance = networkSecurityPolicyProxy;
        }

        public boolean isCleartextTrafficPermitted(String str) {
            if (Build.VERSION.SDK_INT < 24) {
                return isCleartextTrafficPermitted();
            }
            return ApiHelperForN.isCleartextTrafficPermitted(str);
        }
    }

    public static void clearTestRootCertificates() {
        X509Util.clearTestRootCertificates();
    }

    public static class SocketFd extends Socket {

        public static class SocketImplFd extends SocketImpl {
            @Override // java.net.SocketImpl
            public void close() {
            }

            @Override // java.net.SocketImpl
            public void create(boolean z) {
            }

            @Override // java.net.SocketImpl
            public int available() {
                throw new RuntimeException("accept not implemented");
            }

            @Override // java.net.SocketImpl
            public InputStream getInputStream() {
                throw new RuntimeException("getInputStream not implemented");
            }

            @Override // java.net.SocketImpl
            public OutputStream getOutputStream() {
                throw new RuntimeException("getOutputStream not implemented");
            }

            public SocketImplFd(FileDescriptor fileDescriptor) {
                ((SocketImpl) this).fd = fileDescriptor;
            }

            @Override // java.net.SocketImpl
            public void accept(SocketImpl socketImpl) {
                throw new RuntimeException("accept not implemented");
            }

            @Override // java.net.SocketOptions
            public Object getOption(int i) {
                throw new RuntimeException("getOption not implemented");
            }

            @Override // java.net.SocketImpl
            public void listen(int i) {
                throw new RuntimeException("listen not implemented");
            }

            @Override // java.net.SocketImpl
            public void sendUrgentData(int i) {
                throw new RuntimeException("sendUrgentData not implemented");
            }

            @Override // java.net.SocketImpl
            public void bind(InetAddress inetAddress, int i) {
                throw new RuntimeException("accept not implemented");
            }

            @Override // java.net.SocketImpl
            public void connect(SocketAddress socketAddress, int i) {
                throw new RuntimeException("connect not implemented");
            }

            @Override // java.net.SocketImpl
            public void connect(String str, int i) {
                throw new RuntimeException("connect not implemented");
            }

            @Override // java.net.SocketOptions
            public void setOption(int i, Object obj) {
                throw new RuntimeException("setOption not implemented");
            }

            @Override // java.net.SocketImpl
            public void connect(InetAddress inetAddress, int i) {
                throw new RuntimeException("connect not implemented");
            }
        }

        public SocketFd(FileDescriptor fileDescriptor) {
            super(new SocketImplFd(fileDescriptor));
        }
    }

    public static DnsStatus getCurrentDnsStatus() {
        return getDnsStatus(null);
    }

    /* loaded from: classes54.dex */
    public static class SetFileDescriptor {
        public static final Method sFileDescriptorSetInt;

        static {
            try {
                sFileDescriptorSetInt = FileDescriptor.class.getMethod("setInt$", Integer.TYPE);
            } catch (NoSuchMethodException | SecurityException e) {
                throw new RuntimeException("Unable to get FileDescriptor.setInt$", e);
            }
        }

        public static FileDescriptor createWithFd(int i) {
            try {
                FileDescriptor fileDescriptor = new FileDescriptor();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sFileDescriptorSetInt, fileDescriptor, new Object[]{Integer.valueOf(i)});
                return fileDescriptor;
            } catch (IllegalAccessException e) {
                throw new RuntimeException("FileDescriptor.setInt$() failed", e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException("FileDescriptor.setInt$() failed", e2);
            }
        }
    }

    public static boolean haveAccessNetworkState() {
        if (sHaveAccessNetworkState == null) {
            sHaveAccessNetworkState = Boolean.valueOf(hasPermission(ContextUtils.getApplicationContext(), "android.permission.ACCESS_NETWORK_STATE"));
        }
        return sHaveAccessNetworkState.booleanValue();
    }

    public static boolean haveAccessWifiState() {
        if (sHaveAccessWifiState == null) {
            sHaveAccessWifiState = Boolean.valueOf(hasPermission(ContextUtils.getApplicationContext(), "android.permission.ACCESS_WIFI_STATE"));
        }
        return sHaveAccessWifiState.booleanValue();
    }

    public static boolean reportBadDefaultNetwork() {
        ConnectivityManager connectivityManager = (ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        ApiHelperForM.reportNetworkConnectivity(connectivityManager, null, false);
        return true;
    }

    public static boolean checkIsVpnOn() {
        ConnectivityManager connectivityManager = (ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        Network[] allNetworks = connectivityManager.getAllNetworks();
        for (int i = 0; i < allNetworks.length; i++) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getNetworkInfo(connectivityManager, allNetworks[i]).isConnected() && connectivityManager.getNetworkCapabilities(allNetworks[i]).hasTransport(4)) {
                return true;
            }
        }
        return false;
    }

    public static int getCurrentAccessPointChannel() {
        if (TTAppSecurityManager.getInstance().isTTPRestrictionEnabled()) {
            return frequencyToChannel(TTAppSecurityManager.getInstance().getWifiFrequency());
        }
        WifiInfo wifiInfo = getWifiInfo();
        if (wifiInfo == null) {
            return -1;
        }
        return frequencyToChannel(wifiInfo.getFrequency());
    }

    public static int[] getDhcpInfo() {
        DhcpInfo dhcpInfoCom_ttnet_org_chromium_net_AndroidNetworkLibrary_1645497984_android_net_wifi_WifiManager_getDhcpInfo;
        if (TTAppSecurityManager.getInstance().isUserPrivacyRestrictionEnabled()) {
            return new int[0];
        }
        try {
            WifiManager wifiManager = (WifiManager) ContextUtils.getApplicationContext().getSystemService("wifi");
            if (wifiManager != null && (dhcpInfoCom_ttnet_org_chromium_net_AndroidNetworkLibrary_1645497984_android_net_wifi_WifiManager_getDhcpInfo = com_ttnet_org_chromium_net_AndroidNetworkLibrary_1645497984_android_net_wifi_WifiManager_getDhcpInfo(wifiManager)) != null) {
                return new int[]{dhcpInfoCom_ttnet_org_chromium_net_AndroidNetworkLibrary_1645497984_android_net_wifi_WifiManager_getDhcpInfo.ipAddress, dhcpInfoCom_ttnet_org_chromium_net_AndroidNetworkLibrary_1645497984_android_net_wifi_WifiManager_getDhcpInfo.gateway};
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return new int[0];
    }

    public static boolean getIsCaptivePortal() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null || (activeNetwork = ApiHelperForM.getActiveNetwork(connectivityManager)) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(17)) {
            return false;
        }
        return true;
    }

    public static String getNetworkOperator() {
        if (TTAppSecurityManager.getInstance().isTTPRestrictionEnabled()) {
            return TTAppSecurityManager.getInstance().getNetworkOperator();
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) ContextUtils.getApplicationContext().getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            return telephonyManager.getNetworkOperator();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static String getSimOperator() {
        if (TTAppSecurityManager.getInstance().isTTPRestrictionEnabled()) {
            return TTAppSecurityManager.getInstance().getSimOperator();
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) ContextUtils.getApplicationContext().getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            return m1085x28cc19ee(telephonyManager);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static boolean haveOnlyLoopbackAddresses() {
        try {
            Enumeration enumerationM1086xc3de12cc = m1086xc3de12cc();
            if (enumerationM1086xc3de12cc == null) {
                return false;
            }
            while (enumerationM1086xc3de12cc.hasMoreElements()) {
                NetworkInterface networkInterface = (NetworkInterface) enumerationM1086xc3de12cc.nextElement();
                if (networkInterface.isUp() && !networkInterface.isLoopback()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void alwaysUpCellularOnThreadPool() {
        final ConnectivityManager connectivityManager = (ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null) {
            AndroidNetworkLibraryJni.get().onCellularAlwaysUp(false, 7);
            return;
        }
        try {
            android_net_ConnectivityManager_fork_by_transmit_requestNetwork(connectivityManager, new NetworkRequest.Builder().addCapability(12).addTransportType(0).build(), new ConnectivityManager.NetworkCallback() { // from class: com.ttnet.org.chromium.net.AndroidNetworkLibrary.1
                public AsyncContext _async_context;

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        com_ttnet_org_chromium_net_AndroidNetworkLibrary$1_fork_by_transmit_onAvailable(network);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public void com_ttnet_org_chromium_net_AndroidNetworkLibrary$1_fork_by_transmit_onAvailable(Network network) {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(0) && networkCapabilities.hasCapability(12)) {
                        AndroidNetworkLibraryJni.get().onCellularAlwaysUp(true, -1);
                    } else {
                        AndroidNetworkLibraryJni.get().onCellularAlwaysUp(false, 8);
                    }
                }
            });
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            AndroidNetworkLibraryJni.get().onCellularAlwaysUp(false, 9);
        }
    }

    public static int[] getAllAccessPointChannels() {
        if (haveAccessLocationState() && haveAccessWifiState()) {
            WifiManager wifiManager = (WifiManager) ContextUtils.getApplicationContext().getSystemService("wifi");
            if (wifiManager == null) {
                return new int[0];
            }
            List listCom_ttnet_org_chromium_net_AndroidNetworkLibrary_1115304668_android_net_wifi_WifiManager_getScanResults = com_ttnet_org_chromium_net_AndroidNetworkLibrary_1115304668_android_net_wifi_WifiManager_getScanResults(wifiManager);
            if (listCom_ttnet_org_chromium_net_AndroidNetworkLibrary_1115304668_android_net_wifi_WifiManager_getScanResults != null && !listCom_ttnet_org_chromium_net_AndroidNetworkLibrary_1115304668_android_net_wifi_WifiManager_getScanResults.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator it = listCom_ttnet_org_chromium_net_AndroidNetworkLibrary_1115304668_android_net_wifi_WifiManager_getScanResults.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(frequencyToChannel(((ScanResult) it.next()).frequency)));
                }
                return CollectionUtil.integerListToIntArray(arrayList);
            }
            return new int[0];
        }
        return new int[0];
    }

    public static WifiInfo getWifiInfo() {
        TransportInfo transportInfo;
        if (haveAccessWifiState()) {
            if (Build.VERSION.SDK_INT >= 31) {
                ConnectivityManager connectivityManager = (ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity");
                for (Network network : connectivityManager.getAllNetworks()) {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(1) && (transportInfo = ApiHelperForQ.getTransportInfo(networkCapabilities)) != null && (transportInfo instanceof WifiInfo)) {
                        return (WifiInfo) transportInfo;
                    }
                }
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo((WifiManager) ContextUtils.getApplicationContext().getSystemService("wifi"));
        }
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(ContextUtils.getApplicationContext(), null, new IntentFilter("android.net.wifi.STATE_CHANGE"));
        if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver == null) {
            return null;
        }
        return (WifiInfo) intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getParcelableExtra("wifiInfo");
    }

    public static boolean haveAccessLocationState() {
        boolean z;
        if (sHaveAccessLocationState == null) {
            if (Build.VERSION.SDK_INT >= 29) {
                sHaveAccessLocationState = Boolean.valueOf(hasPermission(ContextUtils.getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION"));
            } else {
                if (!hasPermission(ContextUtils.getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") && !hasPermission(ContextUtils.getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION")) {
                    z = false;
                } else {
                    z = true;
                }
                sHaveAccessLocationState = Boolean.valueOf(z);
            }
        }
        return sHaveAccessLocationState.booleanValue();
    }

    public static String[][] getAllRouteInfo() {
        if (!haveAccessNetworkState()) {
            return null;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity");
            if (connectivityManager == null) {
                return null;
            }
            Network[] allNetworks = connectivityManager.getAllNetworks();
            ArrayList arrayList = new ArrayList();
            for (Network network : allNetworks) {
                LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
                if (linkProperties != null) {
                    for (RouteInfo routeInfo : linkProperties.getRoutes()) {
                        String[] strArr = new String[4];
                        if (routeInfo.getDestination() != null) {
                            strArr[0] = m1084x260be7b3(routeInfo.getDestination().getAddress());
                            strArr[1] = Integer.toString(routeInfo.getDestination().getPrefixLength());
                        }
                        if (routeInfo.getGateway() != null) {
                            strArr[2] = m1084x260be7b3(routeInfo.getGateway());
                        }
                        strArr[3] = routeInfo.getInterface();
                        arrayList.add(strArr);
                    }
                }
            }
            return (String[][]) arrayList.toArray((String[][]) Array.newInstance((Class<?>) String.class, 0, 0));
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static void addTestRootCertificate(byte[] bArr) {
        X509Util.addTestRootCertificate(bArr);
    }

    public static DnsStatus getDnsStatusForNetwork(long j) {
        try {
            return getDnsStatus(Network.fromNetworkHandle(j));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static String getMimeTypeFromExtension(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("foo.");
        sb.append(str);
        return URLConnection.guessContentTypeFromName(StringBuilderCache.release(sb));
    }

    public static boolean isCleartextPermitted(String str) {
        try {
            return NetworkSecurityPolicyProxy.getInstance().isCleartextTrafficPermitted(str);
        } catch (IllegalArgumentException unused) {
            return NetworkSecurityPolicyProxy.getInstance().isCleartextTrafficPermitted();
        }
    }

    public static void setWifiEnabled(boolean z) {
        ((WifiManager) ContextUtils.getApplicationContext().getSystemService("wifi")).setWifiEnabled(z);
    }

    public static int frequencyToChannel(int i) {
        if (i == 2484) {
            return 14;
        }
        if (i < 2484) {
            return (i - 2407) / 5;
        }
        if (i >= 4910) {
            if (i <= 4980) {
                return (i - 4000) / 5;
            }
            if (i >= 5925) {
                if (i == 5935) {
                    return 2;
                }
                if (i <= 45000) {
                    return (i - 5950) / 5;
                }
                if (i >= 58320 && i <= 70200) {
                    return (i - 56160) / 2160;
                }
                return -1;
            }
        }
        return (i - 5000) / 5;
    }

    public static DnsStatus getDnsStatus(Network network) {
        ConnectivityManager connectivityManager;
        if (!haveAccessNetworkState() || (connectivityManager = (ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity")) == null) {
            return null;
        }
        if (network == null && (network = ApiHelperForM.getActiveNetwork(connectivityManager)) == null) {
            return null;
        }
        try {
            LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
            if (linkProperties == null) {
                return null;
            }
            List<InetAddress> dnsServers = linkProperties.getDnsServers();
            String domains = linkProperties.getDomains();
            if (Build.VERSION.SDK_INT >= 28) {
                return new DnsStatus(dnsServers, ApiHelperForP.isPrivateDnsActive(linkProperties), ApiHelperForP.getPrivateDnsServerName(linkProperties), domains);
            }
            return new DnsStatus(dnsServers, false, "", domains);
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static int getWifiSignalLevel(int i) {
        int intExtra;
        int iCalculateSignalLevel;
        if (ContextUtils.getApplicationContext() == null || ContextUtils.getApplicationContext().getContentResolver() == null) {
            return -1;
        }
        if (TTAppSecurityManager.getInstance().isTTPRestrictionEnabled()) {
            intExtra = TTAppSecurityManager.getInstance().getWifiRssi();
        } else if (haveAccessWifiState()) {
            WifiInfo wifiInfo = getWifiInfo();
            if (wifiInfo == null) {
                return -1;
            }
            intExtra = wifiInfo.getRssi();
        } else {
            try {
                Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(ContextUtils.getApplicationContext(), null, new IntentFilter("android.net.wifi.RSSI_CHANGED"));
                if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver == null) {
                    return -1;
                }
                intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("newRssi", Integer.MIN_VALUE);
            } catch (IllegalArgumentException unused) {
            }
        }
        if (intExtra == Integer.MIN_VALUE || (iCalculateSignalLevel = WifiManager.calculateSignalLevel(intExtra, i)) < 0 || iCalculateSignalLevel >= i) {
            return -1;
        }
        return iCalculateSignalLevel;
    }

    public static boolean hasPermission(Context context, String str) {
        if (ApiCompatibilityUtils.checkPermission(context, str, Process.myPid(), Process.myUid()) == 0) {
            return true;
        }
        return false;
    }

    public static AndroidCertVerifyResult verifyServerCertificates(byte[][] bArr, String str, String str2) {
        try {
            return X509Util.verifyServerCertificates(bArr, str, str2);
        } catch (IllegalArgumentException unused) {
            return new AndroidCertVerifyResult(-1);
        } catch (KeyStoreException unused2) {
            return new AndroidCertVerifyResult(-1);
        } catch (NoSuchAlgorithmException unused3) {
            return new AndroidCertVerifyResult(-1);
        }
    }

    public static void tagSocket(int i, int i2, int i3) throws IOException {
        int threadStatsTag = TrafficStats.getThreadStatsTag();
        if (i3 != threadStatsTag) {
            TrafficStats.setThreadStatsTag(i3);
        }
        if (i2 != -1) {
            ThreadStatsUid.set(i2);
        }
        ParcelFileDescriptor parcelFileDescriptorAdoptFd = ParcelFileDescriptor.adoptFd(i);
        SocketFd socketFd = new SocketFd(parcelFileDescriptorAdoptFd.getFileDescriptor());
        TrafficStats.tagSocket(socketFd);
        socketFd.close();
        parcelFileDescriptorAdoptFd.detachFd();
        if (i3 != threadStatsTag) {
            TrafficStats.setThreadStatsTag(threadStatsTag);
        }
        if (i2 != -1) {
            ThreadStatsUid.clear();
        }
    }
}
