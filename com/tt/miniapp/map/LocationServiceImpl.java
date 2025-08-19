package com.tt.miniapp.map;

import X.InterfaceC1803480wvH;
import android.app.Activity;
import android.webkit.ValueCallback;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.storage.IAuthStorage;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.appbase.location.contextservice.entity.ChooseLocationEntity;
import com.bytedance.bdp.appbase.location.contextservice.entity.LocationEntity;
import com.bytedance.bdp.appbase.location.contextservice.entity.OpenLocationEntity;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocation;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.map.LocationCore;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.settings.util.SettingsUtil;
import com.tt.miniapphost.entity.ChooseLocationResultEntity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class LocationServiceImpl extends LocationService {
    public static final Companion Companion = new Companion();
    public ExtendDataFetchListener<LocationEntity, LocationEntity.FailType> cacheStartLocationParamCallback;
    public String cacheStartLocationParamType;
    public boolean isLocating;
    public final Lazy locationCore$delegate;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.location.contextservice.LocationService
    public boolean hasStartedLocation() {
        return this.isLocating;
    }

    @Override // com.bytedance.bdp.appbase.location.contextservice.LocationService
    public void preload() {
        getLocationCore().preload();
    }

    public final LocationCore getLocationCore() {
        return (LocationCore) this.locationCore$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.location.contextservice.LocationService
    public void stopLocation() {
        this.isLocating = false;
        getLocationCore().stopLocation();
    }

    private final boolean checkRemotePermission() {
        SuffixMetaEntity orNull = ((SuffixMetaServiceInterface) getAppContext().getService(SuffixMetaServiceInterface.class)).getOrNull(true);
        if (orNull != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("app_switch: ");
            sb.append(orNull.mAppSwitch);
            BdpLogger.i("LocationServiceImpl", StringBuilderCache.release(sb));
            if ((orNull.mAppSwitch & 2) == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.location.contextservice.LocationService
    public boolean canUseAccuracyLocation() {
        JSONObject sDKJson = SettingsUtil.getSDKJson(Settings.BDP_HIGH_ACCURACY_LOCATION.toString());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("location settings: ");
        sb.append(sDKJson);
        BdpLogger.i("LocationServiceImpl", StringBuilderCache.release(sb));
        if (sDKJson == null || sDKJson.optInt("enable_force_accuracy") != 0 || sDKJson.optInt("enable_auth") != 1) {
            return true;
        }
        IAuthStorage authStorage = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager().getAuthStorage();
        if (checkRemotePermission()) {
            if (authStorage.getLocationAuthStatus() != 1) {
                authStorage.removePermissionRecord(MiniAppPermissions.LOCATION);
                authStorage.setLocationAuthStatus(1);
            }
            return true;
        }
        if (authStorage.getLocationAuthStatus() != 0) {
            authStorage.removePermissionRecord(MiniAppPermissions.LOCATION);
            authStorage.setLocationAuthStatus(0);
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.locationCore$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 421));
        ((ForeBackgroundService) getAppContext().getService(ForeBackgroundService.class)).registerForeBackgroundListener(new ForeBackgroundService.ForeBackgroundListener() { // from class: com.tt.miniapp.map.LocationServiceImpl.1
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onBackgroundOverLimitTime() {
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onBackground() {
                LocationServiceImpl locationServiceImpl = LocationServiceImpl.this;
                if (locationServiceImpl.isLocating) {
                    locationServiceImpl.getLocationCore().stopLocation();
                }
                LocationServiceImpl.this.getLocationCore().onBackgroundSwitch(true);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onForeground() {
                LocationServiceImpl locationServiceImpl = LocationServiceImpl.this;
                String str = locationServiceImpl.cacheStartLocationParamType;
                ExtendDataFetchListener<LocationEntity, LocationEntity.FailType> extendDataFetchListener = locationServiceImpl.cacheStartLocationParamCallback;
                if (locationServiceImpl.isLocating && str != null && extendDataFetchListener != null) {
                    locationServiceImpl.startLocation(str, extendDataFetchListener);
                }
                LocationServiceImpl.this.getLocationCore().onBackgroundSwitch(false);
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.location.contextservice.LocationService
    public void getLocation(boolean z, final ValueCallback<BdpLocation> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        getLocationCore().getLocation(z, new LocationCore.LocationCallback() { // from class: com.tt.miniapp.map.LocationServiceImpl.getLocation.1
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

    @Override // com.bytedance.bdp.appbase.location.contextservice.LocationService
    public void startLocation(String type, final ExtendDataFetchListener<LocationEntity, LocationEntity.FailType> callback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.isLocating = true;
        this.cacheStartLocationParamType = type;
        this.cacheStartLocationParamCallback = callback;
        getLocationCore().startLocation(type, new LocationCore.LocationCallback() { // from class: com.tt.miniapp.map.LocationServiceImpl.startLocation.1
            @Override // com.tt.miniapp.map.LocationCore.LocationCallback
            public void onFailure(int i, String str) {
                ExtendDataFetchResult extendDataFetchResultCreateCustomizeFail;
                this.isLocating = false;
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
            public void onSuccess(BdpLocator.LocateConfig config, BdpLocation location) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(location, "location");
                double longitude = location.getLongitude();
                double latitude = location.getLatitude();
                double speed = location.getSpeed();
                double accuracy = location.getAccuracy();
                double altitude = location.getAltitude();
                double horizontalAccuracy = location.getHorizontalAccuracy();
                double verticalAccuracyMeters = location.getVerticalAccuracyMeters();
                String city = location.getCity();
                String str = "";
                if (city == null) {
                    city = "";
                }
                String province = location.getProvince();
                if (province == null) {
                    province = "";
                }
                String district = location.getDistrict();
                if (district != null) {
                    str = district;
                }
                callback.onCompleted(ExtendDataFetchResult.Companion.createOK(new LocationEntity(latitude, longitude, speed, accuracy, altitude, verticalAccuracyMeters, horizontalAccuracy, province, city, str, false, "sdk", 0L)));
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.location.contextservice.LocationService
    public void openLocation(OpenLocationEntity param, SimpleOperateListener callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            callback.onCompleted(BaseOperateResult.Companion.createInternalError("Activity is null, can't get current activity"));
            return;
        }
        if (!getLocationCore().isSupported()) {
            callback.onCompleted(BaseOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("LocationServiceImpl::openLocation", "openMapActivity");
        }
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).openLocation(currentActivity, getAppContext().getUniqueId(), param.name, param.address, param.latitude, param.longitude, param.scale, param.extraInfo);
        callback.onCompleted(BaseOperateResult.Companion.createOK());
    }

    @Override // com.bytedance.bdp.appbase.location.contextservice.LocationService
    public void chooseLocation(ChooseLocationEntity param, final SimpleDataFetchListener<ChooseLocationEntity> callback) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            callback.onCompleted(DataFetchResult.Companion.createInternalError("activity is null"));
            return;
        }
        Double d = param.latitude;
        Double d2 = param.longitude;
        BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
        String uniqueId = getAppContext().getUniqueId();
        Double d3 = null;
        if (d != null && (d.doubleValue() < -90.0d || d.doubleValue() > 90.0d)) {
            d = null;
        }
        if (d2 == null || (d2.doubleValue() >= -180.0d && d2.doubleValue() <= 180.0d)) {
            d3 = d2;
        }
        Boolean bool = param.poiOnly;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!bdpMiniAppService.chooseLocationActivity(currentActivity, uniqueId, d, d3, zBooleanValue, new InterfaceC1803480wvH() { // from class: com.tt.miniapp.map.LocationServiceImpl$chooseLocation$support$1
            @Override // X.InterfaceC1803480wvH
            public void onCancel() {
                callback.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_CANCEL, null, null));
            }

            @Override // X.InterfaceC1803480wvH
            public void onFailed(String str) {
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    if (Intrinsics.areEqual(str, "unknown")) {
                        callback.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_UNKNOWN, str, null));
                        return;
                    } else {
                        callback.onCompleted(DataFetchResult.Companion.createInternalError(str));
                        return;
                    }
                }
                callback.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_UNKNOWN, null, null));
            }

            @Override // X.InterfaceC1803480wvH
            public void onResult(ChooseLocationResultEntity chooseLocationResultEntity) {
                if (chooseLocationResultEntity == null) {
                    callback.onCompleted(DataFetchResult.Companion.createUnknownError("returned entity null"));
                } else {
                    callback.onCompleted(DataFetchResult.Companion.createOK(new ChooseLocationEntity(Double.valueOf(chooseLocationResultEntity.getLatitude()), Double.valueOf(chooseLocationResultEntity.getLongitude()), chooseLocationResultEntity.getName(), chooseLocationResultEntity.getAddress(), null)));
                }
            }
        })) {
            callback.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    @Override // com.bytedance.bdp.appbase.location.contextservice.LocationService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getLocation(java.lang.String r5, boolean r6, com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener<com.bytedance.bdp.appbase.location.contextservice.entity.LocationEntity, com.bytedance.bdp.appbase.location.contextservice.entity.LocationEntity.FailType> r7) {
        /*
            r4 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.tt.miniapp.settings.keys.Settings r0 = com.tt.miniapp.settings.keys.Settings.BDP_HIGH_ACCURACY_LOCATION
            java.lang.String r0 = r0.toString()
            org.json.JSONObject r1 = com.tt.miniapp.settings.util.SettingsUtil.getSDKJson(r0)
            if (r1 == 0) goto L43
            java.lang.String r0 = "enable_force_accuracy"
            int r0 = r1.optInt(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L21:
            r2 = 1
            if (r3 == 0) goto L3a
            int r1 = r3.intValue()
            r0 = 2
            if (r1 == r0) goto L32
            int r0 = r3.intValue()
            if (r0 != r2) goto L3a
        L31:
            r2 = 0
        L32:
            com.tt.miniapp.map.LocationCore r0 = r4.getLocationCore()
            r0.getLocation(r5, r2, r7)
            return
        L3a:
            if (r6 == 0) goto L31
            boolean r0 = r4.checkRemotePermission()
            if (r0 == 0) goto L31
            goto L32
        L43:
            r3 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.map.LocationServiceImpl.getLocation(java.lang.String, boolean, com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener):void");
    }
}
