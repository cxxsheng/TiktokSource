package com.bytedance.bdlocation;

import O.O;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.api.ILocate;
import com.bytedance.bdlocation.callback.LightLocationCallback;
import com.bytedance.bdlocation.callback.LocationUploadCallback;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.BDPoint;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.entity.CacheConditionEntity;
import com.bytedance.bdlocation.entity.GeoPoiEntity;
import com.bytedance.bdlocation.entity.PoiInfoEntity;
import com.bytedance.bdlocation.entity.gis.BdGisResult;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.monitor.LocationTraceLogger;
import com.bytedance.bdlocation.network.ServerApi;
import com.bytedance.bdlocation.network.model.BaseStation;
import com.bytedance.bdlocation.network.model.BdLBSResult;
import com.bytedance.bdlocation.network.model.DeviceLocation;
import com.bytedance.bdlocation.network.model.DeviceStatus;
import com.bytedance.bdlocation.network.model.GPSResult;
import com.bytedance.bdlocation.network.model.HARStatus;
import com.bytedance.bdlocation.network.model.LocationInfo;
import com.bytedance.bdlocation.network.model.LocationResult;
import com.bytedance.bdlocation.network.model.LocationUploadExtra;
import com.bytedance.bdlocation.network.model.Place;
import com.bytedance.bdlocation.network.model.PlaceInfo;
import com.bytedance.bdlocation.network.model.RefreshBaseStationInfo;
import com.bytedance.bdlocation.network.model.RegionCountry;
import com.bytedance.bdlocation.network.model.RegionInfo;
import com.bytedance.bdlocation.network.model.RuralInfo;
import com.bytedance.bdlocation.network.model.WifiInfo;
import com.bytedance.bdlocation.network.response.LocInfoRspData;
import com.bytedance.bdlocation.network.response.LocationResp;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.scan.wifi.BDWifiInfo;
import com.bytedance.bdlocation.scan.wifi.WifiInfoModule;
import com.bytedance.bdlocation.scan.wifi.WifiUtil;
import com.bytedance.bdlocation.sensor.SensorInfoManager;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.store.BDLightLocationCache;
import com.bytedance.bdlocation.store.LocationCache;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.bdlocation.utils.CollectionUtil;
import com.bytedance.bdlocation.utils.DimLocationCheckUtil;
import com.bytedance.bdlocation.utils.HARServiceUtil;
import com.bytedance.bdlocation.utils.NetworkUtil;
import com.bytedance.bdlocation.utils.cell.BaseStationHelper;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class LocationUtil {
    /* renamed from: com_bytedance_bdlocation_LocationUtil_-358696049_android_telephony_TelephonyManager_getSimOperator, reason: not valid java name */
    public static String m349x208da136(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102021, telephonyManager)) {
            return telephonyManager.getSimOperator();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102021, telephonyManager, objArr)) {
            return telephonyManager.getSimOperator();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-358696049);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102021, "android/telephony/TelephonyManager", "getSimOperator", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getSimOperator();
    }

    /* renamed from: com_bytedance_bdlocation_LocationUtil_-358696049_android_telephony_TelephonyManager_getSimState, reason: not valid java name */
    public static int m350xb7d2653f(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102048, telephonyManager)) {
            return telephonyManager.getSimState();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102048, telephonyManager, objArr)) {
            return telephonyManager.getSimState();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-358696049);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102048, "android/telephony/TelephonyManager", "getSimState", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getSimState();
    }

    public static String com_bytedance_bdlocation_LocationUtil_79102669_android_location_Address_getCountryName(Address address) {
        if (HeliosOptimize.shouldSkip(100044, address)) {
            return address.getCountryName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100044, address, objArr)) {
            return address.getCountryName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(79102669);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100044, "android/location/Address", "getCountryName", address, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : address.getCountryName();
    }

    public static boolean isEmpty(Location location) {
        return location == null;
    }

    public static List<HARStatus> getHARStatusList() {
        return HARServiceUtil.getHARStatusList();
    }

    public static int getMaxHARStatus() {
        return HARServiceUtil.getMaxHARStatus();
    }

    public static boolean checkBackground() {
        if (!BDLocationConfig.enableBackgroundLocation() && isBackground()) {
            return true;
        }
        return false;
    }

    public static String getLanguage() {
        Locale locale = BDLocationConfig.getLocale();
        if (locale == null) {
            locale = Locale.getDefault();
        }
        return languageTag(locale);
    }

    public static boolean needLocate() {
        return PermissionManager.hasLocationPermissions(BDLocationConfig.getContext());
    }

    public static boolean allowUploadLocationInfo() {
        if (!BDLocationConfig.isUploadLocation()) {
            Logger.i("The collection of data is unable upload location!");
            return false;
        }
        if (!BDLocationConfig.isPrivacyConfirmed()) {
            Logger.i("The collection of data is allowed after user confirmed the privacy!");
            return false;
        }
        return true;
    }

    public static boolean checkVPN() {
        if (BDLocationConfig.getContext() == null) {
            return false;
        }
        return NetworkUtil.checkVPN(BDLocationConfig.getContext());
    }

    public static int getTargetSdkVersion() {
        if (BDLocationConfig.getContext() != null && BDLocationConfig.getContext().getApplicationInfo() != null) {
            return BDLocationConfig.getContext().getApplicationInfo().targetSdkVersion;
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public static boolean isBackground() {
        if (BDLocationConfig.getAppBackgroundProvider() == null) {
            return true;
        }
        return BDLocationConfig.getAppBackgroundProvider().isBackground();
    }

    public static boolean isMainThread() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    public static boolean isProxy() {
        if (BDLocationConfig.getContext() == null) {
            return false;
        }
        return NetworkUtil.isWifiProxy(BDLocationConfig.getContext());
    }

    public static String getStackTrace() {
        try {
            return Log.getStackTraceString(new Exception());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "gsta4tra1", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("LocationUtil getStackTrace: " + e);
            return "";
        }
    }

    public static JsonArray getWifiInfoJson() {
        WifiInfoModule wifiCacheModule = BDLightLocationCache.getWifiCacheModule();
        JsonArray asJsonArray = null;
        if (wifiCacheModule == null) {
            return null;
        }
        List<WifiInfo> list = wifiCacheModule.wifiInfoList;
        if (list != null && list.size() > 0) {
            try {
                JsonElement jsonTreeSafely = JsonUtil.toJsonTreeSafely(wifiCacheModule.wifiInfoList, new TypeToken<List<BDWifiInfo>>() { // from class: com.bytedance.bdlocation.LocationUtil.2
                }.getType());
                if (jsonTreeSafely != null) {
                    asJsonArray = jsonTreeSafely.getAsJsonArray();
                    return asJsonArray;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "gwifij", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return asJsonArray;
    }

    public static boolean getbluetoothSwitch() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null) {
                return defaultAdapter.isEnabled();
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "get60sw", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(O.C("getbluetoothSwitch exception:", e.toString()));
            return false;
        }
    }

    public static boolean isWifiOpen() {
        try {
            WifiManager wifiManager = (WifiManager) BDLocationConfig.getContext().getApplicationContext().getSystemService("wifi");
            if (wifiManager != null) {
                return wifiManager.isWifiEnabled();
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "iswifop", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(O.C("isWifiOpen exception:", e.toString()));
            return false;
        }
    }

    public static RegionInfo getLocaleRegion() {
        Locale locale;
        RegionInfo regionInfo = new RegionInfo();
        try {
            Locale locale2 = Locale.getDefault();
            String country = locale2.getCountry();
            String language = locale2.getLanguage();
            String string = locale2.toString();
            if (TextUtils.isEmpty(country) || TextUtils.isEmpty(language)) {
                if (Build.VERSION.SDK_INT >= 24) {
                    locale = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().getLocales().get(0);
                } else {
                    locale = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().locale;
                }
                if (locale != null) {
                    country = locale.getCountry();
                    language = locale.getLanguage();
                    new StringBuilder();
                    string = O.C(language, "_", country);
                }
            }
            regionInfo.locale = string;
            regionInfo.systemRegion = country;
            regionInfo.systemLanguage = language;
            return regionInfo;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "gloc8reg1", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(O.C("getLocal error", e.toString()));
            return regionInfo;
        }
    }

    public static boolean isLocationEnabled() {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_LocationManagerLancet_isLocationEnabled((LocationManager) BDLocationConfig.getContext().getSystemService("location"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "isloc1ena2", "java/lang/Exception", ProfileManager.VERSION);
                Logger.e("location enable status error", e.getMessage());
                return false;
            }
        }
        try {
            if (Settings.Secure.getInt(BDLocationConfig.getContext().getContentResolver(), "location_mode") == 0) {
                return false;
            }
            return true;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdl.loc3", "isloc1ena2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return false;
        }
    }

    public static String allowUseLocation(boolean z) {
        return allowUseLocation(true, true, z);
    }

    public static boolean isGoodLocation(BDLocation bDLocation) {
        return isGoodLocation(bDLocation, null);
    }

    public static boolean enableUseLocation(boolean z) {
        return ProfileManager.VERSION.equals(allowUseLocation(z));
    }

    public static String getCityCodeForChina(BdLBSResult bdLBSResult) {
        LocationResult locationResult;
        PlaceInfo placeInfo;
        if (bdLBSResult != null && (locationResult = bdLBSResult.location) != null && (placeInfo = locationResult.city) != null) {
            return placeInfo.localID;
        }
        return null;
    }

    public static String getCountryCode(BdLBSResult bdLBSResult) {
        LocationResult locationResult;
        PlaceInfo placeInfo;
        if (bdLBSResult != null && (locationResult = bdLBSResult.location) != null && (placeInfo = locationResult.country) != null) {
            return placeInfo.code;
        }
        return null;
    }

    public static BDLocation getIPResult(int i) {
        LocationResult iPResult = ServerApi.getIPResult(i);
        if (iPResult == null) {
            return null;
        }
        return locationResultToBDLocation(null, iPResult);
    }

    public static boolean isEnableLocationService(Context context) {
        if (!isGpsProviderEnabled(context) && !isNetworkProviderEnabled(context)) {
            return false;
        }
        return true;
    }

    public static boolean isNeedAddress(LocationOption locationOption) {
        if (locationOption != null && locationOption.getGeocodeMode() == 0) {
            return false;
        }
        return true;
    }

    public static boolean isRegionInChineseChannel(String str) {
        if (BDLocationConfig.getRedGeoNameIds().contains(str)) {
            return true;
        }
        return false;
    }

    public static BDLocation convertLocation(BDLocation bDLocation) {
        if (bDLocation != null && convertLocationToGCJ_O2(bDLocation, bDLocation.getCoordinateSystem())) {
            bDLocation.setCoordinateSystem("gcj02");
        }
        return bDLocation;
    }

    public static String getCityCodeForOverSea(BdLBSResult bdLBSResult) {
        LocationResult locationResult;
        PlaceInfo placeInfo;
        if (bdLBSResult != null && (locationResult = bdLBSResult.location) != null && (placeInfo = locationResult.city) != null) {
            return String.valueOf(placeInfo.geoNameID);
        }
        return null;
    }

    public static String getNetworkOperator(Context context) {
        TelephonyManager telephonyManager;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return null;
        }
        return telephonyManager.getNetworkOperator();
    }

    public static RegionInfo getRegionInfo(Context context) {
        if (context == null || !BDLocationConfig.isUploadMccAndSystemRegionInfo()) {
            return null;
        }
        RegionInfo localeRegion = getLocaleRegion();
        String simOperator = getSimOperator(context);
        localeRegion.carrierRegion = simOperator;
        localeRegion.networkSimRegion = simOperator;
        localeRegion.mccmnc = getNetworkOperator(context);
        return localeRegion;
    }

    public static boolean isUseByteLocationPolicyV2(String str) {
        if (str == null || !"v2".equals(BDLocationConfig.getByteLocationLibraParam()) || BDLocationConfig.getByteLocationWhiteList().contains(str)) {
            return false;
        }
        return true;
    }

    public static boolean needUpload(BDLocation bDLocation) {
        if (bDLocation != null && !"ByteLocation".equals(bDLocation.getLocationSDKName())) {
            return true;
        }
        return false;
    }

    public static void withoutBpeaCertCheck(String str) throws BDLocationException {
        LocationMonitor.withoutCert(str);
        if (!BDLocationConfig.isCheckLocationBpea()) {
        } else {
            throw new BDLocationException("BPEA Cert Check error", "unknown", "90");
        }
    }

    public static boolean checkGeocode(BDLocation bDLocation) {
        if (bDLocation == null || TextUtils.isEmpty(bDLocation.getCountry())) {
            return false;
        }
        if (TextUtils.isEmpty(bDLocation.getAdministrativeArea()) && TextUtils.isEmpty(bDLocation.getSubAdministrativeArea()) && TextUtils.isEmpty(bDLocation.getCity())) {
            return false;
        }
        return true;
    }

    public static boolean checkMockCacheTime(BDLocation bDLocation) {
        if (bDLocation == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (bDLocation.getMockDuration() != 0 && jCurrentTimeMillis - bDLocation.getLocationMs() > bDLocation.getMockDuration()) {
            return false;
        }
        return true;
    }

    public static BDPoint convertGCJ02(BDPoint bDPoint) {
        ILocate locate = BDLocationExtrasService.getLocate(BDLocationConfig.getContext(), 1);
        if (locate != null) {
            return locate.convertGCJ02(bDPoint);
        }
        ILocate locate2 = BDLocationExtrasService.getLocate(BDLocationConfig.getContext(), 5);
        if (locate2 != null) {
            return locate2.convertGCJ02(bDPoint);
        }
        return null;
    }

    public static String getSimOperator(Context context) {
        TelephonyManager telephonyManager;
        String strM349x208da136 = null;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return null;
        }
        try {
            if (m350xb7d2653f(telephonyManager) == 5) {
                strM349x208da136 = m349x208da136(telephonyManager);
                return strM349x208da136;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "getSimOperator", "java/lang/Exception", ProfileManager.VERSION);
        }
        return strM349x208da136;
    }

    public static boolean isGpsProviderEnabled(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager != null) {
            try {
                return locationManager.isProviderEnabled("gps");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "isgpspro8ena2", "java/lang/Exception", ProfileManager.VERSION);
                Logger.i(O.C("isProviderEnabled error:", e.toString()));
                LocationMonitor.checkLocationProviderEnabledError(e, "gps");
                return false;
            }
        }
        return false;
    }

    public static boolean isNetworkProviderEnabled(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager != null) {
            try {
                return locationManager.isProviderEnabled("network");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "isNetworkProviderEnabled", "java/lang/Exception", ProfileManager.VERSION);
                Logger.e("isNetworkProviderEnabled error:" + e);
                LocationMonitor.checkLocationProviderEnabledError(e, "network");
                return false;
            }
        }
        return false;
    }

    public static boolean isUseByteLocationPolicy(String str) {
        if (str == null) {
            return false;
        }
        if ((!"v1".equals(BDLocationConfig.getByteLocationLibraParam()) && !"v2".equals(BDLocationConfig.getByteLocationLibraParam())) || BDLocationConfig.getByteLocationWhiteList().contains(str)) {
            return false;
        }
        return true;
    }

    public static String languageTag(Locale locale) {
        if (locale == null) {
            return "";
        }
        String language = locale.getLanguage();
        String country = locale.getCountry();
        if (!TextUtils.isEmpty(country)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(language);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(country);
            return StringBuilderCache.release(sb);
        }
        return language;
    }

    public static void startGetDimLocation(Context context) {
        if (context != null && BDLocationConfig.enableDimLocationCheck() && !PermissionManager.isApproximateLocation(context, true)) {
            if (isTargetBrand("xiaomi")) {
                DimLocationCheckUtil.startGetXiaomiDimLocation(context);
            } else {
                if (!isTargetBrand("vivo")) {
                    return;
                }
                DimLocationCheckUtil.startGetVivoDimLocation(context);
            }
        }
    }

    public static int transformLocateMethod(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.equals("GPSLocation")) {
                return 1;
            }
            if (str.equals("WiFi")) {
                return 2;
            }
            if (str.equals("bss")) {
                return 3;
            }
            if (str.equals("IPLocation")) {
                return 6;
            }
            if (str.equals("MCC")) {
                return 7;
            }
            return 0;
        }
        return 0;
    }

    public static DeviceStatus getLightDeviceStatus(Context context) {
        if (BDLocationConfig.isUploadMccAndSystemRegionInfo()) {
            DeviceStatus deviceStatus = new DeviceStatus();
            deviceStatus.deviceType = 2;
            Locale locale = BDLocationConfig.getLocale();
            if (locale == null) {
                locale = Locale.getDefault();
            }
            deviceStatus.language = locale.getLanguage();
            deviceStatus.region = locale.getCountry();
            deviceStatus.locale = locale.toString();
            deviceStatus.permission = 1;
            deviceStatus.restrictedMode = BDLocationConfig.getRestrictedMode();
            deviceStatus.locationMode = getLocationMode(context);
            deviceStatus.bluetoothSwitch = getbluetoothSwitch();
            deviceStatus.bluetoothPermission = PermissionManager.checkBluetoothScanPermission(context);
            deviceStatus.isWifiOpen = isWifiOpen();
            return deviceStatus;
        }
        return null;
    }

    public static int getLocationMode(Context context) {
        List<String> providers;
        int i;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.loc3", "gloc1mod1", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.i("LocationUtil getLocationMode exception:" + th.getMessage());
        }
        if (!isLocationEnabled()) {
            return 1;
        }
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager != null && (providers = locationManager.getProviders(true)) != null && !providers.isEmpty()) {
            if (locationManager.isProviderEnabled("gps")) {
                i = 2;
            } else {
                i = 0;
            }
            if (locationManager.isProviderEnabled("network")) {
                i |= 4;
            }
            if (locationManager.isProviderEnabled("passive")) {
                i |= 8;
            }
            if (PermissionManager.isApproximateLocation(context)) {
                i |= 32;
            }
            Logger.i("PermissionManager getLocationMode result:" + i);
            return i;
        }
        return 0;
    }

    public static boolean isChineseRegion(BDLocation bDLocation) {
        if (!BDLocationConfig.needDownGradeLocationInOverseas()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needDownGradeLocationInOverseas:");
            sb.append(BDLocationConfig.needDownGradeLocationInOverseas());
            Logger.i(StringBuilderCache.release(sb));
            return true;
        }
        if (bDLocation == null) {
            bDLocation = LocationCache.getInstance().getLocationCache().getLatestLocation();
        }
        boolean zIsRegionInChineseChannel = BDLocationConfig.isRegionInChineseChannel();
        if (BDLocationConfig.useGpsCheckRegion() && bDLocation != null) {
            boolean zIsChineseChannel = isChineseChannel(bDLocation.getLatitude(), bDLocation.getLongitude());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("region check isGpsChineseChannel:");
            sb2.append(zIsChineseChannel);
            Logger.i(StringBuilderCache.release(sb2));
            LocationMonitor.gpsCheckRegion(zIsChineseChannel, zIsRegionInChineseChannel);
            if (zIsChineseChannel) {
                return true;
            }
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("region check isRegionInChineseChannel:");
        sb3.append(zIsRegionInChineseChannel);
        Logger.i(StringBuilderCache.release(sb3));
        return zIsRegionInChineseChannel;
    }

    public static boolean isTargetBrand(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isTargetDevice ");
            if (str == null) {
                str2 = "targetBrand = null";
            } else {
                str2 = "targetBrand is empty";
            }
            sb.append(str2);
            Logger.i(StringBuilderCache.release(sb));
            return false;
        }
        String str3 = Build.MANUFACTURER;
        String str4 = Build.BRAND;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isTargetDevice Build.MANUFACTURER: ");
        sb2.append(str3);
        sb2.append(" Build.BRAND: ");
        sb2.append(str4);
        Logger.i(StringBuilderCache.release(sb2));
        if (!str.equalsIgnoreCase(str3) && !str.equalsIgnoreCase(str4)) {
            return false;
        }
        return true;
    }

    public static BDAddress locationToAddress2(BDLocation bDLocation) {
        if (bDLocation == null) {
            return null;
        }
        BDAddress bDAddress = new BDAddress(Locale.getDefault());
        bDAddress.setSpeed(bDLocation.getSpeed());
        bDAddress.setAccuracy(bDLocation.getAccuracy());
        bDAddress.setAltitude(bDLocation.getAltitude());
        bDAddress.setLatitude(bDLocation.getLatitude());
        bDAddress.setLongitude(bDLocation.getLongitude());
        bDAddress.setAdminArea(bDLocation.getAdministrativeArea());
        bDAddress.setSubAdminArea(bDLocation.getSubAdministrativeArea());
        bDAddress.setCountryName(bDLocation.getCountry());
        bDAddress.setLocality(bDLocation.getCity());
        bDAddress.setSubLocality(bDLocation.getDistrict());
        bDAddress.setAddressLine(0, bDLocation.getAddress());
        return bDAddress;
    }

    public static LocInfoRspData parseInfoRsp(LocationResp locationResp) {
        String string;
        if (locationResp != null && locationResp.resultCode == 0) {
            try {
                return (LocInfoRspData) JsonUtil.sGson.fromJson(ServerApi.unpackFingerprint(locationResp.data), LocInfoRspData.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "pairs", "java/lang/Exception", ProfileManager.VERSION);
                Logger.i(O.C("parseLocInfoRsp exception:", e.toString()));
                return null;
            }
        }
        if (locationResp == null) {
            string = "";
        } else {
            string = locationResp.toString();
        }
        Logger.i(O.C("LocationUtil parseInfoRsp error:", string));
        return null;
    }

    public static LocInfoRspData parseLocInfoRsp(LocationResp locationResp) {
        String string;
        if (locationResp != null && locationResp.resultCode == 0) {
            try {
                LocInfoRspData locInfoRspData = (LocInfoRspData) JsonUtil.sGson.fromJson(ServerApi.unpackFingerprint(locationResp.data), LocInfoRspData.class);
                if (locInfoRspData != null && !TextUtils.isEmpty(locationResp.submitLogId)) {
                    locInfoRspData.submitLogId = locationResp.submitLogId;
                }
                return locInfoRspData;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "paloc7irs", "java/lang/Exception", ProfileManager.VERSION);
                Logger.i(O.C("parseLocInfoRsp exception:", e.toString()));
                return null;
            }
        }
        if (locationResp == null) {
            string = "";
        } else {
            string = locationResp.toString();
        }
        Logger.i(O.C("LocationUtil parseLocInfoRsp error:", string));
        return null;
    }

    public static boolean checkCacheTime(long j, long j2) {
        return checkCacheTime(j, j2, true);
    }

    public static boolean isBetterLocation(Location location, Location location2) {
        return isBetterLocation(location, location2, null);
    }

    public static boolean isChineseChannel(double d, double d2) {
        ILocate locate = BDLocationExtrasService.getLocate(BDLocationConfig.getContext(), 1);
        if (locate == null) {
            return true;
        }
        return locate.isAMapDataAvailable(d, d2);
    }

    public static boolean isSameProvider(String str, String str2) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        }
        return str.equals(str2);
    }

    public static BDLocation transformLocationForLevel(BDLocation bDLocation, int i) {
        if (i == 4) {
            return bDLocation;
        }
        BDLocation bDLocation2 = new BDLocation(bDLocation);
        bDLocation2.setAccuracyLevel(i);
        return bDLocation2;
    }

    public static float calculateLineDistance(BDPoint bDPoint, BDPoint bDPoint2) {
        ILocate locate = BDLocationExtrasService.getLocate(BDLocationConfig.getContext(), 1);
        if (locate != null) {
            return locate.calculateLineDistance(bDPoint, bDPoint2);
        }
        return -1.0f;
    }

    public static int compareLocation(BDLocation bDLocation, BDLocation bDLocation2) {
        if (bDLocation2 != null && !bDLocation2.isEmpty()) {
            if (bDLocation != null && !bDLocation.isEmpty()) {
                return locationEqual(bDLocation, bDLocation2);
            }
            return 0;
        }
        return -1;
    }

    public static void checkBpeaCertNull(String str, Object obj) {
        LocationMonitor.certNullCheck(str, obj);
        if (BDLocationConfig.isCheckLocationBpea() && obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("check bpea is null");
            Logger.i(StringBuilderCache.release(sb));
            throw new BDLocationException("BPEA Cert Check error", "unknown", "88");
        }
    }

    public static BDLocation geocode(Context context, BDLocation bDLocation) {
        if (Geocoder.isPresent()) {
            Locale locale = BDLocationConfig.getLocale();
            if (locale == null) {
                locale = Locale.getDefault();
            }
            return addressesToBDLocation(new Geocoder(context, locale).getFromLocation(bDLocation.getLatitude(), bDLocation.getLongitude(), 10), bDLocation, "Android");
        }
        return null;
    }

    public static void startGetLocate(final LocationUploadExtra locationUploadExtra, final LocationUploadCallback locationUploadCallback) {
        if (BDLocationConfig.isUpload() && !BDLocationConfig.isRestrictedModeOn()) {
            AppExecutors.getInstance().networkIO().execute(new Runnable() { // from class: X.19zn
                @Override // java.lang.Runnable
                public final void run() {
                    LocationUtil.getLocationInfoMustInNetworkIOThreadPool(null, locationUploadExtra, locationUploadCallback);
                }
            });
        } else {
            locationUploadCallback.onError(new BDLocationException("upload is not allowed", "ByteLocation", "74").getMessage());
        }
    }

    public static boolean convertLocationToGCJ_O2(Location location, String str) {
        if (location != null && !"gcj02".equals(str)) {
            BDPoint bDPointConvertGCJ02 = convertGCJ02(new BDPoint(location.getLatitude(), location.getLongitude(), location.getProvider()));
            if (bDPointConvertGCJ02 == null) {
                if (isChineseRegion(null)) {
                    location.setLatitude(0.0d);
                    location.setLongitude(0.0d);
                }
            } else {
                double latitude = bDPointConvertGCJ02.getLatitude();
                double longitude = bDPointConvertGCJ02.getLongitude();
                if (isChineseChannel(latitude, longitude)) {
                    location.setLatitude(latitude);
                    location.setLongitude(longitude);
                    return true;
                }
            }
        }
        return false;
    }

    public static DeviceStatus getDeviceStatus(Context context, LocationTraceLogger locationTraceLogger) {
        DeviceStatus deviceStatus;
        if (BDLocationConfig.isUploadMccAndSystemRegionInfo()) {
            LocationMonitor.locationTraceLogBegin(locationTraceLogger, "get_device_status_duration");
            deviceStatus = new DeviceStatus();
            deviceStatus.deviceType = 2;
            deviceStatus.mccmnc = getSimOperator(context);
            Locale locale = BDLocationConfig.getLocale();
            if (locale == null) {
                locale = Locale.getDefault();
            }
            deviceStatus.language = locale.getLanguage();
            deviceStatus.region = locale.getCountry();
            deviceStatus.locale = locale.toString();
            deviceStatus.permission = PermissionManager.checkLocationPermissions(context, true);
            deviceStatus.restrictedMode = BDLocationConfig.getRestrictedMode();
            deviceStatus.isStrictRestrictedMode = BDLocationConfig.isStrictRestrictedMode();
            deviceStatus.locationMode = getLocationMode(context);
            deviceStatus.bluetoothSwitch = getbluetoothSwitch();
            deviceStatus.bluetoothPermission = PermissionManager.checkBluetoothScanPermission(context);
            deviceStatus.isWifiOpen = isWifiOpen();
        } else {
            deviceStatus = null;
        }
        LocationMonitor.locationTraceLogEnd(locationTraceLogger, "get_device_status_duration");
        return deviceStatus;
    }

    public static boolean isGoodLocation(BDLocation bDLocation, CacheConditionEntity cacheConditionEntity) {
        if (bDLocation == null) {
            if (cacheConditionEntity != null) {
                cacheConditionEntity.setConditionCode(1);
            }
            return false;
        }
        try {
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            if (!BDLocationConfig.isUseNewCacheStrategy() && timeInMillis - bDLocation.getTime() >= 30000) {
                Logger.i("CheckNewLocation not goodLocation");
                if (cacheConditionEntity != null) {
                    cacheConditionEntity.setConditionCode(10);
                }
                return false;
            }
            if (bDLocation.getAccuracy() > 500.0f) {
                if (cacheConditionEntity != null) {
                    cacheConditionEntity.setConditionCode(11);
                }
                return false;
            }
            if (bDLocation.getLocationType() == 3) {
                if (cacheConditionEntity != null) {
                    cacheConditionEntity.setConditionCode(12);
                }
                return false;
            }
            if (cacheConditionEntity != null) {
                cacheConditionEntity.setConditionCode(14);
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "isgoo1loc1", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(e.getMessage());
            if (cacheConditionEntity != null) {
                cacheConditionEntity.setConditionCode(13);
            }
            return false;
        }
    }

    public static int locationEqual(BDLocation bDLocation, BDLocation bDLocation2) {
        PlaceInfo placeInfo;
        PlaceInfo placeInfo2;
        PlaceInfo placeInfo3;
        LocationResult locationResult = bDLocation.getLocationResult();
        LocationResult locationResult2 = bDLocation2.getLocationResult();
        if (locationResult != null && locationResult2 != null) {
            PlaceInfo placeInfo4 = locationResult.country;
            if (placeInfo4 != null && (placeInfo3 = locationResult2.country) != null && placeInfo4.geoNameID != placeInfo3.geoNameID) {
                return 0;
            }
            PlaceInfo[] placeInfoArr = locationResult.subdivisions;
            PlaceInfo[] placeInfoArr2 = locationResult2.subdivisions;
            if (placeInfoArr != null && placeInfoArr2 != null && placeInfoArr.length > 0 && placeInfoArr2.length > 0) {
                PlaceInfo placeInfo5 = placeInfoArr[0];
                PlaceInfo placeInfo6 = placeInfoArr2[0];
                if (placeInfo5 != null && placeInfo6 != null && placeInfo5.geoNameID != placeInfo6.geoNameID) {
                    return 1;
                }
            }
            PlaceInfo placeInfo7 = locationResult.city;
            if (placeInfo7 != null && (placeInfo2 = locationResult2.city) != null && placeInfo7.geoNameID != placeInfo2.geoNameID) {
                return 2;
            }
            PlaceInfo placeInfo8 = locationResult.district;
            if (placeInfo8 != null && (placeInfo = locationResult2.district) != null && placeInfo8.geoNameID != placeInfo.geoNameID) {
                return 3;
            }
            return locationNameEqual(bDLocation, bDLocation2);
        }
        return -1;
    }

    public static LocInfoRspData uploadDeviceStatus(String str, int i) {
        RegionCountry regionCountry;
        if (BDLocationConfig.isUploadMccAndSystemRegionInfo() && !BDLocationConfig.isRestrictedModeOn()) {
            try {
                LocInfoRspData infoRsp = parseInfoRsp(ServerApi.uploadMccAndSystemRegionInfo(BDLocationConfig.getContext(), str, i));
                if (infoRsp != null && (regionCountry = infoRsp.regionCountry) != null) {
                    Logger.i(O.C("uploadDeviceStatus RegionCountry:", regionCountry.toString()));
                    BDLocationConfig.setRegionInChineseChannel(isRegionInChineseChannel(regionCountry.geoNameID));
                }
                return infoRsp;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "updevsta", "java/lang/Exception", ProfileManager.VERSION);
                Logger.d("upload device status error");
                return null;
            }
        }
        return null;
    }

    public static int locationNameEqual(BDLocation bDLocation, BDLocation bDLocation2) {
        if (!StringUtils.equal(bDLocation.getCountry(), bDLocation2.getCountry()) && !TextUtils.isEmpty(bDLocation.getCountry()) && !TextUtils.isEmpty(bDLocation2.getCountry())) {
            return 0;
        }
        if (!StringUtils.equal(bDLocation.getAdministrativeArea(), bDLocation2.getAdministrativeArea()) && !TextUtils.isEmpty(bDLocation.getAdministrativeArea()) && !TextUtils.isEmpty(bDLocation2.getAdministrativeArea())) {
            return 1;
        }
        if (!StringUtils.equal(bDLocation.getCity(), bDLocation2.getCity()) && !TextUtils.isEmpty(bDLocation.getCity()) && !TextUtils.isEmpty(bDLocation2.getCity())) {
            return 2;
        }
        if (!StringUtils.equal(bDLocation.getDistrict(), bDLocation2.getDistrict()) && !TextUtils.isEmpty(bDLocation.getDistrict()) && !TextUtils.isEmpty(bDLocation2.getDistrict())) {
            return 3;
        }
        if (!StringUtils.equal(bDLocation.getSubAdministrativeArea(), bDLocation2.getSubAdministrativeArea()) && !TextUtils.isEmpty(bDLocation.getSubAdministrativeArea()) && !TextUtils.isEmpty(bDLocation2.getSubAdministrativeArea())) {
            return 4;
        }
        return -1;
    }

    public static LocationInfo bdLocationToLocationInfo(BDLocation bDLocation, boolean z) {
        if (bDLocation == null) {
            return null;
        }
        LocationInfo locationInfo = new LocationInfo();
        try {
            locationInfo.country = bDLocation.getCountry();
            locationInfo.district = bDLocation.getDistrict();
            locationInfo.province = bDLocation.getAdministrativeArea();
            locationInfo.city = bDLocation.getCity();
            locationInfo.address = bDLocation.getAddress();
            locationInfo.street = bDLocation.getStreet();
            locationInfo.streetNum = bDLocation.getStreetNum();
            locationInfo.buildingId = bDLocation.getBuildingId();
            locationInfo.floor = bDLocation.getFloor();
            if (z) {
                locationInfo.latitude = bDLocation.getLatitude();
                locationInfo.longitude = bDLocation.getLongitude();
            }
            locationInfo.timestamp = bDLocation.getTime() / 1000;
            locationInfo.locateType = bDLocation.getLocationType();
            locationInfo.provider = bDLocation.getLocationSDKName();
            locationInfo.altitude = bDLocation.getAltitude();
            locationInfo.accuracy = bDLocation.getAccuracy();
            locationInfo.coordinateSystem = bDLocation.getCoordinateSystem();
            locationInfo.isMock = bDLocation.isMock();
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                locationInfo.altitudeAccuracy = bDLocation.getVerticalAccuracyMeters();
                locationInfo.speedAccuracyMetersPerSecond = bDLocation.getSpeedAccuracyMetersPerSecond();
                locationInfo.bearingAccuracyDegrees = bDLocation.getBearingAccuracyDegrees();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bearing", bDLocation.getBearing());
            jSONObject.put("speed", bDLocation.getSpeed());
            jSONObject.put("trusted_level", bDLocation.getTrustedLevel());
            jSONObject.put("location_detail", bDLocation.getLocationDetail());
            jSONObject.put("satellites", bDLocation.getSatellites());
            jSONObject.put("provider", bDLocation.getProvider());
            locationInfo.extra = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            locationInfo.elapsedRealtimeNanos = bDLocation.getElapsedRealtimeNanos();
            if (i >= 29) {
                locationInfo.elapsedRealtimeUncertaintyNanos = bDLocation.getElapsedRealtimeUncertaintyNanos();
            }
            if (bDLocation.getExtras() != null && !bDLocation.getExtras().isEmpty()) {
                locationInfo.sysExtras = bDLocation.getExtras().toString();
                return locationInfo;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.loc3", "bdloc1tloc1i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return locationInfo;
    }

    public static BDLocation composeGeocodeLocation(BDLocation bDLocation, BDLocation bDLocation2) {
        BDLocation bDLocation3 = new BDLocation(bDLocation);
        bDLocation3.setAddress(bDLocation2.getAddress());
        bDLocation3.setCity(bDLocation2.getCity());
        bDLocation3.setAdministrativeArea(bDLocation2.getAdministrativeArea());
        bDLocation3.setSubAdministrativeArea(bDLocation2.getSubAdministrativeArea());
        bDLocation3.setProvider(bDLocation2.getProvider());
        bDLocation3.setDistrict(bDLocation2.getDistrict());
        bDLocation3.setCountry(bDLocation2.getCountry());
        bDLocation3.setCityCode(bDLocation2.getCityCode());
        bDLocation3.setTown(bDLocation2.getTown());
        bDLocation3.setStreet(bDLocation2.getStreet());
        bDLocation3.setStreetNum(bDLocation2.getStreetNum());
        bDLocation3.setFloor(bDLocation2.getFloor());
        bDLocation3.setThirdPartLocation(bDLocation2.getThirdPartLocation());
        bDLocation3.setLocationSDKName(bDLocation2.getLocationSDKName());
        bDLocation3.setPoi(bDLocation2.getPoi());
        bDLocation3.setGCJ02(bDLocation2.getGCJ02());
        bDLocation3.setCountryCode(bDLocation2.getCountryCode());
        bDLocation3.setCountryLocalID(bDLocation2.getCountryLocalID());
        bDLocation3.setLocalID(bDLocation2.getLocalID());
        bDLocation3.setDistrictLocalID(bDLocation2.getDistrictLocalID());
        bDLocation3.setGeoNameID(bDLocation2.getGeoNameID());
        bDLocation3.setBdLBSResult(bDLocation2.getBdLBSResult());
        bDLocation3.setLocationResult(bDLocation2.getLocationResult());
        bDLocation3.setGeocodeSDKName(bDLocation2.getGeocodeSDKName());
        bDLocation3.setAoi(bDLocation2.getAoi());
        bDLocation3.setIsDisputed(bDLocation2.getIsDisputed());
        bDLocation3.setIsCompliance(bDLocation2.getIsCompliance());
        bDLocation3.setCountryId(bDLocation2.getCountryId());
        bDLocation3.setSubdivisionId(bDLocation2.getSubdivisionId());
        bDLocation3.setCityId(bDLocation2.getCityId());
        bDLocation3.setDistrictId(bDLocation2.getDistrictId());
        bDLocation3.setTownId(bDLocation2.getTownId());
        bDLocation3.setCountryAsciName(bDLocation2.getCountryAsciName());
        bDLocation3.setSubdivisionAsciName(bDLocation2.getSubdivisionAsciName());
        bDLocation3.setCityAsciName(bDLocation2.getCityAsciName());
        bDLocation3.setDistrictAsciName(bDLocation2.getDistrictAsciName());
        bDLocation3.setTownAsciName(bDLocation2.getTownAsciName());
        return bDLocation3;
    }

    public static BDLocation geoLocationResultToBDLocation(BDLocation bDLocation, BdGisResult bdGisResult) {
        LocationResult locationResult;
        BDLocation bDLocation2;
        if (bdGisResult == null || (locationResult = bdGisResult.location) == null) {
            return null;
        }
        if (bDLocation == null) {
            bDLocation2 = new BDLocation("bd_geocode", "unKnown");
            bDLocation2.setGeocodeSDKName("LBS");
        } else {
            bDLocation2 = new BDLocation(bDLocation);
        }
        PlaceInfo placeInfo = locationResult.country;
        if (placeInfo != null) {
            bDLocation2.setCountry(placeInfo.name);
            bDLocation2.setCountryCode(placeInfo.code);
            bDLocation2.setCountryId(placeInfo.geoNameID);
            bDLocation2.setCountryAsciName(placeInfo.asciName);
        }
        PlaceInfo[] placeInfoArr = locationResult.subdivisions;
        if (placeInfoArr != null && placeInfoArr.length > 0) {
            bDLocation2.setAdministrativeArea(placeInfoArr[0].name);
            bDLocation2.setSubdivisionId(placeInfoArr[0].geoNameID);
            bDLocation2.setSubdivisionAsciName(placeInfoArr[0].asciName);
        }
        PlaceInfo placeInfo2 = locationResult.city;
        if (placeInfo2 != null) {
            bDLocation2.setCity(placeInfo2.name);
            bDLocation2.setLocalID(placeInfo2.localID);
            bDLocation2.setGeoNameID(String.valueOf(placeInfo2.geoNameID));
            bDLocation2.setCityId(placeInfo2.geoNameID);
            bDLocation2.setCityAsciName(placeInfo2.asciName);
        }
        PlaceInfo placeInfo3 = locationResult.district;
        if (placeInfo3 != null) {
            bDLocation2.setDistrict(placeInfo3.name);
            bDLocation2.setDistrictId(placeInfo3.geoNameID);
            bDLocation2.setDistrictAsciName(placeInfo3.asciName);
            bDLocation2.setDistrictLocalID(placeInfo3.localID);
        }
        RuralInfo ruralInfo = locationResult.town;
        if (ruralInfo != null) {
            bDLocation2.setTown(ruralInfo.name);
            bDLocation2.setTownId(ruralInfo.geoNameID);
            bDLocation2.setTownAsciName(ruralInfo.asciName);
        }
        RuralInfo ruralInfo2 = locationResult.village;
        if (ruralInfo2 != null) {
            bDLocation2.setVillage(ruralInfo2.name);
            bDLocation2.setVillageId(ruralInfo2.geoNameID);
            bDLocation2.setVillageAsciName(ruralInfo2.asciName);
        }
        GPSResult gPSResult = locationResult.gps;
        if (gPSResult != null) {
            double d = gPSResult.latitude;
            if (d != 0.0d && d != 0.0d) {
                bDLocation2.setLatitude(d);
                bDLocation2.setLongitude(gPSResult.longitude);
                bDLocation2.setTime(Long.valueOf(gPSResult.timestamp).longValue() * 1000);
                bDLocation2.setHasServerLatLng(true);
            }
        }
        Place place = locationResult.place;
        if (place != null) {
            if (!CollectionUtil.isEmpty(place.addressLines)) {
                bDLocation2.setAddress(place.addressLines.get(0));
            }
            List<GeoPoiEntity> list = place.geoAoiList;
            if (list != null) {
                bDLocation2.setGeoAoiList(list);
            }
            List<GeoPoiEntity> list2 = place.geoPoiList;
            if (list2 != null) {
                bDLocation2.setGeoPoiList(list2);
            }
            bDLocation2.setGeoFormattedAddress(place.geoFormattedAddress);
        }
        if (bdGisResult.isDisputed && placeInfo == null && placeInfoArr == null && placeInfo2 == null && placeInfo3 == null && place == null) {
            bDLocation2 = new BDLocation("", "");
        }
        bDLocation2.setIsDisputed(bdGisResult.isDisputed);
        bDLocation2.setIsCompliance(true);
        bDLocation2.setLocationResult(locationResult);
        bDLocation2.setServerLocateSuccess(true);
        return bDLocation2;
    }

    public static BDLocation locationResultToBDLocation(BDLocation bDLocation, LocationResult locationResult) {
        BDLocation bDLocation2;
        if (locationResult == null) {
            return null;
        }
        if (bDLocation == null) {
            bDLocation2 = new BDLocation("bd_geocode", "unKnown");
            bDLocation2.setGeocodeSDKName("LBS");
        } else {
            bDLocation2 = new BDLocation(bDLocation);
        }
        PlaceInfo placeInfo = locationResult.country;
        if (placeInfo != null) {
            bDLocation2.setCountry(placeInfo.name);
            bDLocation2.setCountryCode(placeInfo.code);
            bDLocation2.setCountryId(placeInfo.geoNameID);
            bDLocation2.setCountryAsciName(placeInfo.asciName);
            bDLocation2.setCountryLocalID(placeInfo.localID);
        }
        Place place = locationResult.place;
        if (place != null && !CollectionUtil.isEmpty(place.addressLines)) {
            bDLocation2.setAddress(place.addressLines.get(0));
        }
        PlaceInfo[] placeInfoArr = locationResult.subdivisions;
        if (placeInfoArr != null && placeInfoArr.length > 0) {
            bDLocation2.setAdministrativeArea(placeInfoArr[0].name);
            bDLocation2.setSubdivisionId(placeInfoArr[0].geoNameID);
            bDLocation2.setSubdivisionAsciName(placeInfoArr[0].asciName);
        }
        if (placeInfoArr != null && placeInfoArr.length > 1) {
            bDLocation2.setSubAdministrativeArea(placeInfoArr[1].name);
        }
        PlaceInfo placeInfo2 = locationResult.city;
        if (placeInfo2 != null) {
            bDLocation2.setCity(placeInfo2.name);
            bDLocation2.setLocalID(placeInfo2.localID);
            bDLocation2.setGeoNameID(String.valueOf(placeInfo2.geoNameID));
            bDLocation2.setCityId(placeInfo2.geoNameID);
            bDLocation2.setCityAsciName(placeInfo2.asciName);
        }
        PlaceInfo placeInfo3 = locationResult.district;
        if (placeInfo3 != null) {
            bDLocation2.setDistrict(placeInfo3.name);
            bDLocation2.setDistrictId(placeInfo3.geoNameID);
            bDLocation2.setDistrictAsciName(placeInfo3.asciName);
            bDLocation2.setDistrictLocalID(placeInfo3.localID);
        }
        RuralInfo ruralInfo = locationResult.town;
        if (ruralInfo != null) {
            bDLocation2.setTown(ruralInfo.name);
            bDLocation2.setTownId(ruralInfo.geoNameID);
            bDLocation2.setTownAsciName(ruralInfo.asciName);
        }
        RuralInfo ruralInfo2 = locationResult.village;
        if (ruralInfo2 != null) {
            bDLocation2.setVillage(ruralInfo2.name);
            bDLocation2.setVillageId(ruralInfo2.geoNameID);
            bDLocation2.setVillageAsciName(ruralInfo2.asciName);
        }
        GPSResult gPSResult = locationResult.gps;
        if (gPSResult != null) {
            double d = gPSResult.latitude;
            if (d != 0.0d && d != 0.0d) {
                bDLocation2.setLatitude(d);
                bDLocation2.setLongitude(gPSResult.longitude);
                bDLocation2.setCoordinateSystem(gPSResult.coordinateSystem);
                bDLocation2.setHasServerLatLng(true);
            }
            bDLocation2.setLocationType(gPSResult.locateType);
        }
        List<PoiInfoEntity> list = locationResult.poiList;
        if (list != null) {
            Collections.sort(list);
            bDLocation2.setPoiEntities(locationResult.poiList);
        }
        List<PoiInfoEntity> list2 = locationResult.aoiList;
        if (list2 != null) {
            Collections.sort(list2);
            bDLocation2.setAoiEntities(locationResult.aoiList);
        }
        if (locationResult.isDisputed && placeInfo == null && placeInfoArr == null && placeInfo2 == null && placeInfo3 == null && place == null) {
            bDLocation2 = new BDLocation("", "");
        }
        bDLocation2.setIsDisputed(locationResult.isDisputed);
        bDLocation2.setIsCompliance(true);
        bDLocation2.setLocationResult(locationResult);
        if (!TextUtils.isEmpty(locationResult.timestamp)) {
            bDLocation2.setTime(Long.valueOf(locationResult.timestamp).longValue() * 1000);
        }
        JsonObject jsonObject = locationResult.extra;
        if (jsonObject != null) {
            bDLocation2.setExtra(jsonObject.toString());
        }
        String str = locationResult.locateMethod;
        if (str != null) {
            bDLocation2.setServerLocateMethod(str);
        }
        bDLocation2.setServerLocateSuccess(true);
        return bDLocation2;
    }

    public static /* synthetic */ void lambda$startLocateUpload$0(BDLocation bDLocation, LocationUploadExtra locationUploadExtra, LocationUploadCallback locationUploadCallback) {
        try {
            if (allowUploadLocationInfo()) {
                getLocationInfoMustInNetworkIOThreadPool(bDLocation, locationUploadExtra, locationUploadCallback);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "lam8loc3upl4", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("startLocateUpload", e);
            if (locationUploadCallback != null) {
                locationUploadCallback.onError(e.getMessage());
            }
        }
    }

    public static void startLocateUpload(final BDLocation bDLocation, final LocationUploadExtra locationUploadExtra, final LocationUploadCallback locationUploadCallback) {
        if (BDLocationConfig.isUpload() && !BDLocationConfig.isRestrictedModeOn()) {
            AppExecutors.getInstance().networkIO().execute(new Runnable() { // from class: X.19zh
                @Override // java.lang.Runnable
                public final void run() {
                    LocationUtil.lambda$startLocateUpload$0(bDLocation, locationUploadExtra, locationUploadCallback);
                }
            });
        } else {
            locationUploadCallback.onError(new BDLocationException("upload is not allowed", bDLocation.getLocationSDKName(), "74").getMessage());
        }
    }

    public static BDLocation addressesToBDLocation(List<Address> list, BDLocation bDLocation, String str) {
        if (CollectionUtil.isEmpty(list)) {
            return null;
        }
        BDLocation bDLocation2 = new BDLocation(bDLocation);
        bDLocation2.setGeocodeSDKName(str);
        Iterator<Address> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Address next = it.next();
            if (next.hasLatitude() && next.hasLongitude()) {
                bDLocation2.setCountry(com_bytedance_bdlocation_LocationUtil_79102669_android_location_Address_getCountryName(next));
                bDLocation2.setAdministrativeArea(next.getAdminArea());
                bDLocation2.setSubAdministrativeArea(next.getSubAdminArea());
                bDLocation2.setCity(next.getLocality());
                bDLocation2.setDistrict(next.getSubLocality());
                bDLocation2.setStreet(next.getThoroughfare());
                bDLocation2.setStreetNum(next.getSubThoroughfare());
                bDLocation2.setAddress(next.getAddressLine(0));
                bDLocation2.setPoi(next.getFeatureName());
                break;
            }
        }
        return bDLocation2;
    }

    public static String allowUseLocation(boolean z, boolean z2, boolean z3) {
        if (z3 && checkBackground()) {
            Logger.i("check allowUseLocation isBackground");
            return "36";
        }
        if (BDLocationConfig.isRestrictedModeOn()) {
            Logger.i("check allowUseLocation isRestrictedModeOn");
            return "64";
        }
        if (z && !needLocate()) {
            Logger.i("check allowUseLocation NO_PERMISSION");
            return "30";
        }
        if (z2 && !isLocationEnabled()) {
            Logger.i("check allowUseLocation ERROR_DEVICE_LOCATION_DISABLE");
            return "86";
        }
        return ProfileManager.VERSION;
    }

    public static boolean checkCacheTime(long j, long j2, boolean z) {
        if (j == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationCache currentTimeMillis:");
        sb.append(jCurrentTimeMillis);
        sb.append("-locationTime:");
        sb.append(j);
        sb.append("-cacheTimeMS:");
        sb.append(j2);
        sb.append("-needDefaultCache:");
        sb.append(z);
        Logger.i(StringBuilderCache.release(sb));
        if (z) {
            j2 += 5000;
        }
        if (Math.abs(jCurrentTimeMillis - j) >= j2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0007, code lost:
    
        if (com.bytedance.bdlocation.client.BDLocationConfig.isUploadBaseSite() != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.bdlocation.network.model.BaseStation getCurrentStation(android.content.Context r6, java.lang.Object r7, boolean r8) {
        /*
            r5 = 0
            if (r8 != 0) goto L9
            boolean r0 = com.bytedance.bdlocation.client.BDLocationConfig.isUploadBaseSite()     // Catch: java.lang.Exception -> L34
            if (r0 == 0) goto L45
        L9:
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L34
            com.bytedance.bdlocation.utils.cell.BaseStationHelper r0 = new com.bytedance.bdlocation.utils.cell.BaseStationHelper     // Catch: java.lang.Exception -> L34
            r0.<init>(r6)     // Catch: java.lang.Exception -> L34
            com.bytedance.bdlocation.network.model.BaseStation r5 = r0.getCurrentStation(r7, r8)     // Catch: java.lang.Exception -> L34
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L34
            java.lang.String r0 = "locationmonitor basestation duration is: "
            r2.append(r0)     // Catch: java.lang.Exception -> L34
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L34
            long r0 = r0 - r3
            r2.append(r0)     // Catch: java.lang.Exception -> L34
            java.lang.String r0 = "ms"
            r2.append(r0)     // Catch: java.lang.Exception -> L34
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Exception -> L34
            com.bytedance.bdlocation.log.Logger.i(r0)     // Catch: java.lang.Exception -> L34
            return r5
        L34:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bdl.loc3"
            java.lang.String r0 = "gcusta15"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = ""
            com.bytedance.bdlocation.log.Logger.e(r0, r4)
        L45:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdlocation.LocationUtil.getCurrentStation(android.content.Context, java.lang.Object, boolean):com.bytedance.bdlocation.network.model.BaseStation");
    }

    public static void getLocationInfoMustInNetworkIOThreadPool(BDLocation bDLocation, final LocationUploadExtra locationUploadExtra, final LocationUploadCallback locationUploadCallback) {
        boolean zIsOnceLocation;
        JsonArray wifiData;
        final Object bpeaCert;
        final LocationTraceLogger locationTraceLogger;
        boolean zIsWifiCache;
        boolean zIsRecommendWifiResults;
        final RefreshBaseStationInfo refreshBaseStationInfo;
        if (locationUploadExtra != null) {
            bpeaCert = locationUploadExtra.getBpeaCert();
            wifiData = locationUploadExtra.getWifiData();
            zIsWifiCache = locationUploadExtra.isWifiCache();
            zIsOnceLocation = locationUploadExtra.isOnceLocation();
            locationTraceLogger = locationUploadExtra.getLocationTraceLogger();
            zIsRecommendWifiResults = locationUploadExtra.isRecommendWifiResults();
        } else {
            zIsOnceLocation = true;
            wifiData = null;
            bpeaCert = null;
            locationTraceLogger = null;
            zIsWifiCache = false;
            zIsRecommendWifiResults = true;
        }
        final DeviceStatus deviceStatus = getDeviceStatus(BDLocationConfig.getContext(), locationTraceLogger);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLocationInfo isUploadFreshBaseStation: ");
        sb.append(BDLocationConfig.isUploadFreshBaseStation());
        Logger.i(StringBuilderCache.release(sb));
        LocationMonitor.locationTracePutCategoryData(locationTraceLogger, "is_upload_fresh_base_station", Boolean.valueOf(BDLocationConfig.isUploadFreshBaseStation()));
        if (BDLocationConfig.isUploadFreshBaseStation()) {
            refreshBaseStationInfo = new RefreshBaseStationInfo();
        } else {
            refreshBaseStationInfo = null;
        }
        final DeviceLocation deviceLocation = getDeviceLocation(bDLocation, bpeaCert, locationTraceLogger, refreshBaseStationInfo);
        if (BDLocationConfig.isMockEnable()) {
            if (!TextUtils.isEmpty(BDLocationConfig.getMockWifiName())) {
                deviceLocation.wifiInfo = WifiUtil.getMockWifiJson();
            }
            deviceLocation.baseLocation = null;
            startUploadLocationMustInNetworkIOThreadPool(deviceLocation, deviceStatus, locationUploadExtra, locationUploadCallback, false);
            return;
        }
        if (BDLocationConfig.isAsyncScanWifi() && zIsOnceLocation && bDLocation != null) {
            Logger.i("getLocationInfo asyncScanWifi");
            deviceLocation.wifiInfo = wifiData;
            if (BDLocationConfig.isCollectLightInfo()) {
                SensorInfoManager.getInstance().unregisterListener(5);
                deviceLocation.lightInfoList = SensorInfoManager.getInstance().getLightInfoList();
            }
            if (zIsWifiCache) {
                deviceStatus.isWifiCache = "true";
            } else {
                deviceStatus.isWifiCache = "false";
            }
            startUploadLocationMustInNetworkIOThreadPool(deviceLocation, deviceStatus, locationUploadExtra, locationUploadCallback, zIsRecommendWifiResults);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        WifiUtil.getWifiInfoJsonAsync(BDLocationConfig.getContext(), new WifiUtil.WifiInfoJsonCallback() { // from class: com.bytedance.bdlocation.LocationUtil.1
            @Override // com.bytedance.bdlocation.scan.wifi.WifiUtil.WifiInfoJsonCallback
            public void onFailed(BDLocationException bDLocationException) {
                if (BDLocationConfig.isCollectLightInfo()) {
                    SensorInfoManager.getInstance().unregisterListener(5);
                    deviceLocation.lightInfoList = SensorInfoManager.getInstance().getLightInfoList();
                }
                if (LocationUtil.getFreshBaseStation(bpeaCert, deviceLocation, locationTraceLogger, refreshBaseStationInfo)) {
                    deviceLocation.baseLocation = LocationUtil.getBaseStation(BDLocationConfig.getContext(), bpeaCert, null, false, null);
                }
                BaseStation baseStation = deviceLocation.baseLocation;
                if (baseStation != null) {
                    LocationMonitor.locationTracePutMetricData(locationTraceLogger, "upload_base_station_info_gap", baseStation.baseStationGap);
                }
                LocationUtil.startUploadLocationMustInNetworkIOThreadPool(deviceLocation, deviceStatus, locationUploadExtra, locationUploadCallback, false);
            }

            @Override // com.bytedance.bdlocation.scan.wifi.WifiUtil.WifiInfoJsonCallback
            public void onWifiInfoJson(JsonArray jsonArray, boolean z, boolean z2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LocationUtil scan wifi intervalTime:");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                Logger.i(StringBuilderCache.release(sb2));
                deviceLocation.wifiInfo = jsonArray;
                if (BDLocationConfig.isCollectLightInfo()) {
                    SensorInfoManager.getInstance().unregisterListener(5);
                    deviceLocation.lightInfoList = SensorInfoManager.getInstance().getLightInfoList();
                }
                if (z) {
                    deviceStatus.isWifiCache = "true";
                } else {
                    deviceStatus.isWifiCache = "false";
                }
                if (LocationUtil.getFreshBaseStation(bpeaCert, deviceLocation, locationTraceLogger, refreshBaseStationInfo)) {
                    deviceLocation.baseLocation = LocationUtil.getBaseStation(BDLocationConfig.getContext(), bpeaCert, null, false, null);
                }
                BaseStation baseStation = deviceLocation.baseLocation;
                if (baseStation != null) {
                    LocationMonitor.locationTracePutMetricData(locationTraceLogger, "upload_base_station_info_gap", baseStation.baseStationGap);
                }
                LocationUtil.startUploadLocationMustInNetworkIOThreadPool(deviceLocation, deviceStatus, locationUploadExtra, locationUploadCallback, z2);
            }
        }, bpeaCert, locationTraceLogger);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isBetterLocation(android.location.Location r9, android.location.Location r10, com.bytedance.bdlocation.entity.CacheConditionEntity r11) {
        /*
            r8 = 0
            r5 = 1
            if (r9 != 0) goto La
            if (r11 == 0) goto L9
            r11.setConditionCode(r5)
        L9:
            return r8
        La:
            if (r10 != 0) goto L13
            if (r11 == 0) goto L12
            r0 = 5
            r11.setConditionCode(r0)
        L12:
            return r5
        L13:
            boolean r0 = com.bytedance.bdlocation.client.BDLocationConfig.isUseNewCacheStrategy()
            if (r0 == 0) goto L1e
            boolean r0 = newIsBetterLocation(r9, r10, r11)
            return r0
        L1e:
            long r6 = r9.getTime()     // Catch: java.lang.Exception -> L9d
            long r0 = r10.getTime()     // Catch: java.lang.Exception -> L9d
            long r6 = r6 - r0
            r1 = 120000(0x1d4c0, double:5.9288E-319)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 <= 0) goto L30
            r4 = 1
            goto L31
        L30:
            r4 = 0
        L31:
            r1 = -120000(0xfffffffffffe2b40, double:NaN)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 >= 0) goto L47
            r3 = 1
        L39:
            r1 = 0
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 <= 0) goto L45
            r6 = 1
        L40:
            if (r4 == 0) goto L4e
            if (r11 == 0) goto L4d
            goto L49
        L45:
            r6 = 0
            goto L40
        L47:
            r3 = 0
            goto L39
        L49:
            r0 = 6
            r11.setConditionCode(r0)     // Catch: java.lang.Exception -> L9d
        L4d:
            return r5
        L4e:
            if (r3 == 0) goto L56
            java.lang.String r0 = "CheckNewLocation isSignificantlyOlder"
            com.bytedance.bdlocation.log.Logger.i(r0)     // Catch: java.lang.Exception -> L9d
            return r8
        L56:
            float r1 = r9.getAccuracy()     // Catch: java.lang.Exception -> L9d
            float r0 = r10.getAccuracy()     // Catch: java.lang.Exception -> L9d
            float r1 = r1 - r0
            int r1 = (int) r1     // Catch: java.lang.Exception -> L9d
            if (r1 <= 0) goto L63
            goto L69
        L63:
            r4 = 0
            if (r1 >= 0) goto L6a
            r3 = 1
        L67:
            r2 = 0
            goto L70
        L69:
            r4 = 1
        L6a:
            r3 = 0
            r0 = 200(0xc8, float:2.8E-43)
            if (r1 <= r0) goto L67
            r2 = 1
        L70:
            java.lang.String r1 = r9.getProvider()     // Catch: java.lang.Exception -> L9d
            java.lang.String r0 = r10.getProvider()     // Catch: java.lang.Exception -> L9d
            boolean r0 = isSameProvider(r1, r0)     // Catch: java.lang.Exception -> L9d
            if (r3 == 0) goto L85
            if (r11 == 0) goto L84
            r0 = 7
            r11.setConditionCode(r0)     // Catch: java.lang.Exception -> L9d
        L84:
            return r5
        L85:
            if (r6 == 0) goto Lb0
            if (r4 != 0) goto L91
            if (r11 == 0) goto L90
            r0 = 8
            r11.setConditionCode(r0)     // Catch: java.lang.Exception -> L9d
        L90:
            return r5
        L91:
            if (r2 != 0) goto Lb0
            if (r0 == 0) goto Lb0
            if (r11 == 0) goto L9c
            r0 = 9
            r11.setConditionCode(r0)     // Catch: java.lang.Exception -> L9d
        L9c:
            return r5
        L9d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bdl.loc3"
            java.lang.String r0 = "isbetloc1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = r4.getMessage()
            com.bytedance.bdlocation.log.Logger.i(r0)
        Lb0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdlocation.LocationUtil.isBetterLocation(android.location.Location, android.location.Location, com.bytedance.bdlocation.entity.CacheConditionEntity):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002c A[Catch: Exception -> 0x0075, TryCatch #0 {Exception -> 0x0075, blocks: (B:3:0x0001, B:17:0x0027, B:19:0x002c, B:30:0x0046, B:33:0x0056, B:38:0x0061, B:44:0x006f), top: B:49:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean newIsBetterLocation(android.location.Location r9, android.location.Location r10, com.bytedance.bdlocation.entity.CacheConditionEntity r11) {
        /*
            r8 = 0
            long r4 = r9.getTime()     // Catch: java.lang.Exception -> L75
            long r0 = r10.getTime()     // Catch: java.lang.Exception -> L75
            long r4 = r4 - r0
            r1 = 120000(0x1d4c0, double:5.9288E-319)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            r7 = 1
            if (r0 <= 0) goto L14
            r3 = 1
            goto L15
        L14:
            r3 = 0
        L15:
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L22
            r6 = 1
        L1c:
            r5 = 0
        L1d:
            if (r3 == 0) goto L2c
            if (r11 == 0) goto L2b
            goto L27
        L22:
            r6 = 0
            if (r0 >= 0) goto L1c
            r5 = 1
            goto L1d
        L27:
            r0 = 6
            r11.setConditionCode(r0)     // Catch: java.lang.Exception -> L75
        L2b:
            return r7
        L2c:
            float r1 = r9.getAccuracy()     // Catch: java.lang.Exception -> L75
            float r0 = r10.getAccuracy()     // Catch: java.lang.Exception -> L75
            float r1 = r1 - r0
            int r1 = (int) r1     // Catch: java.lang.Exception -> L75
            if (r1 <= 0) goto L39
            goto L3f
        L39:
            r4 = 0
            if (r1 >= 0) goto L40
            r3 = 1
        L3d:
            r2 = 0
            goto L46
        L3f:
            r4 = 1
        L40:
            r3 = 0
            r0 = 200(0xc8, float:2.8E-43)
            if (r1 <= r0) goto L3d
            r2 = 1
        L46:
            java.lang.String r1 = r9.getProvider()     // Catch: java.lang.Exception -> L75
            java.lang.String r0 = r10.getProvider()     // Catch: java.lang.Exception -> L75
            boolean r0 = isSameProvider(r1, r0)     // Catch: java.lang.Exception -> L75
            if (r3 == 0) goto L5b
            if (r11 == 0) goto L5a
            r0 = 7
            r11.setConditionCode(r0)     // Catch: java.lang.Exception -> L75
        L5a:
            return r7
        L5b:
            if (r5 != 0) goto L67
            if (r4 != 0) goto L67
            if (r11 == 0) goto L66
            r0 = 8
            r11.setConditionCode(r0)     // Catch: java.lang.Exception -> L75
        L66:
            return r7
        L67:
            if (r6 == 0) goto L88
            if (r2 != 0) goto L88
            if (r0 == 0) goto L88
            if (r11 == 0) goto L74
            r0 = 9
            r11.setConditionCode(r0)     // Catch: java.lang.Exception -> L75
        L74:
            return r7
        L75:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bdl.loc3"
            java.lang.String r0 = "neisbetloc1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = r4.getMessage()
            com.bytedance.bdlocation.log.Logger.i(r0)
        L88:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdlocation.LocationUtil.newIsBetterLocation(android.location.Location, android.location.Location, com.bytedance.bdlocation.entity.CacheConditionEntity):boolean");
    }

    public static DeviceLocation getDeviceLocation(BDLocation bDLocation, Object obj, LocationTraceLogger locationTraceLogger, RefreshBaseStationInfo refreshBaseStationInfo) {
        if (BDLocationConfig.isUploadLocation()) {
            DeviceLocation deviceLocation = new DeviceLocation();
            deviceLocation.baseLocation = getBaseStation(BDLocationConfig.getContext(), obj, locationTraceLogger, true, refreshBaseStationInfo);
            if (bDLocation != null) {
                deviceLocation.sysLocation = bdLocationToLocationInfo(bDLocation, BDLocationConfig.isUploadGPS());
            }
            return deviceLocation;
        }
        return null;
    }

    public static BdGisResult getGeocodeResult(double d, double d2, int i, int i2) throws BDLocationException {
        BdGisResult gisResultOld;
        if (BDLocationConfig.isRestrictedModeOn()) {
            return null;
        }
        try {
            if (BDLocationConfig.useNewReverseGeoLocationApi()) {
                gisResultOld = ServerApi.getGisResult(d, d2, i, i2);
            } else {
                gisResultOld = ServerApi.getGisResultOld(d, d2, i, i2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GisResult:");
            sb.append(gisResultOld);
            Logger.d(StringBuilderCache.release(sb));
            return gisResultOld;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "ggeo2res", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getGeocodeResult exception:");
            sb2.append(e.toString());
            Logger.i(StringBuilderCache.release(sb2));
            throw new BDLocationException("get_geocode_result_error", "bdlocation", "78");
        }
    }

    public static boolean getFreshBaseStation(Object obj, DeviceLocation deviceLocation, LocationTraceLogger locationTraceLogger, RefreshBaseStationInfo refreshBaseStationInfo) {
        boolean z;
        String str;
        if (refreshBaseStationInfo == null) {
            Logger.i("getFreshBaseStation refreshBaseStationInfo is null");
            return false;
        }
        long freshBaseStationTimeout = BDLocationConfig.getFreshBaseStationTimeout();
        if (freshBaseStationTimeout < 0) {
            Logger.i("getFreshBaseStation reset freshBaseStationTimeout");
            freshBaseStationTimeout = 0;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!refreshBaseStationInfo.downLatch.await(freshBaseStationTimeout, TimeUnit.MILLISECONDS)) {
                z = true;
            } else {
                z = false;
            }
            LocationMonitor.locationTracePutCategoryData(locationTraceLogger, "refresh_base_station_info_timeout", Boolean.valueOf(z));
            LocationMonitor.locationTracePutMetricData(locationTraceLogger, "refresh_base_station_info_await_duration", System.currentTimeMillis() - jCurrentTimeMillis);
            LocationMonitor.locationTracePutMetricData(locationTraceLogger, "fresh_base_station_timeout", freshBaseStationTimeout);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFreshBaseStation freshBaseStationTimeout: ");
            sb.append(freshBaseStationTimeout);
            sb.append(", isTimeout: ");
            sb.append(z);
            sb.append(", await interval: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            Logger.i(StringBuilderCache.release(sb));
            BaseStation baseStation = refreshBaseStationInfo.getBaseStation();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getFreshBaseStation refreshBaseStationInfo.getBaseStation is ");
            if (baseStation == null) {
                str = "null";
            } else {
                str = "not null";
            }
            sb2.append(str);
            Logger.i(StringBuilderCache.release(sb2));
            if (z) {
                Logger.i("getFreshBaseStation refreshBaseStationInfo.downLatch.await is timeout");
                return true;
            }
            if (BDLocationConfig.getBaseStationInfoType() == 1 && baseStation != null) {
                Logger.i("getFreshBaseStation get refreshBaseStationInfo");
                deviceLocation.baseLocation = baseStation;
                LocationMonitor.locationTracePutCategoryData(locationTraceLogger, "only_use_refresh_base_station_info", Boolean.TRUE);
                return false;
            }
            Logger.i("getFreshBaseStation get allBaseStationInfo");
            deviceLocation.baseLocation = getBaseStation(BDLocationConfig.getContext(), obj, null, false, null);
            LocationMonitor.locationTracePutCategoryData(locationTraceLogger, "only_use_refresh_base_station_info", Boolean.FALSE);
            return false;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "getFreshBaseStation", "java/lang/InterruptedException", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getFreshBaseStation downLatch.await error:");
            sb3.append(e);
            Logger.e(StringBuilderCache.release(sb3));
            return true;
        }
    }

    public static void startLightLocationUpload(boolean z, LocationUploadExtra locationUploadExtra, Object obj, LightLocationCallback lightLocationCallback) {
        try {
            if (allowUploadLocationInfo()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                DeviceStatus lightDeviceStatus = getLightDeviceStatus(BDLocationConfig.getContext());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getLightDeviceStatusTime:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                Logger.i(StringBuilderCache.release(sb));
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                DeviceLocation deviceLocation = new DeviceLocation();
                if (BDLocationConfig.enableLightLocationNewPolicy()) {
                    if (!BDLightLocationCache.isGetWifiCacheList()) {
                        deviceLocation.wifiInfo = getWifiInfoJson();
                        if (!BDLightLocationCache.isGetCellCache()) {
                            deviceLocation.baseLocation = BDLightLocationCache.getColdBootBaseStation();
                        }
                    }
                    if (deviceLocation.baseLocation == null && deviceLocation.wifiInfo == null) {
                        if (lightLocationCallback != null) {
                            lightLocationCallback.onError("128", "wifi list already upload in v2");
                            return;
                        }
                        return;
                    }
                } else {
                    if (z) {
                        deviceLocation.baseLocation = BDLightLocationCache.getColdBootBaseStation();
                        deviceLocation.wifiInfo = getWifiInfoJson();
                    }
                    if (deviceLocation.baseLocation == null) {
                        deviceLocation.baseLocation = getCurrentStation(BDLocationConfig.getContext(), obj, false);
                    }
                }
                locationUploadExtra.setCurrentStationDuration(System.currentTimeMillis() - jCurrentTimeMillis2);
                if (deviceLocation.baseLocation == null && deviceLocation.wifiInfo == null) {
                    if (lightLocationCallback != null) {
                        lightLocationCallback.onError("118", "get current cell info error");
                        return;
                    }
                    return;
                }
                lightLocationCallback.onSuccess(ServerApi.uploadLightLocation(deviceLocation, lightDeviceStatus, locationUploadExtra), locationUploadExtra);
                return;
            }
            lightLocationCallback.onError("120", "get current cell info error");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "stligloc1up", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("startLocateUpload", e);
            if (lightLocationCallback != null) {
                lightLocationCallback.onError("122", e.getMessage());
            }
        }
    }

    public static void startUploadLocationMustInNetworkIOThreadPool(DeviceLocation deviceLocation, DeviceStatus deviceStatus, LocationUploadExtra locationUploadExtra, LocationUploadCallback locationUploadCallback, boolean z) {
        boolean z2;
        LocationResp locationRespUploadLocationInfoMustInNetworkIOThreadPool = ServerApi.uploadLocationInfoMustInNetworkIOThreadPool(deviceLocation, deviceStatus, locationUploadExtra);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationUtil startLocation locationResp:");
        if (locationRespUploadLocationInfoMustInNetworkIOThreadPool == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        Logger.i(StringBuilderCache.release(sb));
        if (locationUploadCallback != null) {
            locationUploadCallback.onSuccess(locationRespUploadLocationInfoMustInNetworkIOThreadPool, z);
        }
    }

    public static BaseStation getBaseStation(Context context, Object obj, LocationTraceLogger locationTraceLogger, boolean z, RefreshBaseStationInfo refreshBaseStationInfo) {
        BaseStation baseStation = null;
        try {
            if (BDLocationConfig.isUploadBaseSite()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                LocationMonitor.locationTraceLogBegin(locationTraceLogger, "get_cell_duration");
                baseStation = new BaseStationHelper(context).getBaseStation(obj, z, refreshBaseStationInfo);
                LocationMonitor.locationTraceLogEnd(locationTraceLogger, "get_cell_duration");
                LocationMonitor.fetchStationDuration(SystemClock.elapsedRealtime() - jElapsedRealtime);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("locationmonitor basestation duration is: ");
                sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                sb.append("ms");
                Logger.i(StringBuilderCache.release(sb));
                return baseStation;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.loc3", "gbassta15", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("", e);
        }
        return baseStation;
    }
}
