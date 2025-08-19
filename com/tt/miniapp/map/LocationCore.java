package com.tt.miniapp.map;

import X.C488940Izh;
import android.os.Build;
import android.webkit.ValueCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.location.contextservice.entity.LocationEntity;
import com.bytedance.bdp.serviceapi.defaults.map.BdpLocateService;
import com.bytedance.bdp.serviceapi.defaults.map.BdpMapService;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocation;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.map.LocationCore;
import com.tt.miniapp.secrecy.MiniAppSecrecyService;
import com.tt.miniapphost.util.CoordinateTransformUtil;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS124S0201000_35;
import kotlin.jvm.internal.ALambdaS154S0400000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class LocationCore {
    public static BdpLocation cacheLocation;
    public BdpAppContext appContext;
    public static final Companion Companion = new Companion();
    public static final Lazy<LocationCore> globalInstance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS333S0000000_35.get$arr$(265));
    public static final AtomicBoolean isSdkLocationChanged = new AtomicBoolean(false);
    public final Lazy mapService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(267));
    public final Lazy locateService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(266));
    public final Lazy locator$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 419));
    public final Lazy secrecyService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 420));

    public interface LocationCallback {
        public static final Companion Companion = Companion.$$INSTANCE;

        public static final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        }

        void onFailure(int i, String str);

        void onSuccess(BdpLocator.LocateConfig locateConfig, BdpLocation bdpLocation);
    }

    public final class LocateListener implements BdpLocator.ILocationListener {
        public final LocationCallback callback;
        public final BdpLocator.LocateConfig config;
        public boolean firstGetLocation;
        public final AtomicBoolean hasCallback;
        public final /* synthetic */ LocationCore this$0;
        public LinkedList<TracePoint> traceList;

        public final boolean getFirstGetLocation() {
            return this.firstGetLocation;
        }

        public final LinkedList<TracePoint> getTraceList() {
            return this.traceList;
        }

        public final void setFirstGetLocation(boolean z) {
            this.firstGetLocation = z;
        }

        public final void setTraceList(LinkedList<TracePoint> linkedList) {
            this.traceList = linkedList;
        }

        @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator.ILocationListener
        public void onError(Exception exc) {
            String message;
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("locate error : ");
            String message2 = null;
            if (exc != null) {
                message = exc.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.e("LocationCore", objArr);
            if (this.hasCallback.compareAndSet(false, true)) {
                LocationCallback locationCallback = this.callback;
                if (exc != null) {
                    message2 = exc.getMessage();
                }
                locationCallback.onFailure(0, message2);
            }
        }

        @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator.ILocationListener
        public void onLocationChanged(final BdpLocation mapLocation) throws Exception {
            LinkedList<TracePoint> linkedList;
            Intrinsics.checkNotNullParameter(mapLocation, "mapLocation");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLocationChanged: ");
            sb.append(mapLocation);
            BdpLogger.i("LocationCore", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(mapLocation.getFrom(), "ipc")) {
                linkedList = null;
            } else {
                linkedList = this.traceList;
            }
            if (!this.hasCallback.compareAndSet(false, true)) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLocationChanged from:");
            sb2.append(mapLocation.getFrom());
            BdpPool.directRun(StringBuilderCache.release(sb2), linkedList, new Callable() { // from class: com.tt.miniapp.map.LocationCore$LocateListener$onLocationChanged$1
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() {
                    if (BdpLocation.isSuccess(mapLocation) && CoordinateTransformUtil.isValidLatLng(mapLocation.getLatitude(), mapLocation.getLongitude())) {
                        LocationCore.LocateListener locateListener = this;
                        locateListener.callback.onSuccess(locateListener.config, mapLocation);
                    } else {
                        this.callback.onFailure(0, "locate failed");
                    }
                }
            });
        }

        public LocateListener(LocationCore locationCore, BdpLocator.LocateConfig config, LocationCallback callback) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.this$0 = locationCore;
            this.config = config;
            this.callback = callback;
            this.hasCallback = new AtomicBoolean(false);
        }
    }

    public enum LocateType {
        WGS84("wgs84"),
        GCJ02("gcj02");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        LocateType(String str) {
            this.value = str;
        }
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final void preload() {
        getLocator();
        getSecrecyService();
    }

    /* loaded from: classes4.dex */
    public static final class Companion {
        public final LocationCore getGlobalInstance() {
            return LocationCore.globalInstance$delegate.getValue();
        }
    }

    private final BdpLocator getLocator() {
        return (BdpLocator) this.locator$delegate.getValue();
    }

    private final BdpMapService getMapService() {
        return (BdpMapService) this.mapService$delegate.getValue();
    }

    public final BdpLocateService getLocateService() {
        return (BdpLocateService) this.locateService$delegate.getValue();
    }

    public final MiniAppSecrecyService getSecrecyService() {
        return (MiniAppSecrecyService) this.secrecyService$delegate.getValue();
    }

    public final boolean isSupported() {
        if (getMapService() != null) {
            return true;
        }
        return false;
    }

    public final void stopLocation() {
        MiniAppSecrecyService secrecyService = getSecrecyService();
        if (secrecyService != null) {
            secrecyService.notifyStateStop(MiniAppPermissions.LOCATION.getPermissionId());
        }
        BdpLocator locator = getLocator();
        if (locator != null) {
            locator.stopLocation();
        }
    }

    public final void setAppContext(BdpAppContext bdpAppContext) {
        this.appContext = bdpAppContext;
    }

    public final void onBackgroundSwitch(boolean z) {
        BdpLocator locator = getLocator();
        if (locator != null) {
            locator.onAppBackgroundSwitch(z);
        }
    }

    public final void updateCache(BdpLocation bdpLocation) {
        BdpLocation bdpLocation2 = cacheLocation;
        if (bdpLocation2 != null) {
            Intrinsics.checkNotNull(bdpLocation2);
            if (bdpLocation2.getTime() >= bdpLocation.getTime()) {
                return;
            }
        }
        cacheLocation = bdpLocation;
    }

    public LocationCore(BdpAppContext bdpAppContext) {
        this.appContext = bdpAppContext;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    private final void getLocationFromCache(ValueCallback<BdpLocation> valueCallback) {
        BdpLocation locationCache;
        BdpLocator locator = getLocator();
        if (locator != null && (locationCache = locator.getLocationCache()) != null) {
            locationCache.setFrom("cache");
            updateCache(locationCache);
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onIO();
        builder.runnable(new ALambdaS154S0400000_35(atomicBoolean, (AtomicBoolean) objectRef, (Ref.ObjectRef<Integer>) valueCallback, (ValueCallback<BdpLocation>) this, (LocationCore) 10));
        builder.tryCatch();
        int iStart = builder.start();
        BdpTask.Builder builder2 = new BdpTask.Builder();
        builder2.delayedMillis(50L);
        builder2.runnable(new ALambdaS124S0201000_35(atomicBoolean, (AtomicBoolean) iStart, (int) valueCallback, (ValueCallback<BdpLocation>) 3));
        objectRef.element = Integer.valueOf(builder2.start());
    }

    private final void getLocationNotFirstTime(final BdpLocator.LocateConfig locateConfig, final LocateListener locateListener) {
        getLocationFromCache(new ValueCallback() { // from class: com.tt.miniapp.map.LocationCore.getLocationNotFirstTime.1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(BdpLocation bdpLocation) throws Exception {
                if (bdpLocation != null && !LocationCore.this.isLocationExpired(bdpLocation, locateConfig.isHighAccuracy)) {
                    locateListener.onLocationChanged(bdpLocation);
                } else {
                    LocationCore.this.getLocationFromSdk(locateConfig, locateListener);
                }
            }
        });
    }

    public final void getLocation(boolean z, final ValueCallback<BdpLocation> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        getLocation(z, new LocationCallback() { // from class: com.tt.miniapp.map.LocationCore.getLocation.3
            @Override // com.tt.miniapp.map.LocationCore.LocationCallback
            public void onFailure(int i, String str) {
                callback.onReceiveValue(null);
            }

            @Override // com.tt.miniapp.map.LocationCore.LocationCallback
            public void onSuccess(BdpLocator.LocateConfig config, BdpLocation location) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(location, "location");
                callback.onReceiveValue(location);
            }
        });
    }

    private final void getLocationAtFirstTime(BdpLocator.LocateConfig locateConfig, final LocateListener locateListener) {
        BdpLogger.i("LocationCore", "first location");
        getLocationFromCache(new ValueCallback() { // from class: com.tt.miniapp.map.LocationCore.getLocationAtFirstTime.1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(BdpLocation bdpLocation) throws Exception {
                if (bdpLocation != null) {
                    locateListener.onLocationChanged(bdpLocation);
                }
            }
        });
        getLocationFromSdk(locateConfig, locateListener);
    }

    public final void getLocationFromSdk(BdpLocator.LocateConfig locateConfig, LocateListener locateListener) {
        if (BdpTrace.ENABLE) {
            BdpTrace.appendTrace(new TracePoint("getLocation to BdLocation", "", 3));
            locateListener.setTraceList(BdpTrace.copyTraceList());
        }
        BdpLocator locator = getLocator();
        Intrinsics.checkNotNull(locator);
        locator.getLocation(locateConfig, locateListener);
    }

    public final boolean isLocationExpired(BdpLocation bdpLocation, boolean z) {
        if (z) {
            if (System.currentTimeMillis() - bdpLocation.getTime() > 60000) {
                return true;
            }
            return false;
        }
        if (System.currentTimeMillis() - bdpLocation.getTime() > 600000) {
            return true;
        }
        return false;
    }

    public final void startLocation(final String type, final LocationCallback callback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getMapService() != null && getLocator() != null) {
            final BdpLocator.LocateConfig locateConfig = new BdpLocator.LocateConfig();
            MiniAppSecrecyService secrecyService = getSecrecyService();
            if (secrecyService != null) {
                secrecyService.notifyStateStart(MiniAppPermissions.LOCATION.getPermissionId());
            }
            BdpLocator locator = getLocator();
            if (locator != null) {
                locator.startLocation(locateConfig, new BdpLocator.ILocationListener() { // from class: com.tt.miniapp.map.LocationCore.startLocation.1
                    @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator.ILocationListener
                    public void onError(Exception exc) {
                        String message;
                        MiniAppSecrecyService secrecyService2 = LocationCore.this.getSecrecyService();
                        if (secrecyService2 != null) {
                            secrecyService2.notifyStateStop(MiniAppPermissions.LOCATION.getPermissionId());
                        }
                        LocationCallback locationCallback = callback;
                        if (exc != null) {
                            message = exc.getMessage();
                        } else {
                            message = null;
                        }
                        locationCallback.onFailure(0, message);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator.ILocationListener
                    public void onLocationChanged(BdpLocation mapLocation) {
                        Intrinsics.checkNotNullParameter(mapLocation, "mapLocation");
                        MiniAppSecrecyService secrecyService2 = LocationCore.this.getSecrecyService();
                        if (secrecyService2 != null && secrecyService2.isSecrecyDenied(MiniAppPermissions.LOCATION.getPermissionId())) {
                            callback.onFailure(0, "auth deny");
                            return;
                        }
                        if (LocationCore.this.toLocateType(type, "startLocationUpdate") == LocateType.WGS84) {
                            double[] dArrGcj02towgs84 = CoordinateTransformUtil.gcj02towgs84(mapLocation.getLongitude(), mapLocation.getLatitude());
                            mapLocation.setLongitude(dArrGcj02towgs84[0]);
                            mapLocation.setLatitude(dArrGcj02towgs84[1]);
                        }
                        callback.onSuccess(locateConfig, mapLocation);
                    }
                });
                return;
            }
            return;
        }
        callback.onFailure(2, null);
    }

    public final LocateType toLocateType(String str, String str2) {
        String strLIZ;
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = str.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        LocateType locateType = LocateType.WGS84;
        if (!Intrinsics.areEqual(lowerCase, locateType.getValue())) {
            LocateType locateType2 = LocateType.GCJ02;
            if (!Intrinsics.areEqual(lowerCase, locateType2.getValue())) {
                BdpAppContext bdpAppContext = this.appContext;
                if (bdpAppContext != null) {
                    strLIZ = C488940Izh.LIZ(bdpAppContext, str2);
                } else {
                    strLIZ = null;
                }
                if (Intrinsics.areEqual(strLIZ, "logic_change")) {
                }
            }
            return locateType2;
        }
        return locateType;
    }

    public final void getLocation(boolean z, final LocationCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getMapService() != null && getLocator() != null) {
            BdpLocator.LocateConfig locateConfig = new BdpLocator.LocateConfig();
            locateConfig.isHighAccuracy = z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isHighAccuracy : ");
            sb.append(locateConfig.isHighAccuracy);
            BdpLogger.i("LocationCore", StringBuilderCache.release(sb));
            LocateListener locateListener = new LocateListener(this, locateConfig, new LocationCallback() { // from class: com.tt.miniapp.map.LocationCore$getLocation$locateListener$1
                @Override // com.tt.miniapp.map.LocationCore.LocationCallback
                public void onFailure(int i, String str) {
                    MiniAppSecrecyService secrecyService = this.this$0.getSecrecyService();
                    if (secrecyService != null) {
                        secrecyService.notifyStateStop(MiniAppPermissions.LOCATION.getPermissionId());
                    }
                    callback.onFailure(i, str);
                }

                @Override // com.tt.miniapp.map.LocationCore.LocationCallback
                public void onSuccess(BdpLocator.LocateConfig config, BdpLocation location) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    Intrinsics.checkNotNullParameter(location, "location");
                    MiniAppSecrecyService secrecyService = this.this$0.getSecrecyService();
                    if (secrecyService != null) {
                        secrecyService.notifyStateStop(MiniAppPermissions.LOCATION.getPermissionId());
                    }
                    MiniAppSecrecyService secrecyService2 = this.this$0.getSecrecyService();
                    if (secrecyService2 != null && secrecyService2.isSecrecyDenied(MiniAppPermissions.LOCATION.getPermissionId())) {
                        callback.onFailure(0, null);
                    } else {
                        callback.onSuccess(config, location);
                    }
                }
            });
            MiniAppSecrecyService secrecyService = getSecrecyService();
            if (secrecyService != null) {
                secrecyService.notifyStateStart(MiniAppPermissions.LOCATION.getPermissionId());
            }
            AtomicBoolean atomicBoolean = isSdkLocationChanged;
            if (!atomicBoolean.get()) {
                atomicBoolean.getAndSet(true);
                getLocationAtFirstTime(locateConfig, locateListener);
                return;
            } else {
                getLocationNotFirstTime(locateConfig, locateListener);
                return;
            }
        }
        callback.onFailure(2, null);
    }

    public final void getLocation(final String type, boolean z, final ExtendDataFetchListener<LocationEntity, LocationEntity.FailType> callback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext != null && bdpAppContext.getCurrentActivity() == null) {
            callback.onCompleted(ExtendDataFetchResult.Companion.createInternalError("activity is null", null));
            return;
        }
        MiniAppSecrecyService secrecyService = getSecrecyService();
        if (secrecyService != null) {
            secrecyService.notifyStateStart(MiniAppPermissions.LOCATION.getPermissionId());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        getLocation(z, new LocationCallback() { // from class: com.tt.miniapp.map.LocationCore.getLocation.2
            @Override // com.tt.miniapp.map.LocationCore.LocationCallback
            public void onFailure(int i, String str) {
                ExtendDataFetchResult extendDataFetchResultCreateCustomizeFail;
                MiniAppSecrecyService secrecyService2 = LocationCore.this.getSecrecyService();
                if (secrecyService2 != null) {
                    secrecyService2.notifyStateStop(MiniAppPermissions.LOCATION.getPermissionId());
                }
                if (i != 1) {
                    if (i != 2) {
                        ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
                        LocationEntity.FailType failType = LocationEntity.FailType.LOCATE_FAIL;
                        if (str == null) {
                            str = "";
                        }
                        extendDataFetchResultCreateCustomizeFail = companion.createCustomizeFail((ExtendDataFetchResult.Companion) failType, str, (String) null);
                    } else {
                        extendDataFetchResultCreateCustomizeFail = ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null);
                    }
                } else {
                    extendDataFetchResultCreateCustomizeFail = ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) LocationEntity.FailType.INVALID_LAT_LNG, (LocationEntity.FailType) null);
                }
                callback.onCompleted((ExtendDataFetchResult<LocationEntity, E>) extendDataFetchResultCreateCustomizeFail);
            }

            @Override // com.tt.miniapp.map.LocationCore.LocationCallback
            public void onSuccess(BdpLocator.LocateConfig config, BdpLocation inputLoc) throws NumberFormatException {
                boolean z2;
                int i;
                double verticalAccuracyMeters;
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(inputLoc, "inputLoc");
                MiniAppSecrecyService secrecyService2 = LocationCore.this.getSecrecyService();
                if (secrecyService2 != null) {
                    secrecyService2.notifyStateStop(MiniAppPermissions.LOCATION.getPermissionId());
                }
                MiniAppSecrecyService secrecyService3 = LocationCore.this.getSecrecyService();
                if (secrecyService3 != null && secrecyService3.isSecrecyDenied(MiniAppPermissions.LOCATION.getPermissionId())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    callback.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) LocationEntity.FailType.LOCATE_FAIL, (LocationEntity.FailType) null));
                    return;
                }
                BdpLocation bdpLocation = new BdpLocation(inputLoc);
                if (LocationCore.this.toLocateType(type, "getLocation") == LocateType.WGS84) {
                    double[] dArrGcj02towgs84 = CoordinateTransformUtil.gcj02towgs84(bdpLocation.getLongitude(), bdpLocation.getLatitude());
                    bdpLocation.setLongitude(dArrGcj02towgs84[0]);
                    bdpLocation.setLatitude(dArrGcj02towgs84[1]);
                }
                if (!CoordinateTransformUtil.isValidLatLng(bdpLocation.getLatitude(), bdpLocation.getLongitude())) {
                    callback.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) LocationEntity.FailType.INVALID_LAT_LNG, (LocationEntity.FailType) null));
                    return;
                }
                if (config.isHighAccuracy) {
                    i = 6;
                } else {
                    i = 4;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("%.");
                sb.append(i);
                sb.append('f');
                String str = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{Double.valueOf(bdpLocation.getLongitude())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                double d = Double.parseDouble(str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("%.");
                sb2.append(i);
                sb2.append('f');
                String str2 = String.format(StringBuilderCache.release(sb2), Arrays.copyOf(new Object[]{Double.valueOf(bdpLocation.getLatitude())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                double d2 = Double.parseDouble(str2);
                double speed = bdpLocation.getSpeed();
                double accuracy = bdpLocation.getAccuracy();
                double altitude = bdpLocation.getAltitude();
                double horizontalAccuracy = bdpLocation.getHorizontalAccuracy();
                if (Build.VERSION.SDK_INT >= 26) {
                    verticalAccuracyMeters = bdpLocation.getVerticalAccuracyMeters();
                } else {
                    verticalAccuracyMeters = 0.0d;
                }
                String city = bdpLocation.getCity();
                String str3 = "";
                if (city == null) {
                    city = "";
                }
                String province = bdpLocation.getProvince();
                if (province == null) {
                    province = "";
                }
                String district = bdpLocation.getDistrict();
                if (district != null) {
                    str3 = district;
                }
                boolean z3 = config.isHighAccuracy;
                String from = bdpLocation.getFrom();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Intrinsics.checkNotNullExpressionValue(from, "from");
                LocationEntity locationEntity = new LocationEntity(d2, d, speed, accuracy, altitude, verticalAccuracyMeters, horizontalAccuracy, province, city, str3, z3, from, jCurrentTimeMillis2);
                callback.onCompleted(ExtendDataFetchResult.Companion.createOK(locationEntity));
                if (!DebugUtil.DEBUGLOG) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("locate success ], result:");
                sb3.append(locationEntity);
                BdpLogger.d("LocationCore::getLocation", StringBuilderCache.release(sb3));
            }
        });
    }
}
