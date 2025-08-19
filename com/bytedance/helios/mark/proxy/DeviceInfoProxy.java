package com.bytedance.helios.mark.proxy;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.device.info.BuildEntry;
import com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry;
import com.bytedance.bpea.entry.api.device.info.InetAddressEntry;
import com.bytedance.bpea.entry.api.device.info.NetworkInfoEntry;
import com.bytedance.bpea.entry.api.device.info.NetworkInterfaceEntry;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.bpea.entry.api.device.info.WifiInfoEntry;
import com.bytedance.bpea.entry.api.device.info.WifiManagerEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.JvmStatic;

/* loaded from: classes3.dex */
public final class DeviceInfoProxy {
    public static final DeviceInfoProxy INSTANCE = new DeviceInfoProxy();

    public static void android_telephony_TelephonyManager_fork_by_transmit_requestCellInfoUpdate(TelephonyManager telephonyManager, Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback) {
        if (cellInfoCallback != null) {
            CallbackContextCarrier.captureAndSet(cellInfoCallback);
        }
        com_bytedance_helios_mark_proxy_DeviceInfoProxy_98867_android_telephony_TelephonyManager_requestCellInfoUpdate(telephonyManager, executor, cellInfoCallback);
    }

    /* renamed from: com_bytedance_helios_mark_proxy_DeviceInfoProxy_-1071618873_android_os_Build_getSerial, reason: not valid java name */
    public static String m401xc9c20e59() {
        if (HeliosOptimize.shouldSkip(101200, Build.class)) {
            return Build.getSerial();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101200, Build.class, objArr)) {
            return Build.getSerial();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1071618873);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101200, "android/os/Build", "getSerial", Build.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101200, "android/os/Build", "getSerial", Build.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String serial = Build.getSerial();
        heliosApiHook.postInvoke(101200, "android/os/Build", "getSerial", Build.class, objArr, serial, extraInfo, true);
        return serial;
    }

    /* renamed from: com_bytedance_helios_mark_proxy_DeviceInfoProxy_-1130385142_android_net_wifi_WifiManager_startScan, reason: not valid java name */
    public static boolean m402xad9e24bf(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102302, wifiManager)) {
            return wifiManager.startScan();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102302, wifiManager, objArr)) {
            return wifiManager.startScan();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Z");
        extraInfo.setHashTokenValue(-1130385142);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102302, "android/net/wifi/WifiManager", "startScan", wifiManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : wifiManager.startScan();
    }

    /* renamed from: com_bytedance_helios_mark_proxy_DeviceInfoProxy_-1144739862_android_telephony_TelephonyManager_getSimCountryIso, reason: not valid java name */
    public static String m403xef12bff(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102023, telephonyManager)) {
            return telephonyManager.getSimCountryIso();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102023, telephonyManager, objArr)) {
            return telephonyManager.getSimCountryIso();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1144739862);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102023, "android/telephony/TelephonyManager", "getSimCountryIso", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getSimCountryIso();
    }

    /* renamed from: com_bytedance_helios_mark_proxy_DeviceInfoProxy_-1801621256_android_telephony_TelephonyManager_getSimSerialNumber, reason: not valid java name */
    public static String m404x324e8e1c(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(101400, telephonyManager)) {
            return telephonyManager.getSimSerialNumber();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101400, telephonyManager, objArr)) {
            return telephonyManager.getSimSerialNumber();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1801621256);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101400, "android/telephony/TelephonyManager", "getSimSerialNumber", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101400, "android/telephony/TelephonyManager", "getSimSerialNumber", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String simSerialNumber = telephonyManager.getSimSerialNumber();
        heliosApiHook.postInvoke(101400, "android/telephony/TelephonyManager", "getSimSerialNumber", telephonyManager, objArr, simSerialNumber, extraInfo, true);
        return simSerialNumber;
    }

    /* renamed from: com_bytedance_helios_mark_proxy_DeviceInfoProxy_-2000057597_java_net_NetworkInterface_getHardwareAddress, reason: not valid java name */
    public static byte[] m405x6be60d87(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(101701, networkInterface)) {
            return networkInterface.getHardwareAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101701, networkInterface, objArr)) {
            return networkInterface.getHardwareAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
        extraInfo.setHashTokenValue(-2000057597);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101701, "java/net/NetworkInterface", "getHardwareAddress", networkInterface, objArr, "byte[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (byte[]) resultPreInvoke.getReturnValue() : networkInterface.getHardwareAddress();
    }

    /* renamed from: com_bytedance_helios_mark_proxy_DeviceInfoProxy_-2097301474_android_telephony_TelephonyManager_getCellLocation, reason: not valid java name */
    public static CellLocation m406xa121b4bc(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(100900, telephonyManager)) {
            return telephonyManager.getCellLocation();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100900, telephonyManager, objArr)) {
            return telephonyManager.getCellLocation();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/telephony/CellLocation;");
        extraInfo.setHashTokenValue(-2097301474);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100900, "android/telephony/TelephonyManager", "getCellLocation", telephonyManager, objArr, "android.telephony.CellLocation", extraInfo);
        return resultPreInvoke.isIntercept() ? (CellLocation) resultPreInvoke.getReturnValue() : telephonyManager.getCellLocation();
    }

    /* renamed from: com_bytedance_helios_mark_proxy_DeviceInfoProxy_-245851716_android_telephony_TelephonyManager_getAllCellInfo, reason: not valid java name */
    public static List m407x73917d46(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(100909, telephonyManager)) {
            return telephonyManager.getAllCellInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100909, telephonyManager, objArr)) {
            return telephonyManager.getAllCellInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-245851716);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100909, "android/telephony/TelephonyManager", "getAllCellInfo", telephonyManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : telephonyManager.getAllCellInfo();
    }

    /* renamed from: com_bytedance_helios_mark_proxy_DeviceInfoProxy_-28150335_android_telephony_TelephonyManager_getNetworkOperatorName, reason: not valid java name */
    public static String m408x2e090b8e(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102047, telephonyManager)) {
            return telephonyManager.getNetworkOperatorName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102047, telephonyManager, objArr)) {
            return telephonyManager.getNetworkOperatorName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-28150335);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String networkOperatorName = telephonyManager.getNetworkOperatorName();
        heliosApiHook.postInvoke(102047, "android/telephony/TelephonyManager", "getNetworkOperatorName", telephonyManager, objArr, networkOperatorName, extraInfo, true);
        return networkOperatorName;
    }

    /* renamed from: com_bytedance_helios_mark_proxy_DeviceInfoProxy_-351762706_android_telephony_TelephonyManager_getDeviceId, reason: not valid java name */
    public static String m409x4c0b5d1e(TelephonyManager telephonyManager, int i) {
        if (HeliosOptimize.shouldSkip(101600, telephonyManager)) {
            return telephonyManager.getDeviceId(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101600, telephonyManager, objArr)) {
            return telephonyManager.getDeviceId(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/lang/String;");
        extraInfo.setHashTokenValue(-351762706);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101600, "android/telephony/TelephonyManager", "getDeviceId", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getDeviceId(i);
    }

    /* renamed from: com_bytedance_helios_mark_proxy_DeviceInfoProxy_-744918843_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m410x406ee23f(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-744918843);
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

    /* renamed from: com_bytedance_helios_mark_proxy_DeviceInfoProxy_-751585982_android_net_wifi_WifiInfo_getSSID, reason: not valid java name */
    public static String m411xc1127abe(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(101000, wifiInfo)) {
            return wifiInfo.getSSID();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101000, wifiInfo, objArr)) {
            return wifiInfo.getSSID();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-751585982);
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

    public static String com_bytedance_helios_mark_proxy_DeviceInfoProxy_1107772684_android_net_wifi_WifiInfo_getMacAddress(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(101700, wifiInfo)) {
            return wifiInfo.getMacAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101700, wifiInfo, objArr)) {
            return wifiInfo.getMacAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1107772684);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101700, "android/net/wifi/WifiInfo", "getMacAddress", wifiInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101700, "android/net/wifi/WifiInfo", "getMacAddress", wifiInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String macAddress = wifiInfo.getMacAddress();
        heliosApiHook.postInvoke(101700, "android/net/wifi/WifiInfo", "getMacAddress", wifiInfo, objArr, macAddress, extraInfo, true);
        return macAddress;
    }

    public static Enumeration com_bytedance_helios_mark_proxy_DeviceInfoProxy_1257517771_java_net_NetworkInterface_getNetworkInterfaces() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1257517771);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static String com_bytedance_helios_mark_proxy_DeviceInfoProxy_1272473240_android_net_wifi_WifiInfo_getBSSID(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(101100, wifiInfo)) {
            return wifiInfo.getBSSID();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101100, wifiInfo, objArr)) {
            return wifiInfo.getBSSID();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1272473240);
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

    public static String com_bytedance_helios_mark_proxy_DeviceInfoProxy_133784511_android_telephony_TelephonyManager_getSimOperator(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102021, telephonyManager)) {
            return telephonyManager.getSimOperator();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102021, telephonyManager, objArr)) {
            return telephonyManager.getSimOperator();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(133784511);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102021, "android/telephony/TelephonyManager", "getSimOperator", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getSimOperator();
    }

    public static String com_bytedance_helios_mark_proxy_DeviceInfoProxy_1582769464_android_net_NetworkInfo_getExtraInfo(NetworkInfo networkInfo) {
        if (HeliosOptimize.shouldSkip(102026, networkInfo)) {
            return networkInfo.getExtraInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102026, networkInfo, objArr)) {
            return networkInfo.getExtraInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1582769464);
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

    public static Sensor com_bytedance_helios_mark_proxy_DeviceInfoProxy_1585256024_android_hardware_SensorManager_getDefaultSensor(SensorManager sensorManager, int i, boolean z) {
        if (HeliosOptimize.shouldSkip(100703, sensorManager)) {
            return sensorManager.getDefaultSensor(i, z);
        }
        Object[] objArr = {Integer.valueOf(i), Boolean.valueOf(z)};
        if (HeliosOptimize.shouldSkip(100703, sensorManager, objArr)) {
            return sensorManager.getDefaultSensor(i, z);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(IZ)Landroid/hardware/Sensor;");
        extraInfo.setHashTokenValue(1585256024);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100703, "android/hardware/SensorManager", "getDefaultSensor", sensorManager, objArr, "android.hardware.Sensor", extraInfo);
        return resultPreInvoke.isIntercept() ? (Sensor) resultPreInvoke.getReturnValue() : sensorManager.getDefaultSensor(i, z);
    }

    public static void com_bytedance_helios_mark_proxy_DeviceInfoProxy_1623075211_android_telephony_TelephonyManager_listen(TelephonyManager telephonyManager, PhoneStateListener phoneStateListener, int i) {
        if (HeliosOptimize.shouldSkip(100913, telephonyManager)) {
            telephonyManager.listen(phoneStateListener, i);
            return;
        }
        Object[] objArr = {phoneStateListener, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100913, telephonyManager, objArr)) {
            telephonyManager.listen(phoneStateListener, i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/PhoneStateListener;I)V");
        extraInfo.setHashTokenValue(1623075211);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100913, "android/telephony/TelephonyManager", "listen", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        telephonyManager.listen(phoneStateListener, i);
    }

    public static String com_bytedance_helios_mark_proxy_DeviceInfoProxy_2088838671_java_net_Inet4Address_getHostAddress(Inet4Address inet4Address) {
        if (HeliosOptimize.shouldSkip(100027, inet4Address)) {
            return inet4Address.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100027, inet4Address, objArr)) {
            return inet4Address.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(2088838671);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(100027, "java/net/Inet4Address", "getHostAddress", inet4Address, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100027, "java/net/Inet4Address", "getHostAddress", inet4Address, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inet4Address.getHostAddress();
        heliosApiHook.postInvoke(100027, "java/net/Inet4Address", "getHostAddress", inet4Address, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static List com_bytedance_helios_mark_proxy_DeviceInfoProxy_370968520_android_net_wifi_WifiManager_getScanResults(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102300, wifiManager)) {
            return wifiManager.getScanResults();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102300, wifiManager, objArr)) {
            return wifiManager.getScanResults();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(370968520);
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

    public static void com_bytedance_helios_mark_proxy_DeviceInfoProxy_98867_android_telephony_TelephonyManager_requestCellInfoUpdate(TelephonyManager telephonyManager, Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback) {
        if (HeliosOptimize.shouldSkip(100910, telephonyManager)) {
            telephonyManager.requestCellInfoUpdate(executor, cellInfoCallback);
            return;
        }
        Object[] objArr = {executor, cellInfoCallback};
        if (HeliosOptimize.shouldSkip(100910, telephonyManager, objArr)) {
            telephonyManager.requestCellInfoUpdate(executor, cellInfoCallback);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/util/concurrent/Executor;Landroid/telephony/TelephonyManager$CellInfoCallback;)V");
        extraInfo.setHashTokenValue(98867);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100910, "android/telephony/TelephonyManager", "requestCellInfoUpdate", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        telephonyManager.requestCellInfoUpdate(executor, cellInfoCallback);
    }

    @JvmStatic
    public static final Enumeration<NetworkInterface> getNetworkInterfaces(Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return NetworkInterfaceEntry.Companion.getNetworkInterfaces(cert);
        }
        return com_bytedance_helios_mark_proxy_DeviceInfoProxy_1257517771_java_net_NetworkInterface_getNetworkInterfaces();
    }

    @JvmStatic
    public static final String getSerial(Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return BuildEntry.Companion.getSerial(cert);
        }
        return m401xc9c20e59();
    }

    @JvmStatic
    public static final List<CellInfo> getAllCellInfo(TelephonyManager telephonyManager, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return TelephonyManagerEntry.Companion.getAllCellInfo(telephonyManager, cert);
        }
        return m407x73917d46(telephonyManager);
    }

    @JvmStatic
    public static final String getBSSID(WifiInfo wifiInfo, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return WifiInfoEntry.Companion.getBSSID(wifiInfo, cert);
        }
        return com_bytedance_helios_mark_proxy_DeviceInfoProxy_1272473240_android_net_wifi_WifiInfo_getBSSID(wifiInfo);
    }

    @JvmStatic
    public static final CellLocation getCellLocation(TelephonyManager telephonyManager, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return TelephonyManagerEntry.Companion.getCellLocation(telephonyManager, cert);
        }
        return m406xa121b4bc(telephonyManager);
    }

    @JvmStatic
    public static final WifiInfo getConnectionInfo(WifiManager wifiManager, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return WifiManagerEntry.Companion.getConnectionInfo(wifiManager, cert);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(wifiManager);
    }

    @JvmStatic
    public static final String getDeviceId(TelephonyManager telephonyManager, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return TelephonyManagerEntry.Companion.getDeviceId(telephonyManager, cert);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDeviceId_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getDeviceId(telephonyManager);
    }

    @JvmStatic
    public static final String getExtraInfo(NetworkInfo networkInfo, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return NetworkInfoEntry.Companion.getExtraInfoUnsafe(networkInfo, cert);
        }
        return com_bytedance_helios_mark_proxy_DeviceInfoProxy_1582769464_android_net_NetworkInfo_getExtraInfo(networkInfo);
    }

    @JvmStatic
    public static final byte[] getHardwareAddress(NetworkInterface networkInterface, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return NetworkInterfaceEntry.Companion.getHardwareAddress(networkInterface, cert);
        }
        return m405x6be60d87(networkInterface);
    }

    @JvmStatic
    public static final String getHostAddress(Inet4Address inet4Address, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return InetAddressEntry.Companion.getHostAddress(inet4Address, cert);
        }
        return com_bytedance_helios_mark_proxy_DeviceInfoProxy_2088838671_java_net_Inet4Address_getHostAddress(inet4Address);
    }

    @JvmStatic
    public static final String getMacAddress(WifiInfo wifiInfo, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return WifiInfoEntry.Companion.getMacAddress(wifiInfo, cert);
        }
        return com_bytedance_helios_mark_proxy_DeviceInfoProxy_1107772684_android_net_wifi_WifiInfo_getMacAddress(wifiInfo);
    }

    @JvmStatic
    public static final String getNetworkOperatorName(TelephonyManager telephonyManager, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return TelephonyManagerEntry.Companion.getNetworkOperatorName(telephonyManager, cert);
        }
        return m408x2e090b8e(telephonyManager);
    }

    @JvmStatic
    public static final Integer getNetworkType(TelephonyManager telephonyManager, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return TelephonyManagerEntry.Companion.getNetworkType(telephonyManager, cert);
        }
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager));
    }

    @JvmStatic
    public static final String getSSID(WifiInfo wifiInfo, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return WifiInfoEntry.Companion.getSSID(wifiInfo, cert);
        }
        return m411xc1127abe(wifiInfo);
    }

    @JvmStatic
    public static final List<ScanResult> getScanResults(WifiManager wifiManager, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return WifiManagerEntry.Companion.getScanResults(wifiManager, cert);
        }
        return com_bytedance_helios_mark_proxy_DeviceInfoProxy_370968520_android_net_wifi_WifiManager_getScanResults(wifiManager);
    }

    @JvmStatic
    public static final String getSimCountryIso(TelephonyManager telephonyManager, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return TelephonyManagerEntry.Companion.getSimCountIso(telephonyManager, cert);
        }
        return m403xef12bff(telephonyManager);
    }

    @JvmStatic
    public static final String getSimOperator(TelephonyManager telephonyManager, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return TelephonyManagerEntry.Companion.getSimOperator(telephonyManager, cert);
        }
        return com_bytedance_helios_mark_proxy_DeviceInfoProxy_133784511_android_telephony_TelephonyManager_getSimOperator(telephonyManager);
    }

    @JvmStatic
    public static final String getSimSerialNumber(TelephonyManager telephonyManager, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return TelephonyManagerEntry.Companion.getSimSerialNumber(telephonyManager, cert);
        }
        return m404x324e8e1c(telephonyManager);
    }

    @JvmStatic
    public static final String getSubscriberId(TelephonyManager telephonyManager, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return TelephonyManagerEntry.Companion.getSubscriberId(telephonyManager, cert);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getSubscriberId(telephonyManager);
    }

    @JvmStatic
    public static final Boolean startScan(WifiManager wifiManager, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return WifiManagerEntry.Companion.startScan(wifiManager, cert);
        }
        return Boolean.valueOf(m402xad9e24bf(wifiManager));
    }

    @JvmStatic
    public static final String getHostAddress(InetAddress inetAddress, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return InetAddressEntry.Companion.getHostAddress(inetAddress, cert);
        }
        return m410x406ee23f(inetAddress);
    }

    @JvmStatic
    public static final String getCookie(CookieManager cookieManager, String str, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return CookiesManagerEntry.Companion.getCookie(cookieManager, str, cert);
        }
        return cookieManager.getCookie(str);
    }

    @JvmStatic
    public static final Sensor getDefaultSensor(SensorManager sensorManager, int i, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return SensorEntry.Companion.getDefaultSensor(sensorManager, i, cert);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, i);
    }

    @JvmStatic
    public static final List<Sensor> getSensorList(SensorManager sensorManager, int i, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return SensorEntry.Companion.getSensorList(sensorManager, i, cert);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getSensorList(sensorManager, i);
    }

    @JvmStatic
    public static final String getDeviceId(TelephonyManager telephonyManager, int i, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return TelephonyManagerEntry.Companion.getDeviceId(telephonyManager, i, cert);
        }
        return m409x4c0b5d1e(telephonyManager, i);
    }

    @JvmStatic
    public static final void listen(TelephonyManager telephonyManager, PhoneStateListener phoneStateListener, int i, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            TelephonyManagerEntry.Companion.listen(telephonyManager, phoneStateListener, i, cert);
        } else {
            com_bytedance_helios_mark_proxy_DeviceInfoProxy_1623075211_android_telephony_TelephonyManager_listen(telephonyManager, phoneStateListener, i);
        }
    }

    @JvmStatic
    public static final void requestCellInfoUpdate(TelephonyManager telephonyManager, Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            TelephonyManagerEntry.Companion.requestCellInfoUpdate(telephonyManager, executor, cellInfoCallback, cert);
        } else {
            android_telephony_TelephonyManager_fork_by_transmit_requestCellInfoUpdate(telephonyManager, executor, cellInfoCallback);
        }
    }

    @JvmStatic
    public static final void setCookie(CookieManager cookieManager, String str, String str2, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            CookiesManagerEntry.Companion.setCookie(cookieManager, str, str2, cert);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie(cookieManager, str, str2);
        }
    }

    @JvmStatic
    public static final Sensor getDefaultSensor(SensorManager sensorManager, int i, boolean z, Cert cert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            return SensorEntry.Companion.getDefaultSensor(sensorManager, i, z, cert);
        }
        return com_bytedance_helios_mark_proxy_DeviceInfoProxy_1585256024_android_hardware_SensorManager_getDefaultSensor(sensorManager, i, z);
    }
}
