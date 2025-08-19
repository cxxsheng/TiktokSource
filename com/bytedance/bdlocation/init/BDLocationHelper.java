package com.bytedance.bdlocation.init;

import O.O;
import X.C1A00;
import X.C21761319zM;
import X.RunnableC21762419zX;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.ISceneStatusCallback;
import com.bytedance.bdlocation.callback.LightLocationSubmitNotification;
import com.bytedance.bdlocation.callback.LocationNotification;
import com.bytedance.bdlocation.callback.LocationSubmitNotification;
import com.bytedance.bdlocation.callback.RegionUploadCallback;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.BDPoint;
import com.bytedance.bdlocation.entity.gis.BdGisResult;
import com.bytedance.bdlocation.entity.region.RegionBean;
import com.bytedance.bdlocation.event.LocationEvent;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.monitor.LocationMonitorUtil;
import com.bytedance.bdlocation.network.ServerApi;
import com.bytedance.bdlocation.network.model.BaseStation;
import com.bytedance.bdlocation.network.model.WifiInfo;
import com.bytedance.bdlocation.notification.SubmitNotification;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.permission.request.RequestPermissionUtils;
import com.bytedance.bdlocation.scan.wifi.WifiInfoModule;
import com.bytedance.bdlocation.scan.wifi.WifiUtil;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.settings.LocationSettingUtil;
import com.bytedance.bdlocation.store.BDLightLocationCache;
import com.bytedance.bdlocation.store.LocationCache;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.bdlocation.utils.BDLocationReflectUtils;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class BDLocationHelper {
    public static BDLocationHelper sInstance;
    public volatile boolean sIsRegister;
    public AtomicBoolean sIsRequestCellInfo = new AtomicBoolean();
    public AtomicBoolean sIsRequestWifiInfo = new AtomicBoolean();

    public boolean isInit() {
        return this.sIsRegister;
    }

    public boolean initIfNeed() {
        if (this.sIsRegister) {
            return true;
        }
        BDLocationReflectUtils.weakEnsureAwemeLocationInit();
        return this.sIsRegister;
    }

    public static BDLocationHelper getInstance() {
        if (sInstance == null) {
            synchronized (BDLocationHelper.class) {
                if (sInstance == null) {
                    sInstance = new BDLocationHelper();
                }
            }
        }
        return sInstance;
    }

    public ISceneStatusCallback getSceneStatusCallback() {
        if (!initIfNeed()) {
            Logger.i("must be init");
            return null;
        }
        C21761319zM.LJII().getClass();
        return C1A00.LIZ;
    }

    public boolean uploadRegionInfo() {
        if (!initIfNeed()) {
            Logger.i("must be init");
            return false;
        }
        return BDLocationExtrasService.getRegionDataCore().uploadRegionInfo();
    }

    public static void addLightLocationSubmitNotification(LightLocationSubmitNotification lightLocationSubmitNotification) {
        if (lightLocationSubmitNotification == null) {
            return;
        }
        SubmitNotification.getInstance().addLightLocationSubmitNotification(lightLocationSubmitNotification);
    }

    public static void removeLightLocationSubmitNotification(LightLocationSubmitNotification lightLocationSubmitNotification) {
        if (lightLocationSubmitNotification == null) {
            return;
        }
        SubmitNotification.getInstance().removeLightLocationSubmitNotification(lightLocationSubmitNotification);
    }

    public static void removeSubmitNotification(final LocationSubmitNotification locationSubmitNotification) {
        TransmitHandler transmitHandler;
        if (locationSubmitNotification != null && (transmitHandler = C21761319zM.LJIIL) != null) {
            transmitHandler.post(new Runnable() { // from class: X.19zr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BDLocationConfig.removeSubmitNotification(locationSubmitNotification);
                }
            });
        }
    }

    public void setBaseUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        BDLocationConfig.setBaseUrl(str);
    }

    public BDPoint convertGCJ02(BDPoint bDPoint) {
        if (!initIfNeed()) {
            Logger.i("must be init");
            return null;
        }
        C21761319zM.LJII().getClass();
        return LocationUtil.convertGCJ02(bDPoint);
    }

    public void uploadRegionInfoAsync(RegionUploadCallback regionUploadCallback) {
        if (!initIfNeed()) {
            regionUploadCallback.onUpLoadResult(false, null);
            Logger.i("must be init");
        } else {
            BDLocationExtrasService.getRegionDataCore().uploadRegionInfoAsync(regionUploadCallback);
        }
    }

    public static void checkConfiguration(LocationInitConfig locationInitConfig) {
        if (locationInitConfig.getContext() != null) {
            if (!TextUtils.isEmpty(locationInitConfig.getBaseUrl())) {
                if (locationInitConfig.isPrivacyConfirmed()) {
                    return;
                }
                Logger.i("Privacy not Confirmed");
                throw new IllegalStateException("The Privacy must be Confirmed before initialization of SDK");
            }
            Logger.i("base url is empty");
            throw new IllegalStateException("The base url must be configured before initialization of SDK");
        }
        Logger.i("context is null!");
        throw new IllegalStateException("The context must be configured before initialization of SDK");
    }

    public BDLocation getLastKnowLocation(Object obj) throws BDLocationException {
        if (!initIfNeed()) {
            Logger.i("must be init");
            return null;
        }
        LocationUtil.checkBpeaCertNull("getLastKnowLocation", obj);
        Logger.i("BDLocationHelper getLastKnowLocation start");
        BDLocation bDLocationLJIIIZ = C21761319zM.LJII().LJIIIZ(obj, true);
        Logger.i("BDLocationHelper getLastKnowLocation end");
        return bDLocationLJIIIZ;
    }

    public RegionBean getRegion(boolean z) {
        if (!initIfNeed()) {
            Logger.i("must be init");
            return null;
        }
        return BDLocationExtrasService.getRegionDataCore().getRegion(z);
    }

    public synchronized void init(LocationInitConfig locationInitConfig) {
        if (this.sIsRegister) {
            Logger.i("location already init");
            return;
        }
        try {
            checkConfiguration(locationInitConfig);
            executeInit(locationInitConfig);
            this.sIsRegister = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.ini.BDLocationHelper", "in", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(O.C("init error:", e.toString()));
            this.sIsRegister = false;
        }
    }

    private boolean executeInit(LocationInitConfig locationInitConfig) throws JSONException, BDLocationException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init start time:");
        sb.append(jCurrentTimeMillis);
        Logger.i(StringBuilderCache.release(sb));
        Logger.addPrinter(locationInitConfig.getALogPrinter());
        BDLocationConfig.setDebug(locationInitConfig.getDebug());
        BDLocationConfig.setDeviceId(locationInitConfig.getDid());
        BDLocationConfig.setAppId(locationInitConfig.getAppId());
        BDLocationConfig.setChannel(locationInitConfig.getChannel());
        BDLocationConfig.setAppVersion(locationInitConfig.getAppVersion());
        BDLocationConfig.setUpdateVersionCode(locationInitConfig.getUpdateVersionCode());
        BDLocationConfig.setPackageName(locationInitConfig.getPackageName());
        BDLocationConfig.setPollingUpload(locationInitConfig.isPollingUpload());
        BDLocationConfig.setAppBootTime(locationInitConfig.getAppBootTime());
        BDLocationConfig.setLocateType(locationInitConfig.getLocateType());
        BDLocationConfig.setLocale(locationInitConfig.getLocale());
        BDLocationConfig.setWorldView(locationInitConfig.getWorldView());
        BDLocationConfig.setBaseUrl(locationInitConfig.getBaseUrl());
        BDLocationConfig.setAppBackgroundProvider(locationInitConfig.getBackgroundProvider());
        BDLocationConfig.setPrivacyConfirmed(locationInitConfig.isPrivacyConfirmed());
        BDLocationConfig.setNetworkApi(locationInitConfig.getCustomNetworkApi());
        BDLocationConfig.setRestrictedMode(locationInitConfig.getRestrictedMode());
        BDLocationConfig.setEventManager(locationInitConfig.getEventManager());
        BDLocationConfig.setEnableHARCollect(locationInitConfig.isEnableHARCollect());
        BDLocationConfig.setBpeaCerts(locationInitConfig.getBpeaCerts());
        BDLocationConfig.setILocationInfoExtra(locationInitConfig.getILocationInfoExtra());
        BDLocationConfig.setPermissionChecker(locationInitConfig.getPermissionChecker());
        BDLocationConfig.setDYHostInfoProvider(locationInitConfig.getDYHostInfoProvider());
        BDLocationConfig.setEnableBackgroundLocation(locationInitConfig.enableBackgroundLocation());
        BDLocationConfig.setEnableSelfStartService(locationInitConfig.enableSelfStartService());
        LocationMonitorUtil.init(locationInitConfig.getContext());
        BDLocationConfig.init(locationInitConfig.getContext());
        C21761319zM.LJII();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long appBootTime = locationInitConfig.getAppBootTime();
        long j = 0;
        if (appBootTime > 0) {
            j = jCurrentTimeMillis2 - appBootTime;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init end time:");
        sb2.append(jCurrentTimeMillis2);
        sb2.append("--AppBootTime:");
        sb2.append(appBootTime);
        Logger.i(StringBuilderCache.release(sb2));
        LocationMonitor.uploadInitInfo(j, appBootTime, jCurrentTimeMillis2 - jCurrentTimeMillis);
        return true;
    }

    public void updateSettings(Context context, JSONObject jSONObject) {
        LocationSettingUtil.updateSettings(context, jSONObject);
    }

    public static void addNotification(final LocationNotification locationNotification, final Object obj) {
        TransmitHandler transmitHandler = C21761319zM.LJIIL;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.19zt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BDLocationConfig.addNotification(locationNotification, obj);
                }
            });
        }
    }

    public static void removeNotification(final LocationNotification locationNotification, final int i) {
        TransmitHandler transmitHandler = C21761319zM.LJIIL;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.19zp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BDLocationConfig.removeNotification(locationNotification, i);
                }
            });
        }
    }

    public static void addNotification(final LocationNotification locationNotification, final int i) {
        TransmitHandler transmitHandler = C21761319zM.LJIIL;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.19zs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BDLocationConfig.addNotification(locationNotification, i);
                }
            });
        }
    }

    public BDLocation getLastKnowLocation(int i, boolean z) throws BDLocationException {
        if (!initIfNeed()) {
            Logger.i("must be init");
            return null;
        }
        LocationUtil.withoutBpeaCertCheck("getLastKnowLocation");
        C21761319zM.LJII().getClass();
        return C21761319zM.LJIIIIZZ(i, z, true);
    }

    public RegionBean getRegion(boolean z, boolean z2) {
        if (!initIfNeed()) {
            Logger.i("must be init");
            return null;
        }
        return BDLocationExtrasService.getRegionDataCore().getRegion(z, z2);
    }

    public static void addSubmitNotification(final Object obj, final LocationSubmitNotification locationSubmitNotification) {
        if (locationSubmitNotification == null) {
            return;
        }
        try {
            LocationUtil.checkBpeaCertNull("addSubmitNotification", obj);
            TransmitHandler transmitHandler = C21761319zM.LJIIL;
            if (transmitHandler != null) {
                transmitHandler.post(new Runnable() { // from class: X.19zq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BDLocationConfig.addSubmitNotification(obj, locationSubmitNotification);
                    }
                });
            }
        } catch (BDLocationException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.ini.BDLocationHelper", "asub3not2", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
            Logger.i("addSubmitNotification checkBpeaCertNull error");
        }
    }

    public BDLocation getIPLocation(Object obj, int i) {
        if (!initIfNeed()) {
            Logger.i("must be init");
            return null;
        }
        LocationUtil.checkBpeaCertNull("getIPLocation", obj);
        if (C21761319zM.LJII().LIZIZ(obj)) {
            BDLocationExtrasService.getBPEAManager().checkAndTranslateCert(obj, "getIPLocation");
        }
        return LocationUtil.getIPResult(i);
    }

    private void addErrorMonitorData(JSONObject jSONObject, String str, String str2) throws JSONException {
        JsonUtil.safePutBoolean(jSONObject, "is_success", false);
        JsonUtil.safePutString(jSONObject, "err_code", str);
        JsonUtil.safePutString(jSONObject, "err_msg", str2);
    }

    public BDLocation getLastKnowLocation(Object obj, int i, boolean z) {
        if (!initIfNeed()) {
            Logger.i("must be init");
            return null;
        }
        LocationUtil.checkBpeaCertNull("getLastKnowLocation", obj);
        C21761319zM c21761319zMLJII = C21761319zM.LJII();
        if (c21761319zMLJII.LIZIZ(obj)) {
            return c21761319zMLJII.LJIIIZ(obj, z);
        }
        return C21761319zM.LJIIIIZZ(i, true, z);
    }

    public void getLightLocation(Object obj, String str, boolean z) {
        C21761319zM c21761319zMLJII = C21761319zM.LJII();
        c21761319zMLJII.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long appBootTime = jCurrentTimeMillis - BDLocationConfig.getAppBootTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start getLightLocation:");
        sb.append(jCurrentTimeMillis);
        sb.append("-isColdBoot:");
        sb.append(z);
        Logger.i(StringBuilderCache.release(sb));
        if (!BDLocationConfig.enableLightLocation()) {
            Logger.i("getLightLocation unable");
            return;
        }
        if (!C21761319zM.LJIIL(null)) {
            Logger.i("getLightLocation checkInit error");
            LocationMonitor.doLightLocationError("80", "location checkInit error", z, false);
            return;
        }
        String strAllowUseLocation = LocationUtil.allowUseLocation(true);
        if (!ProfileManager.VERSION.equals(strAllowUseLocation)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getLightLocation unable use location allowLocation:");
            sb2.append(strAllowUseLocation);
            Logger.i(StringBuilderCache.release(sb2));
            LocationMonitor.doLightLocationError(strAllowUseLocation, "unable use location", z, false);
            return;
        }
        AppExecutors.getInstance().networkIO().execute(new RunnableC21762419zX(c21761319zMLJII, obj, str, jCurrentTimeMillis, z, appBootTime));
    }

    public BdGisResult geocode(double d, double d2, int i, Object obj) {
        return geocode(d, d2, i, obj, 0);
    }

    public BdGisResult geocode(double d, double d2, int i, boolean z) {
        return geocode(d, d2, i, z, 0);
    }

    public void requestLocationPermission(Activity activity, Object obj, int i, final RequestPermissionUtils.OnPermissionListener onPermissionListener) {
        String[] strArr;
        if (!initIfNeed()) {
            onPermissionListener.onPermissionDenied();
            Logger.i("must be init");
            return;
        }
        try {
            LocationUtil.checkBpeaCertNull("requestLocationPermission", obj);
            C21761319zM c21761319zMLJII = C21761319zM.LJII();
            c21761319zMLJII.getClass();
            if (!PermissionManager.canRequestLocationPermission()) {
                onPermissionListener.onPermissionDenied();
                return;
            }
            if (!PermissionManager.hasLocationPermissions(BDLocationConfig.getContext())) {
                try {
                    if (c21761319zMLJII.LIZIZ(obj)) {
                        BDLocationExtrasService.getBPEAManager().checkAndTranslateCert(obj, "requestLocationPermissionWithCert");
                    }
                    LocationEvent.onRequestPermission();
                    if (i == 0) {
                        strArr = new String[]{"android.permission.ACCESS_FINE_LOCATION"};
                    } else if (i == 1) {
                        strArr = new String[]{"android.permission.ACCESS_COARSE_LOCATION"};
                    } else {
                        strArr = new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
                    }
                    RequestPermissionUtils.requestPermissionsLimited(activity, strArr, new RequestPermissionUtils.OnPermissionListener() { // from class: X.19ze
                        @Override // com.bytedance.bdlocation.permission.request.RequestPermissionUtils.OnPermissionListener
                        public final void onPermissionGranted() {
                            onPermissionListener.onPermissionGranted();
                        }

                        @Override // com.bytedance.bdlocation.permission.request.RequestPermissionUtils.OnPermissionListener
                        public final void onPermissionDenied() {
                            onPermissionListener.onPermissionDenied();
                            LocationCache.getInstance().setLocationDenyTime(System.currentTimeMillis());
                        }
                    });
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdl2.se.bdl6", "reloc1pe", "java/lang/Exception", ProfileManager.VERSION);
                    onPermissionListener.onPermissionGranted();
                    return;
                }
            }
            onPermissionListener.onPermissionGranted();
        } catch (BDLocationException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdl.ini.BDLocationHelper", "reloc1pe", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
            onPermissionListener.onPermissionDenied();
            Logger.i("checkBpeaCertNull error");
        }
    }

    public BdGisResult geocode(double d, double d2, int i, boolean z, int i2) throws BDLocationException {
        if (!initIfNeed()) {
            Logger.i("must be init");
            return null;
        }
        LocationUtil.withoutBpeaCertCheck("geocode");
        C21761319zM c21761319zMLJII = C21761319zM.LJII();
        c21761319zMLJII.getClass();
        C21761319zM.LIZLLL(z);
        return c21761319zMLJII.LJI(d, d2, i, null, i2);
    }

    public BdGisResult geocode(double d, double d2, int i, Object obj, int i2) {
        if (!initIfNeed()) {
            Logger.i("must be init");
            return null;
        }
        LocationUtil.checkBpeaCertNull("geocode", obj);
        return C21761319zM.LJII().LJI(d, d2, i, obj, i2);
    }

    public void requestCellUpdateBeforeInit(Context context, boolean z, long j, boolean z2, long j2) {
        BDLightLocationCache.setStartRequestCellInfo(true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.ini.BDLocationHelper", "requestCellUpdateBeforeInit", "java/lang/Exception", ProfileManager.VERSION);
            addErrorMonitorData(jSONObject, "132", Log.getStackTraceString(e));
        }
        if (context == null) {
            Logger.i("requestCellUpdate context must not be null");
            return;
        }
        if (this.sIsRequestCellInfo.getAndSet(true)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCellUpdate coldBootTime:");
        sb.append(j);
        Logger.i(StringBuilderCache.release(sb));
        if (j > 0) {
            JsonUtil.safePutLong(jSONObject, "cold_boot_to_start_request", jCurrentTimeMillis - j);
        }
        if (PermissionManager.hasAnyPermission(context, "android.permission.ACCESS_FINE_LOCATION")) {
            BDLightLocationCache.setHasLocationPermission(PermissionManager.LOCATION_PERMISSION_OK);
            JsonUtil.safePutInt(jSONObject, "has_location_permission", PermissionManager.LOCATION_PERMISSION_OK);
            BaseStation currentStation = LocationUtil.getCurrentStation(context, null, true);
            if (currentStation != null && currentStation.current != null) {
                BDLightLocationCache.setColdBootBaseStation(currentStation);
                JsonUtil.safePutBoolean(jSONObject, "has_light_location_info", true);
                JSONObject jSONObject2 = new JSONObject();
                JsonUtil.convertBssInfoToJSON(jSONObject2, currentStation);
                String strPackFingerprint = ServerApi.packFingerprint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestCellUpdate currentStation:");
                sb2.append(strPackFingerprint);
                Logger.i(StringBuilderCache.release(sb2));
                BDLightLocationCache.setCurrentStation(strPackFingerprint);
                if (j > 0) {
                    JsonUtil.safePutLong(jSONObject, "cold_boot_to_end_request", System.currentTimeMillis() - j);
                }
                JsonUtil.safePutLong(jSONObject, "cache_data_interval", System.currentTimeMillis() - (currentStation.current.timestamp * 1000));
                JsonUtil.safePutBoolean(jSONObject, "is_success", true);
                JsonUtil.safePutString(jSONObject, "err_code", "200");
            } else {
                addErrorMonitorData(jSONObject, "130", "no cell info");
            }
        } else {
            BDLightLocationCache.setHasLocationPermission(PermissionManager.LOCATION_PERMISSION_NO);
            JsonUtil.safePutInt(jSONObject, "has_location_permission", PermissionManager.LOCATION_PERMISSION_NO);
            addErrorMonitorData(jSONObject, "30", "no location permission");
        }
        BDLightLocationCache.setEndRequestCellInfo(true);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        Logger.i("requestCellUpdate totalDuration:" + jCurrentTimeMillis2);
        JsonUtil.safePutLong(jSONObject, "total_duration", jCurrentTimeMillis2);
        JsonUtil.safePutBoolean(jSONObject, "is_downgrade", z2);
        JsonUtil.safePutBoolean(jSONObject, "is_cold_boot", z);
        JsonUtil.safePutLong(jSONObject, "execute_callback_duration", j2);
        BDLightLocationCache.setIsCellDowngrade(z2);
        BDLightLocationCache.setRequestCellUpdateMonitorData(jSONObject);
    }

    public void requestWifiUpdateBeforeInit(Context context, boolean z, long j, boolean z2, long j2) {
        List<WifiInfo> list;
        BDLightLocationCache.setStartRequestWifiInfo(true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.ini.BDLocationHelper", "requestWifiUpdateBeforeInit", "java/lang/Exception", ProfileManager.VERSION);
            addErrorMonitorData(jSONObject, "132", Log.getStackTraceString(e));
        }
        if (context == null) {
            Logger.i("requestWifiUpdate context must not be null");
            return;
        }
        if (this.sIsRequestWifiInfo.getAndSet(true)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestWifiUpdate coldBootTime:");
        sb.append(j);
        Logger.i(StringBuilderCache.release(sb));
        if (j > 0) {
            JsonUtil.safePutLong(jSONObject, "cold_boot_to_start_request", jCurrentTimeMillis - j);
        }
        if (PermissionManager.hasAnyPermission(context, "android.permission.ACCESS_FINE_LOCATION")) {
            BDLightLocationCache.setHasLocationPermission(PermissionManager.LOCATION_PERMISSION_OK);
            JsonUtil.safePutInt(jSONObject, "has_location_permission", PermissionManager.LOCATION_PERMISSION_OK);
            WifiInfoModule wifiModule = WifiUtil.getWifiModule(context, true);
            BDLightLocationCache.setWifiCacheModule(wifiModule);
            if (wifiModule != null && (list = wifiModule.wifiInfoList) != null) {
                JsonUtil.safePutBoolean(jSONObject, "has_light_location_info", true);
                JSONObject jSONObject2 = new JSONObject();
                JsonUtil.convertWifiInfoToJSON(jSONObject2, list);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                String strPackFingerprint = ServerApi.packFingerprint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("packFingerprintDuration:");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                Logger.i(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("requestWifiUpdate wifiList:");
                sb3.append(strPackFingerprint);
                Logger.i(StringBuilderCache.release(sb3));
                BDLightLocationCache.setWifiCacheList(strPackFingerprint);
                if (j > 0) {
                    JsonUtil.safePutLong(jSONObject, "cold_boot_to_end_request", System.currentTimeMillis() - j);
                }
                JsonUtil.safePutLong(jSONObject, "cache_data_interval", System.currentTimeMillis() - wifiModule.cacheWifiTime);
                JsonUtil.safePutBoolean(jSONObject, "is_success", true);
            } else {
                addErrorMonitorData(jSONObject, "130", "no wifi info");
            }
        } else {
            BDLightLocationCache.setHasLocationPermission(PermissionManager.LOCATION_PERMISSION_NO);
            JsonUtil.safePutInt(jSONObject, "has_location_permission", PermissionManager.LOCATION_PERMISSION_NO);
            addErrorMonitorData(jSONObject, "30", "no location permission");
        }
        BDLightLocationCache.setEndRequestWifiInfo(true);
        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
        Logger.i("requestWifiUpdate totalDuration:" + jCurrentTimeMillis3);
        JsonUtil.safePutLong(jSONObject, "total_duration", jCurrentTimeMillis3);
        JsonUtil.safePutBoolean(jSONObject, "is_downgrade", z2);
        JsonUtil.safePutBoolean(jSONObject, "is_cold_boot", z);
        JsonUtil.safePutLong(jSONObject, "execute_callback_duration", j2);
        BDLightLocationCache.setIsWifiDowngrade(z2);
        BDLightLocationCache.setRequestWifiCacheUpdateMonitorData(jSONObject);
    }

    public String getLightLocationInfoBeforeInit(boolean z, long j, String str, boolean z2, int i, int i2) throws JSONException {
        boolean z3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        String currentStation = BDLightLocationCache.getCurrentStation();
        JsonUtil.safePutString(jSONObject, "bi", currentStation);
        String wifiCacheList = BDLightLocationCache.getWifiCacheList();
        JsonUtil.safePutString(jSONObject, "wi", wifiCacheList);
        boolean z4 = false;
        if (!BDLightLocationCache.isCellDowngrade() && !BDLightLocationCache.isWifiDowngrade()) {
            z3 = false;
        } else {
            z3 = true;
        }
        JsonUtil.safePutBoolean(jSONObject, "is_downgrade", z3);
        JSONObject jSONObject2 = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLightLocationInfoBeforeInit coldBootTime:");
        sb.append(j);
        Logger.i(StringBuilderCache.release(sb));
        if (j > 0) {
            JsonUtil.safePutLong(jSONObject2, "cold_boot_to_get_light_location_info_duration", jCurrentTimeMillis - j);
        }
        JsonUtil.safePutBoolean(jSONObject2, "is_activity_component_type", z2);
        JsonUtil.safePutInt(jSONObject2, "has_location_permission", BDLightLocationCache.hasLocationPermission());
        JsonUtil.safePutBoolean(jSONObject2, "is_start_cell_light_request", BDLightLocationCache.isStartRequestCellInfo());
        JsonUtil.safePutBoolean(jSONObject2, "is_end_cell_light_request", BDLightLocationCache.isEndRequestCellInfo());
        JsonUtil.safePutBoolean(jSONObject2, "is_start_wifi_light_request", BDLightLocationCache.isStartRequestWifiInfo());
        JsonUtil.safePutBoolean(jSONObject2, "is_end_wifi_light_request", BDLightLocationCache.isEndRequestWifiInfo());
        JsonUtil.safePutString(jSONObject2, "light_location_type", str);
        JsonUtil.safePutBoolean(jSONObject2, "is_cold_boot", z);
        JsonUtil.safePutBoolean(jSONObject2, "is_downgrade", z3);
        JsonUtil.safePutLong(jSONObject2, "app_boot_time", j);
        JsonUtil.safePutInt(jSONObject2, "feed_has_available_data", i);
        JsonUtil.safePutInt(jSONObject2, "feed_call_type", i2);
        boolean z5 = !TextUtils.isEmpty(currentStation);
        boolean z6 = !TextUtils.isEmpty(wifiCacheList);
        JsonUtil.safePutBoolean(jSONObject2, "has_cell_location_info", z5);
        JsonUtil.safePutBoolean(jSONObject2, "has_wifi_location_info", z6);
        if (z6 || z5) {
            z4 = true;
        }
        JsonUtil.safePutBoolean(jSONObject2, "has_light_location_info", z4);
        JsonUtil.safePutLong(jSONObject2, "total_duration", System.currentTimeMillis() - jCurrentTimeMillis);
        BDLightLocationCache.setLightLocationMonitorData(jSONObject2);
        BDLightLocationCache.setIsGetWifiCacheList(z6);
        BDLightLocationCache.setIsGetCellCache(z5);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getLightLocationInfoBeforeInit totalDuration:");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        Logger.i(StringBuilderCache.release(sb2));
        if (!z5 && !z6) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
