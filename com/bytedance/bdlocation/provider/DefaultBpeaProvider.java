package com.bytedance.bdlocation.provider;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Looper;
import android.telephony.CellIdentityLte;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.api.IBPEALocal;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.entity.bpea.BPEACertCheckResult;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.trace.LocateState;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes41.dex */
public class DefaultBpeaProvider implements IBPEALocal {
    public static void android_location_LocationManager_fork_by_transmit_requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Looper looper) {
        if (locationListener != null) {
            CallbackContextCarrier.captureAndSet(locationListener);
        }
        com_bytedance_bdlocation_provider_DefaultBpeaProvider_21442816_android_location_LocationManager_requestLocationUpdates(locationManager, str, j, f, locationListener, looper);
    }

    public static void android_location_LocationManager_fork_by_transmit_requestSingleUpdate(LocationManager locationManager, String str, LocationListener locationListener, Looper looper) {
        if (locationListener != null) {
            CallbackContextCarrier.captureAndSet(locationListener);
        }
        com_bytedance_bdlocation_provider_DefaultBpeaProvider_1678249848_android_location_LocationManager_requestSingleUpdate(locationManager, str, locationListener, looper);
    }

    public static void android_telephony_TelephonyManager_fork_by_transmit_requestCellInfoUpdate(TelephonyManager telephonyManager, Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback) {
        if (cellInfoCallback != null) {
            CallbackContextCarrier.captureAndSet(cellInfoCallback);
        }
        com_bytedance_bdlocation_provider_DefaultBpeaProvider_1949274801_android_telephony_TelephonyManager_requestCellInfoUpdate(telephonyManager, executor, cellInfoCallback);
    }

    /* renamed from: com_bytedance_bdlocation_provider_DefaultBpeaProvider_-1264581516_android_telephony_TelephonyManager_getCellLocation, reason: not valid java name */
    public static CellLocation m354xd3f0ee3c(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(100900, telephonyManager)) {
            return telephonyManager.getCellLocation();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100900, telephonyManager, objArr)) {
            return telephonyManager.getCellLocation();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/telephony/CellLocation;");
        extraInfo.setHashTokenValue(-1264581516);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100900, "android/telephony/TelephonyManager", "getCellLocation", telephonyManager, objArr, "android.telephony.CellLocation", extraInfo);
        return resultPreInvoke.isIntercept() ? (CellLocation) resultPreInvoke.getReturnValue() : telephonyManager.getCellLocation();
    }

    /* renamed from: com_bytedance_bdlocation_provider_DefaultBpeaProvider_-12882764_android_bluetooth_BluetoothAdapter_startDiscovery, reason: not valid java name */
    public static boolean m355xf7f3a462(BluetoothAdapter bluetoothAdapter) {
        if (HeliosOptimize.shouldSkip(100018, bluetoothAdapter)) {
            return bluetoothAdapter.startDiscovery();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100018, bluetoothAdapter, objArr)) {
            return bluetoothAdapter.startDiscovery();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Z");
        extraInfo.setHashTokenValue(-12882764);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100018, "android/bluetooth/BluetoothAdapter", "startDiscovery", bluetoothAdapter, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : bluetoothAdapter.startDiscovery();
    }

    /* renamed from: com_bytedance_bdlocation_provider_DefaultBpeaProvider_-1466293416_android_telephony_cdma_CdmaCellLocation_getBaseStationId, reason: not valid java name */
    public static int m356x8587c605(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100901, cdmaCellLocation)) {
            return cdmaCellLocation.getBaseStationId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100901, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getBaseStationId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1466293416);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100901, "android/telephony/cdma/CdmaCellLocation", "getBaseStationId", cdmaCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : cdmaCellLocation.getBaseStationId();
    }

    /* renamed from: com_bytedance_bdlocation_provider_DefaultBpeaProvider_-1769467746_android_location_LocationManager_getLastKnownLocation, reason: not valid java name */
    public static Location m357x645edc8d(LocationManager locationManager, String str) {
        if (HeliosOptimize.shouldSkip(100000, locationManager)) {
            return locationManager.getLastKnownLocation(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(100000, locationManager, objArr)) {
            return locationManager.getLastKnownLocation(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Landroid/location/Location;");
        extraInfo.setHashTokenValue(-1769467746);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100000, "android/location/LocationManager", "getLastKnownLocation", locationManager, objArr, "android.location.Location", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100000, "android/location/LocationManager", "getLastKnownLocation", locationManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Location) resultPreInvoke.getReturnValue();
        }
        Location lastKnownLocation = locationManager.getLastKnownLocation(str);
        heliosApiHook.postInvoke(100000, "android/location/LocationManager", "getLastKnownLocation", locationManager, objArr, lastKnownLocation, extraInfo, true);
        return lastKnownLocation;
    }

    /* renamed from: com_bytedance_bdlocation_provider_DefaultBpeaProvider_-183552791_android_telephony_cdma_CdmaCellLocation_getBaseStationLatitude, reason: not valid java name */
    public static int m358xe4420ae1(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100902, cdmaCellLocation)) {
            return cdmaCellLocation.getBaseStationLatitude();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100902, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getBaseStationLatitude();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-183552791);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100902, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLatitude", cdmaCellLocation, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100902, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLatitude", cdmaCellLocation, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int baseStationLatitude = cdmaCellLocation.getBaseStationLatitude();
        heliosApiHook.postInvoke(100902, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLatitude", cdmaCellLocation, objArr, Integer.valueOf(baseStationLatitude), extraInfo, true);
        return baseStationLatitude;
    }

    /* renamed from: com_bytedance_bdlocation_provider_DefaultBpeaProvider_-1864526318_android_telephony_TelephonyManager_getAllCellInfo, reason: not valid java name */
    public static List m359xdcdfd4e7(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(100909, telephonyManager)) {
            return telephonyManager.getAllCellInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100909, telephonyManager, objArr)) {
            return telephonyManager.getAllCellInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-1864526318);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100909, "android/telephony/TelephonyManager", "getAllCellInfo", telephonyManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : telephonyManager.getAllCellInfo();
    }

    /* renamed from: com_bytedance_bdlocation_provider_DefaultBpeaProvider_-1948504654_android_telephony_cdma_CdmaCellLocation_getBaseStationLongitude, reason: not valid java name */
    public static int m360x8dcd0ffd(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100903, cdmaCellLocation)) {
            return cdmaCellLocation.getBaseStationLongitude();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100903, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getBaseStationLongitude();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1948504654);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100903, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLongitude", cdmaCellLocation, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100903, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLongitude", cdmaCellLocation, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int baseStationLongitude = cdmaCellLocation.getBaseStationLongitude();
        heliosApiHook.postInvoke(100903, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLongitude", cdmaCellLocation, objArr, Integer.valueOf(baseStationLongitude), extraInfo, true);
        return baseStationLongitude;
    }

    /* renamed from: com_bytedance_bdlocation_provider_DefaultBpeaProvider_-301291869_android_telephony_cdma_CdmaCellLocation_getNetworkId, reason: not valid java name */
    public static int m361xc3f1985f(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100905, cdmaCellLocation)) {
            return cdmaCellLocation.getNetworkId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100905, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getNetworkId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-301291869);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100905, "android/telephony/cdma/CdmaCellLocation", "getNetworkId", cdmaCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : cdmaCellLocation.getNetworkId();
    }

    /* renamed from: com_bytedance_bdlocation_provider_DefaultBpeaProvider_-329591116_android_location_LocationManager_addGpsStatusListener, reason: not valid java name */
    public static boolean m362x58f94242(LocationManager locationManager, GpsStatus.Listener listener) {
        if (HeliosOptimize.shouldSkip(100005, locationManager)) {
            return locationManager.addGpsStatusListener(listener);
        }
        Object[] objArr = {listener};
        if (HeliosOptimize.shouldSkip(100005, locationManager, objArr)) {
            return locationManager.addGpsStatusListener(listener);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/GpsStatus$Listener;)Z");
        extraInfo.setHashTokenValue(-329591116);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100005, "android/location/LocationManager", "addGpsStatusListener", locationManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : locationManager.addGpsStatusListener(listener);
    }

    /* renamed from: com_bytedance_bdlocation_provider_DefaultBpeaProvider_-464371752_android_net_wifi_WifiInfo_getSSID, reason: not valid java name */
    public static String m363x6f622515(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(101000, wifiInfo)) {
            return wifiInfo.getSSID();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101000, wifiInfo, objArr)) {
            return wifiInfo.getSSID();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-464371752);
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

    public static boolean com_bytedance_bdlocation_provider_DefaultBpeaProvider_1147091838_android_bluetooth_BluetoothAdapter_startLeScan(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback) {
        if (HeliosOptimize.shouldSkip(100024, bluetoothAdapter)) {
            return bluetoothAdapter.startLeScan(leScanCallback);
        }
        Object[] objArr = {leScanCallback};
        if (HeliosOptimize.shouldSkip(100024, bluetoothAdapter, objArr)) {
            return bluetoothAdapter.startLeScan(leScanCallback);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)Z");
        extraInfo.setHashTokenValue(1147091838);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100024, "android/bluetooth/BluetoothAdapter", "startLeScan", bluetoothAdapter, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : bluetoothAdapter.startLeScan(leScanCallback);
    }

    public static void com_bytedance_bdlocation_provider_DefaultBpeaProvider_1270273312_android_bluetooth_le_BluetoothLeScanner_startScan(BluetoothLeScanner bluetoothLeScanner, List list, ScanSettings scanSettings, ScanCallback scanCallback) {
        if (HeliosOptimize.shouldSkip(100025, bluetoothLeScanner)) {
            bluetoothLeScanner.startScan((List<ScanFilter>) list, scanSettings, scanCallback);
            return;
        }
        Object[] objArr = {list, scanSettings, scanCallback};
        if (HeliosOptimize.shouldSkip(100025, bluetoothLeScanner, objArr)) {
            bluetoothLeScanner.startScan((List<ScanFilter>) list, scanSettings, scanCallback);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/util/List;Landroid/bluetooth/le/ScanSettings;Landroid/bluetooth/le/ScanCallback;)V");
        extraInfo.setHashTokenValue(1270273312);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100025, "android/bluetooth/le/BluetoothLeScanner", "startScan", bluetoothLeScanner, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        bluetoothLeScanner.startScan((List<ScanFilter>) list, scanSettings, scanCallback);
    }

    public static String com_bytedance_bdlocation_provider_DefaultBpeaProvider_1559687470_android_net_wifi_WifiInfo_getBSSID(WifiInfo wifiInfo) {
        if (HeliosOptimize.shouldSkip(101100, wifiInfo)) {
            return wifiInfo.getBSSID();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101100, wifiInfo, objArr)) {
            return wifiInfo.getBSSID();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1559687470);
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

    public static void com_bytedance_bdlocation_provider_DefaultBpeaProvider_1678249848_android_location_LocationManager_requestSingleUpdate(LocationManager locationManager, String str, LocationListener locationListener, Looper looper) {
        if (HeliosOptimize.shouldSkip(100002, locationManager)) {
            locationManager.requestSingleUpdate(str, locationListener, looper);
            return;
        }
        Object[] objArr = {str, locationListener, looper};
        if (HeliosOptimize.shouldSkip(100002, locationManager, objArr)) {
            locationManager.requestSingleUpdate(str, locationListener, looper);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/location/LocationListener;Landroid/os/Looper;)V");
        extraInfo.setHashTokenValue(1678249848);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100002, "android/location/LocationManager", "requestSingleUpdate", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestSingleUpdate(str, locationListener, looper);
    }

    public static int com_bytedance_bdlocation_provider_DefaultBpeaProvider_1699516048_android_telephony_cdma_CdmaCellLocation_getSystemId(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100904, cdmaCellLocation)) {
            return cdmaCellLocation.getSystemId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100904, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getSystemId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1699516048);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100904, "android/telephony/cdma/CdmaCellLocation", "getSystemId", cdmaCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : cdmaCellLocation.getSystemId();
    }

    public static void com_bytedance_bdlocation_provider_DefaultBpeaProvider_1949274801_android_telephony_TelephonyManager_requestCellInfoUpdate(TelephonyManager telephonyManager, Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback) {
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
        extraInfo.setHashTokenValue(1949274801);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100910, "android/telephony/TelephonyManager", "requestCellInfoUpdate", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        telephonyManager.requestCellInfoUpdate(executor, cellInfoCallback);
    }

    public static int com_bytedance_bdlocation_provider_DefaultBpeaProvider_2139961817_android_telephony_CellIdentityLte_getTac(CellIdentityLte cellIdentityLte) {
        if (HeliosOptimize.shouldSkip(102016, cellIdentityLte)) {
            return cellIdentityLte.getTac();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102016, cellIdentityLte, objArr)) {
            return cellIdentityLte.getTac();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(2139961817);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int tac = cellIdentityLte.getTac();
        heliosApiHook.postInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, Integer.valueOf(tac), extraInfo, true);
        return tac;
    }

    public static void com_bytedance_bdlocation_provider_DefaultBpeaProvider_21442816_android_location_LocationManager_requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Looper looper) {
        if (HeliosOptimize.shouldSkip(100001, locationManager)) {
            locationManager.requestLocationUpdates(str, j, f, locationListener, looper);
            return;
        }
        Object[] objArr = {str, Long.valueOf(j), Float.valueOf(f), locationListener, looper};
        if (HeliosOptimize.shouldSkip(100001, locationManager, objArr)) {
            locationManager.requestLocationUpdates(str, j, f, locationListener, looper);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V");
        extraInfo.setHashTokenValue(21442816);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100001, "android/location/LocationManager", "requestLocationUpdates", locationManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        locationManager.requestLocationUpdates(str, j, f, locationListener, looper);
    }

    public static boolean com_bytedance_bdlocation_provider_DefaultBpeaProvider_346227362_android_net_wifi_WifiManager_startScan(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102302, wifiManager)) {
            return wifiManager.startScan();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102302, wifiManager, objArr)) {
            return wifiManager.startScan();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Z");
        extraInfo.setHashTokenValue(346227362);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102302, "android/net/wifi/WifiManager", "startScan", wifiManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : wifiManager.startScan();
    }

    public static boolean com_bytedance_bdlocation_provider_DefaultBpeaProvider_56946272_android_location_LocationManager_registerGnssStatusCallback(LocationManager locationManager, GnssStatus.Callback callback) {
        if (HeliosOptimize.shouldSkip(100011, locationManager)) {
            return locationManager.registerGnssStatusCallback(callback);
        }
        Object[] objArr = {callback};
        if (HeliosOptimize.shouldSkip(100011, locationManager, objArr)) {
            return locationManager.registerGnssStatusCallback(callback);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/GnssStatus$Callback;)Z");
        extraInfo.setHashTokenValue(56946272);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100011, "android/location/LocationManager", "registerGnssStatusCallback", locationManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : locationManager.registerGnssStatusCallback(callback);
    }

    public static List com_bytedance_bdlocation_provider_DefaultBpeaProvider_673073950_android_net_wifi_WifiManager_getScanResults(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102300, wifiManager)) {
            return wifiManager.getScanResults();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102300, wifiManager, objArr)) {
            return wifiManager.getScanResults();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(673073950);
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

    public static String com_bytedance_bdlocation_provider_DefaultBpeaProvider_710225053_android_bluetooth_BluetoothDevice_getAddress(BluetoothDevice bluetoothDevice) {
        if (HeliosOptimize.shouldSkip(100014, bluetoothDevice)) {
            return bluetoothDevice.getAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100014, bluetoothDevice, objArr)) {
            return bluetoothDevice.getAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(710225053);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100014, "android/bluetooth/BluetoothDevice", "getAddress", bluetoothDevice, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100014, "android/bluetooth/BluetoothDevice", "getAddress", bluetoothDevice, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String address = bluetoothDevice.getAddress();
        heliosApiHook.postInvoke(100014, "android/bluetooth/BluetoothDevice", "getAddress", bluetoothDevice, objArr, address, extraInfo, true);
        return address;
    }

    public static int com_bytedance_bdlocation_provider_DefaultBpeaProvider_790920532_android_telephony_gsm_GsmCellLocation_getCid(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100906, gsmCellLocation)) {
            return gsmCellLocation.getCid();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100906, gsmCellLocation, objArr)) {
            return gsmCellLocation.getCid();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(790920532);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100906, "android/telephony/gsm/GsmCellLocation", "getCid", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getCid();
    }

    public static int com_bytedance_bdlocation_provider_DefaultBpeaProvider_790928932_android_telephony_gsm_GsmCellLocation_getLac(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100907, gsmCellLocation)) {
            return gsmCellLocation.getLac();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100907, gsmCellLocation, objArr)) {
            return gsmCellLocation.getLac();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(790928932);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100907, "android/telephony/gsm/GsmCellLocation", "getLac", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getLac();
    }

    public static int com_bytedance_bdlocation_provider_DefaultBpeaProvider_790933334_android_telephony_gsm_GsmCellLocation_getPsc(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100908, gsmCellLocation)) {
            return gsmCellLocation.getPsc();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100908, gsmCellLocation, objArr)) {
            return gsmCellLocation.getPsc();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(790933334);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100908, "android/telephony/gsm/GsmCellLocation", "getPsc", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getPsc();
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public Object getBpeaCert(String str) {
        return null;
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public String getBpeaToken(Object obj) {
        return "DefaultBpeaProvider";
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public BPEACertCheckResult checkAndTranslateCert(Object obj, String str) {
        return new BPEACertCheckResult();
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public String getAddress(BluetoothDevice bluetoothDevice, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API bluetooth getAddress");
            return com_bytedance_bdlocation_provider_DefaultBpeaProvider_710225053_android_bluetooth_BluetoothDevice_getAddress(bluetoothDevice);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public List<CellInfo> getAllCellInfo(TelephonyManager telephonyManager, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getAllCellInfo");
            return m359xdcdfd4e7(telephonyManager);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public String getBSSID(WifiInfo wifiInfo, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getBSSID");
            return com_bytedance_bdlocation_provider_DefaultBpeaProvider_1559687470_android_net_wifi_WifiInfo_getBSSID(wifiInfo);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getBaseStationId(CdmaCellLocation cdmaCellLocation, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getBaseStationId");
            return m356x8587c605(cdmaCellLocation);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getBaseStationLatitude(CdmaCellLocation cdmaCellLocation, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getBaseStationLatitude");
            return m358xe4420ae1(cdmaCellLocation);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getBaseStationLongitude(CdmaCellLocation cdmaCellLocation, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getBaseStationLongitude");
            return m360x8dcd0ffd(cdmaCellLocation);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public CellLocation getCellLocation(TelephonyManager telephonyManager, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getCellLocation");
            return m354xd3f0ee3c(telephonyManager);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getCid(GsmCellLocation gsmCellLocation, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getCid");
            return com_bytedance_bdlocation_provider_DefaultBpeaProvider_790920532_android_telephony_gsm_GsmCellLocation_getCid(gsmCellLocation);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public WifiInfo getConnectionInfo(WifiManager wifiManager, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getConnectionInfo");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(wifiManager);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getLac(GsmCellLocation gsmCellLocation, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getLac");
            return com_bytedance_bdlocation_provider_DefaultBpeaProvider_790928932_android_telephony_gsm_GsmCellLocation_getLac(gsmCellLocation);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getNetworkId(CdmaCellLocation cdmaCellLocation, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getNetworkId");
            return m361xc3f1985f(cdmaCellLocation);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getPsc(GsmCellLocation gsmCellLocation, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getPsc");
            return com_bytedance_bdlocation_provider_DefaultBpeaProvider_790933334_android_telephony_gsm_GsmCellLocation_getPsc(gsmCellLocation);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public String getSSID(WifiInfo wifiInfo, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getSSID");
            return m363x6f622515(wifiInfo);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public List<ScanResult> getScanResults(WifiManager wifiManager, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getScanResults");
            return com_bytedance_bdlocation_provider_DefaultBpeaProvider_673073950_android_net_wifi_WifiManager_getScanResults(wifiManager);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getSystemId(CdmaCellLocation cdmaCellLocation, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getSystemId");
            return com_bytedance_bdlocation_provider_DefaultBpeaProvider_1699516048_android_telephony_cdma_CdmaCellLocation_getSystemId(cdmaCellLocation);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getTac(CellIdentityLte cellIdentityLte, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getTac");
            return com_bytedance_bdlocation_provider_DefaultBpeaProvider_2139961817_android_telephony_CellIdentityLte_getTac(cellIdentityLte);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public boolean wifiStartScan(WifiManager wifiManager, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API wifiStartScan");
            return com_bytedance_bdlocation_provider_DefaultBpeaProvider_346227362_android_net_wifi_WifiManager_startScan(wifiManager);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public boolean startDiscovery(BluetoothAdapter bluetoothAdapter, Object obj) {
        if (Build.VERSION.SDK_INT >= 31 && !PermissionManager.hasBluetoothPermissions(BDLocationConfig.getContext())) {
            return false;
        }
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API bluetooth startDiscovery");
            return m355xf7f3a462(bluetoothAdapter);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public void addGpsStatusListener(LocationManager locationManager, GpsStatus.Listener listener, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API addGpsStatusListener");
            m362x58f94242(locationManager, listener);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public Sensor getDefaultSensor(SensorManager sensorManager, int i, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API sensor getDefaultSensor");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, i);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public Location getLastKnownLocation(LocationManager locationManager, String str, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API getLastKnownLocation");
            return m357x645edc8d(locationManager, str);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public void registerGnssStatusCallback(LocationManager locationManager, GnssStatus.Callback callback, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API registerGnssStatusCallback");
            com_bytedance_bdlocation_provider_DefaultBpeaProvider_56946272_android_location_LocationManager_registerGnssStatusCallback(locationManager, callback);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public boolean startLeScan(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback, Object obj) {
        if (Build.VERSION.SDK_INT >= 31 && !PermissionManager.hasBluetoothPermissions(BDLocationConfig.getContext())) {
            return false;
        }
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API bluetooth startLeScan");
            return com_bytedance_bdlocation_provider_DefaultBpeaProvider_1147091838_android_bluetooth_BluetoothAdapter_startLeScan(bluetoothAdapter, leScanCallback);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public void requestCellInfoUpdate(TelephonyManager telephonyManager, Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API requestCellInfoUpdate");
            android_telephony_TelephonyManager_fork_by_transmit_requestCellInfoUpdate(telephonyManager, executor, cellInfoCallback);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public void requestSingleUpdate(LocationManager locationManager, String str, LocationListener locationListener, Looper looper, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API requestSingleUpdate");
            android_location_LocationManager_fork_by_transmit_requestSingleUpdate(locationManager, str, locationListener, looper);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public void bluetoothStartScan(BluetoothLeScanner bluetoothLeScanner, List<ScanFilter> list, ScanSettings scanSettings, ScanCallback scanCallback, Object obj) {
        if (Build.VERSION.SDK_INT >= 31 && !PermissionManager.hasBluetoothPermissions(BDLocationConfig.getContext())) {
            return;
        }
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API bluetooth StartScan");
            com_bytedance_bdlocation_provider_DefaultBpeaProvider_1270273312_android_bluetooth_le_BluetoothLeScanner_startScan(bluetoothLeScanner, list, scanSettings, scanCallback);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Looper looper, Object obj) {
        try {
            LocateState.privacyMethodExecuteAdd();
            Logger.i("LocationPrivacy API requestLocationUpdates");
            android_location_LocationManager_fork_by_transmit_requestLocationUpdates(locationManager, str, j, f, locationListener, looper);
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }
}
