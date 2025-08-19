package com.bytedance.bdlocation.amap;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.CoordinateConverter;
import com.amap.api.location.DPoint;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.BaseLocate;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.BDPoint;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.trace.LocateState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class AMapLocationImpl extends BaseLocate {
    public volatile AMapLocationClient mClient;
    public Context mContext;
    public Object mContinuousLock;
    public Handler mHandler;
    public AMapListener mListener;
    public AMapLocationClient mSingleClient;
    public String sdkVersion;

    /* renamed from: com_bytedance_bdlocation_amap_AMapLocationImpl_-1127140578_com_amap_api_location_AMapLocationClient_startLocation, reason: not valid java name */
    public static void m351xcb118bb7(AMapLocationClient aMapLocationClient) {
        if (HeliosOptimize.shouldSkip(200100, aMapLocationClient)) {
            aMapLocationClient.startLocation();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(200100, aMapLocationClient, objArr)) {
            aMapLocationClient.startLocation();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1127140578);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200100, "com/amap/api/location/AMapLocationClient", "startLocation", aMapLocationClient, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        aMapLocationClient.startLocation();
    }

    /* renamed from: com_bytedance_bdlocation_amap_AMapLocationImpl_-701043625_com_amap_api_location_AMapLocationClient_startLocation, reason: not valid java name */
    public static void m352x9bc72edb(AMapLocationClient aMapLocationClient) {
        if (HeliosOptimize.shouldSkip(200100, aMapLocationClient)) {
            aMapLocationClient.startLocation();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(200100, aMapLocationClient, objArr)) {
            aMapLocationClient.startLocation();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-701043625);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200100, "com/amap/api/location/AMapLocationClient", "startLocation", aMapLocationClient, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        aMapLocationClient.startLocation();
    }

    private int transAMapTypeToBDType(int i) {
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 8;
        }
        if (i == 4) {
            return 5;
        }
        if (i == 5) {
            return 2;
        }
        if (i == 6) {
            return 3;
        }
        if (i == 8) {
            return 9;
        }
        if (i == 9) {
            return 10;
        }
        return i == 11 ? 11 : 0;
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public String getLocateName() {
        return "AMap";
    }

    public class AMapListener implements AMapLocationListener {
        public BDLocationCallback mCallback;
        public long mLocationStartTime = SystemClock.elapsedRealtime();
        public Looper mLooper;
        public LocationOption mOption;

        public void setAMapLocateStateStop() {
            if (this.mOption.isOnceLocation()) {
                LocateState.aMapLocationStop(this);
            }
        }

        @Override // com.amap.api.location.AMapLocationListener
        public void onLocationChanged(final AMapLocation aMapLocation) {
            Object[] objArr = {aMapLocation};
            if (!(HeliosOptimize.shouldSkip(101329, this, objArr) | HeliosOptimize.shouldSkip(101329, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/amap/api/location/AMapLocation;)V");
                extraInfo.setHashTokenValue(-1439320374);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(101329, "com/bytedance/bdlocation/amap/AMapLocationImpl$AMapListener", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            if (aMapLocation == null) {
                setAMapLocateStateStop();
                return;
            }
            AMapLocationImpl aMapLocationImpl = AMapLocationImpl.this;
            if (aMapLocationImpl.mHandler == null) {
                TransmitHandler transmitHandler = new TransmitHandler(this.mLooper);
                QmiHandler.setName2(transmitHandler, "AMapLocationImpl$AMapListener_onLocationChanged");
                aMapLocationImpl.mHandler = transmitHandler;
            }
            AMapLocationImpl.this.mHandler.post(new Runnable() { // from class: com.bytedance.bdlocation.amap.AMapLocationImpl.AMapListener.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    int errorCode = aMapLocation.getErrorCode();
                    aMapLocation.getLocationType();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AMapLocationImpl onLocationChanged: ");
                    sb.append(aMapLocation.getAddress());
                    sb.append("--errorCode:");
                    sb.append(errorCode);
                    sb.append("--isOnceLocation");
                    sb.append(AMapListener.this.mOption.isOnceLocation());
                    sb.append("AMap deviceId:");
                    sb.append(AMapLocationClient.getDeviceId(AMapLocationImpl.this.mContext));
                    Logger.d(StringBuilderCache.release(sb));
                    if (errorCode == 0) {
                        AMapListener aMapListener = AMapListener.this;
                        BDLocation bDLocationTransform = AMapLocationImpl.this.transform(aMapLocation, aMapListener.mOption);
                        if (AMapListener.this.mOption.isOnceLocation()) {
                            LocationMonitor.locationTraceLogEnd(AMapListener.this.mOption.getLocationTraceLogger(), "core_locate_duration");
                            String locateName = AMapLocationImpl.this.getLocateName();
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            AMapListener aMapListener2 = AMapListener.this;
                            LocationMonitor.doDesiredLocationDuration(locateName, jElapsedRealtime - aMapListener2.mLocationStartTime, "200", "success", null, aMapListener2.mOption.isChineseRegion(), bDLocationTransform.getLocationType(), AMapLocationImpl.this.sdkVersion);
                        } else {
                            LocationMonitor.doContinueLocation(AMapLocationImpl.this.getLocateName(), "200", "success", AMapListener.this.mOption.isChineseRegion(), bDLocationTransform.getLocationType(), AMapLocationImpl.this.sdkVersion, null);
                        }
                        AMapListener.this.mCallback.onLocationChanged(bDLocationTransform);
                    } else {
                        BDLocationException bDLocationExceptionMapBDException = AMapLocationImpl.this.mapBDException(errorCode, aMapLocation.getErrorInfo());
                        bDLocationExceptionMapBDException.setOption(new LocationOption(AMapListener.this.mOption));
                        AMapListener aMapListener3 = AMapListener.this;
                        AMapLocationImpl.this.onError(aMapListener3.mCallback, bDLocationExceptionMapBDException);
                        if (AMapListener.this.mOption.isOnceLocation()) {
                            LocationMonitor.doDesiredLocationDuration(AMapLocationImpl.this.getLocateName(), SystemClock.elapsedRealtime() - AMapListener.this.mLocationStartTime, String.valueOf(errorCode), "amap location error", aMapLocation.getErrorInfo(), AMapListener.this.mOption.isChineseRegion(), 0, AMapLocationImpl.this.sdkVersion);
                        } else {
                            LocationMonitor.doContinueLocation(AMapLocationImpl.this.getLocateName(), String.valueOf(errorCode), "amap continuous location error", AMapListener.this.mOption.isChineseRegion(), 0, AMapLocationImpl.this.sdkVersion, aMapLocation.getErrorInfo());
                        }
                    }
                    if (AMapListener.this.mOption.isOnceLocation()) {
                        AMapListener aMapListener4 = AMapListener.this;
                        AMapLocationImpl.this.stopSingleLocation(aMapListener4);
                        AMapListener.this.setAMapLocateStateStop();
                    }
                }
            });
        }

        public AMapListener(BDLocationCallback bDLocationCallback, LocationOption locationOption, Looper looper) {
            this.mCallback = bDLocationCallback;
            this.mOption = locationOption;
            this.mLooper = looper;
            LocationMonitor.locationTraceLogBegin(locationOption.getLocationTraceLogger(), "core_locate_duration");
        }
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public void stopLocation() {
        synchronized (this.mContinuousLock) {
            if (this.mClient != null) {
                this.mClient.stopLocation();
                LocateState.aMapLocationStop(this.mClient);
                this.mClient.unRegisterLocationListener(this.mListener);
                if (BDLocationConfig.enableDestroyAMapContinuousClient()) {
                    Logger.i("AMapLocationImpl mClient onDestroy");
                    this.mClient.onDestroy();
                }
                this.mClient = null;
            }
            this.mListener = null;
        }
        onLocateStop("AMap");
        Logger.i("AMapLocationImpl stopLocation");
    }

    public void stopSingleLocation(AMapListener aMapListener) {
        if (this.mSingleClient != null) {
            Logger.i("AMapLocationImpl stopSingleLocation");
            this.mSingleClient.stopLocation();
            this.mSingleClient.unRegisterLocationListener(aMapListener);
            if (BDLocationConfig.enableDestroyAMapSingleClient()) {
                Logger.i("AMapLocationImpl mSingleClient onDestroy ");
                this.mSingleClient.onDestroy();
                this.mSingleClient = null;
            }
        }
    }

    public AMapLocationImpl(Context context) {
        super(context);
        this.sdkVersion = "";
        this.mContinuousLock = new Object();
        this.mContext = context;
        AMapLocationClient.updatePrivacyShow(context, BDLocationConfig.isPrivacyConfirmed(), BDLocationConfig.isPrivacyConfirmed());
        AMapLocationClient.updatePrivacyAgree(context, BDLocationConfig.isPrivacyConfirmed());
        try {
            AMapLocationClient aMapLocationClient = new AMapLocationClient(context.getApplicationContext());
            this.mSingleClient = aMapLocationClient;
            this.sdkVersion = aMapLocationClient.getVersion();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.am.AMapLocationImpl", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public BDPoint convertGCJ02(BDPoint bDPoint) {
        try {
            DPoint dPoint = new DPoint(bDPoint.getLatitude(), bDPoint.getLongitude());
            CoordinateConverter coordinateConverter = new CoordinateConverter(this.mContext);
            coordinateConverter.from(CoordinateConverter.CoordType.GPS);
            coordinateConverter.coord(dPoint);
            DPoint dPointConvert = coordinateConverter.convert();
            return new BDPoint(dPointConvert.getLatitude(), dPointConvert.getLongitude(), bDPoint.getProvider());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.am.AMapLocationImpl", "convertGCJ02", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("", e);
            return null;
        }
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public boolean isAMapDataAvailable(double d, double d2) {
        new CoordinateConverter(this.mContext);
        return CoordinateConverter.isAMapDataAvailable(d, d2);
    }

    public void onError(BDLocationCallback bDLocationCallback, BDLocationException bDLocationException) {
        if (bDLocationCallback != null) {
            bDLocationCallback.onError(bDLocationException);
        }
        onLocateError("AMap", bDLocationException);
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public float calculateLineDistance(BDPoint bDPoint, BDPoint bDPoint2) {
        if (bDPoint != null && bDPoint2 != null) {
            DPoint dPoint = new DPoint();
            dPoint.setLatitude(bDPoint.getLatitude());
            dPoint.setLongitude(bDPoint.getLongitude());
            DPoint dPoint2 = new DPoint();
            dPoint2.setLatitude(bDPoint2.getLatitude());
            dPoint2.setLongitude(bDPoint2.getLongitude());
            return CoordinateConverter.calculateLineDistance(dPoint, dPoint2);
        }
        return 0.0f;
    }

    public BDLocationException mapBDException(int i, String str) {
        if (i == 12) {
            if (str.contains("1206")) {
                BDLocationException bDLocationException = new BDLocationException("定位服务没有开启，请在设置中打开定位服务开关", "AMap", "86");
                bDLocationException.addExtra("locate_fail_amap_code", String.valueOf(i));
                return bDLocationException;
            }
        } else if (i == 4 && str.contains("0401")) {
            BDLocationException bDLocationException2 = new BDLocationException("网络异常，未连接到网络，请连接网络", "AMap", "34");
            bDLocationException2.addExtra("locate_fail_amap_code", String.valueOf(i));
            return bDLocationException2;
        }
        BDLocationException bDLocationException3 = new BDLocationException(str, "AMap", "22");
        bDLocationException3.addExtra("locate_fail_amap_code", String.valueOf(i));
        return bDLocationException3;
    }

    public BDLocation transform(AMapLocation aMapLocation, LocationOption locationOption) {
        BDLocation bDLocation = new BDLocation(aMapLocation, "AMap");
        String coordType = aMapLocation.getCoordType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The CoordType of AMapLocation is ");
        sb.append(coordType);
        Logger.i("AMap", StringBuilderCache.release(sb));
        if ("GCJ02".equals(coordType)) {
            bDLocation.setCoordinateSystem("gcj02");
        }
        if ("WGS84".equals(coordType)) {
            bDLocation.setCoordinateSystem("wgs84");
        }
        if (locationOption != null && locationOption.getGeocodeMode() == 1) {
            bDLocation.setGeocodeSDKName("AMap");
        }
        bDLocation.setMock(aMapLocation.isMock());
        bDLocation.setAddress(aMapLocation.getAddress());
        bDLocation.setCountry(aMapLocation.getCountry());
        bDLocation.setAdministrativeArea(aMapLocation.getProvince());
        bDLocation.setCity(aMapLocation.getCity());
        bDLocation.setDistrict(aMapLocation.getDistrict());
        bDLocation.setCityCode(aMapLocation.getCityCode());
        bDLocation.setStreet(aMapLocation.getStreet());
        bDLocation.setStreetNum(aMapLocation.getStreetNum());
        bDLocation.setFloor(aMapLocation.getFloor());
        bDLocation.setBuildingId(aMapLocation.getBuildingId());
        bDLocation.setLocationMs(System.currentTimeMillis());
        bDLocation.setPoi(aMapLocation.getPoiName());
        bDLocation.setAoi(aMapLocation.getAoiName());
        bDLocation.setBearing(aMapLocation.getBearing());
        bDLocation.setSpeed(aMapLocation.getSpeed());
        bDLocation.setTrustedLevel(aMapLocation.getTrustedLevel());
        bDLocation.setLocationDetail(aMapLocation.getLocationDetail());
        bDLocation.setSatellites(aMapLocation.getSatellites());
        int locationType = aMapLocation.getLocationType();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AMapLocationImpl amapType:");
        sb2.append(locationType);
        Logger.i(StringBuilderCache.release(sb2));
        bDLocation.setLocationType(transAMapTypeToBDType(locationType));
        boolean zIsAMapDataAvailable = CoordinateConverter.isAMapDataAvailable(aMapLocation.getLatitude(), aMapLocation.getLongitude());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("The result of the method isAMapDataAvailable is ");
        sb3.append(zIsAMapDataAvailable);
        Logger.i("AMap", StringBuilderCache.release(sb3));
        if (zIsAMapDataAvailable) {
            bDLocation.setGCJ02(new BDPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude(), aMapLocation.getProvider()));
            bDLocation.setCoordinateSystem("gcj02");
        }
        return bDLocation;
    }

    @Override // com.bytedance.bdlocation.api.ILocate
    public void startLocation(BDLocationCallback bDLocationCallback, LocationOption locationOption, Looper looper) {
        if (!LocationUtil.isLocationEnabled()) {
            bDLocationCallback.onError(new BDLocationException("定位服务没有开启，请在设置中打开定位服务开关", "AMap", "86"));
            return;
        }
        if (LocationUtil.checkBackground()) {
            return;
        }
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        AMapLocationClientOption.setLocationProtocol(AMapLocationClientOption.AMapLocationProtocol.HTTPS);
        if (locationOption.getMode() == 0) {
            aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Battery_Saving);
        } else if (locationOption.getMode() == 1) {
            aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Device_Sensors);
        } else {
            aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        }
        aMapLocationClientOption.setSelfStartServiceEnable(BDLocationConfig.enableSelfStartService());
        boolean z = false;
        aMapLocationClientOption.setNeedAddress(false);
        if (locationOption.getMaxCacheTime() != 0) {
            z = true;
        }
        aMapLocationClientOption.setLocationCacheEnable(z);
        aMapLocationClientOption.setNoLocReqCgiEnable(BDLocationConfig.isNoLocReqCgiEnable());
        aMapLocationClientOption.setSysNetworkLocEnable(BDLocationConfig.isSysNetworkLocEnable());
        if (locationOption.isOnceLocation()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AMapLocationImpl startSingleLocation amap version:");
            sb.append(this.sdkVersion);
            Logger.i(StringBuilderCache.release(sb));
            aMapLocationClientOption.setInterval(1000L);
            aMapLocationClientOption.setOnceLocation(true);
            aMapLocationClientOption.setHttpTimeOut(locationOption.getLocationTimeOutMs());
            startSingleLocation(bDLocationCallback, locationOption, looper, aMapLocationClientOption);
        } else {
            Logger.i("AMapLocationImpl startLocation");
            aMapLocationClientOption.setInterval(locationOption.getInterval());
            startContinuousLocation(bDLocationCallback, locationOption, looper, aMapLocationClientOption);
        }
        onLocateStart("AMap");
    }

    private void startContinuousLocation(BDLocationCallback bDLocationCallback, LocationOption locationOption, Looper looper, AMapLocationClientOption aMapLocationClientOption) {
        if (this.mContext == null) {
            bDLocationCallback.onError(new BDLocationException("mContext is null", "AMap", "76"));
            return;
        }
        try {
            synchronized (this.mContinuousLock) {
                stopLocation();
                this.mClient = new AMapLocationClient(this.mContext.getApplicationContext());
                this.mListener = new AMapListener(bDLocationCallback, locationOption, looper);
                this.mClient.setLocationOption(aMapLocationClientOption);
                this.mClient.disableBackgroundLocation(true);
                this.mClient.setLocationListener(this.mListener);
                LocateState.aMapLocationStart(this.mClient);
                m351xcb118bb7(this.mClient);
            }
            Logger.i("AMapLocationImpl startContinuousLocation");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.am.AMapLocationImpl", "startContinuousLocation", "java/lang/Exception", ProfileManager.VERSION);
            bDLocationCallback.onError(new BDLocationException("amap client is null", "AMap", "76"));
        }
    }

    private void startSingleLocation(BDLocationCallback bDLocationCallback, LocationOption locationOption, Looper looper, AMapLocationClientOption aMapLocationClientOption) {
        Context context;
        try {
            if (this.mSingleClient == null) {
                if (BDLocationConfig.enableDestroyAMapSingleClient() && (context = this.mContext) != null) {
                    this.mSingleClient = new AMapLocationClient(context.getApplicationContext());
                } else {
                    bDLocationCallback.onError(new BDLocationException("amap client is null", "AMap", "76"));
                    return;
                }
            }
            AMapListener aMapListener = new AMapListener(bDLocationCallback, locationOption, looper);
            this.mSingleClient.setLocationOption(aMapLocationClientOption);
            this.mSingleClient.disableBackgroundLocation(true);
            this.mSingleClient.setLocationListener(aMapListener);
            LocateState.aMapLocationStart(aMapListener);
            m352x9bc72edb(this.mSingleClient);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.am.AMapLocationImpl", "startSingleLocation", "java/lang/Exception", ProfileManager.VERSION);
            bDLocationCallback.onError(new BDLocationException(e.getMessage(), "AMap", "76"));
        }
    }
}
