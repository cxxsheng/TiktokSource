package com.minigame.merge.miniapp.map;

import X.C0JRK;
import X.C1803750wvi;
import X.C1803780wvl;
import android.app.Activity;
import android.os.Build;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.location.BdpMapService;
import com.byted.mgl.merge.service.model.BdpLocation;
import com.byted.mgl.merge.service.model.BdpLocator;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.appbase.location.contextservice.LocationService;
import com.bytedance.minigame.merge.appbase.location.contextservice.entity.ChooseLocationEntity;
import com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity;
import com.bytedance.minigame.merge.appbase.location.contextservice.entity.OpenLocationEntity;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapp.secrecy.MiniAppSecrecyService;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LocationServiceImpl extends LocationService {
    public static final C1803780wvl Companion = new Object() { // from class: X.0wvl
    };
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public BdpLocation cachedLocation;
    public final Lazy d;
    public final BdpHandler handler;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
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

    public final CopyOnWriteArrayList<C1803750wvi> getGetLocationTasks() {
        return (CopyOnWriteArrayList) this.c.getValue();
    }

    public final BdpLocator getLocator() {
        return (BdpLocator) this.b.getValue();
    }

    public final BdpMapService getMapService() {
        return (BdpMapService) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(81));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS560S0200000_35(context, this, 43));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(80));
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper()");
        BdpHandler bdpHandler = new BdpHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        QmiHandler.setName2(bdpHandler, "LocationServiceImpl_<init>_handler");
        this.handler = bdpHandler;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 218));
        ((ForeBackgroundService) context.getService(ForeBackgroundService.class)).registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: X.0wvj
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public final void onBackground() {
                Iterator<C1803750wvi> it = this.LIZ.getGetLocationTasks().iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
                this.LIZ.getGetLocationTasks().clear();
            }
        });
    }

    public final void notifyGetLocationFailed(ExtendDataFetchResult<GetLocationEntity, GetLocationEntity.FailType> extendDataFetchResult, ExtendDataFetchListener<GetLocationEntity, GetLocationEntity.FailType> extendDataFetchListener) {
        ((MiniAppSecrecyService) this.d.getValue()).notifyStateStop(MiniGamePermissions.LOCATION.getPermissionId());
        extendDataFetchListener.onCompleted((ExtendDataFetchResult<GetLocationEntity, E>) extendDataFetchResult);
    }

    @Override // com.bytedance.minigame.merge.appbase.location.contextservice.LocationService
    public void openLocation(OpenLocationEntity param, SimpleOperateListener callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            callback.onCompleted(BaseOperateResult.Companion.createInternalError("Activity is null, can't get current activity"));
        } else {
            if (getMapService() == null) {
                callback.onCompleted(BaseOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
                return;
            }
            AppBrandLogger.d("LocationServiceImpl::openLocation", "openMapActivity");
            ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).openLocation(currentActivity, getAppContext().getUniqueId(), param.name, param.address, param.latitude, param.longitude, param.scale, param.extraInfo);
            callback.onCompleted(BaseOperateResult.Companion.createOK());
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.location.contextservice.LocationService
    public void chooseLocation(ChooseLocationEntity param, final SimpleDataFetchListener<ChooseLocationEntity> callback) {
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
        if (!bdpMiniAppService.chooseLocationActivity(currentActivity, uniqueId, d, d3, new BdpMiniAppService.ChooseLocationCallback() { // from class: X.0wru
            @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.ChooseLocationCallback
            public final void onCancel() {
                callback.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_CANCEL, null, null));
            }

            @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.ChooseLocationCallback
            public final void onFailed(String str) {
                if (str == null) {
                    callback.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_UNKNOWN, null, null));
                } else {
                    callback.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_UNKNOWN, str, null));
                }
            }

            @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.ChooseLocationCallback
            public final void onResult(C1801400wrv c1801400wrv) {
                if (c1801400wrv == null) {
                    callback.onCompleted(DataFetchResult.Companion.createUnknownError("returned entity null"));
                } else {
                    callback.onCompleted(DataFetchResult.Companion.createOK(new ChooseLocationEntity(Double.valueOf(c1801400wrv.LIZ), Double.valueOf(c1801400wrv.LIZIZ), c1801400wrv.LIZJ, c1801400wrv.LIZLLL)));
                }
            }
        })) {
            callback.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null, null));
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.location.contextservice.LocationService
    public void getLocation(String type, ExtendDataFetchListener<GetLocationEntity, GetLocationEntity.FailType> callback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((MiniAppSecrecyService) this.d.getValue()).notifyStateStart(MiniGamePermissions.LOCATION.getPermissionId());
        if (getAppContext().getCurrentActivity() == null) {
            notifyGetLocationFailed(ExtendDataFetchResult.Companion.createInternalError("activity is null", null), callback);
            return;
        }
        if (getMapService() != null && getLocator() != null) {
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String lowerCase = type.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            LocateType locateType = LocateType.WGS84;
            if (!Intrinsics.areEqual(lowerCase, locateType.getValue())) {
                LocateType locateType2 = LocateType.GCJ02;
                if (Intrinsics.areEqual(lowerCase, locateType2.getValue())) {
                    locateType = locateType2;
                }
            }
            if (this.cachedLocation != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                BdpLocation bdpLocation = this.cachedLocation;
                Intrinsics.checkNotNull(bdpLocation);
                if (jCurrentTimeMillis - bdpLocation.getTime() < 60000) {
                    BdpLocation bdpLocation2 = this.cachedLocation;
                    Intrinsics.checkNotNull(bdpLocation2);
                    notifyGetLocationSucceed(bdpLocation2, locateType, callback);
                    return;
                }
            }
            C1803750wvi c1803750wvi = new C1803750wvi(this, locateType, callback);
            getGetLocationTasks().add(c1803750wvi);
            BdpLocator.LocateConfig locateConfig = new BdpLocator.LocateConfig();
            locateConfig.isUseGps = false;
            locateConfig.timeout = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            c1803750wvi.LJFF.handler.postDelayed(c1803750wvi.LIZLLL, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            BdpLocator locator = c1803750wvi.LJFF.getLocator();
            if (locator != null) {
                locator.startLocate(locateConfig, c1803750wvi.LJ);
                return;
            }
            return;
        }
        notifyGetLocationFailed(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null), callback);
    }

    public final void notifyGetLocationSucceed(BdpLocation bdpLocation, LocateType locateType, ExtendDataFetchListener<GetLocationEntity, GetLocationEntity.FailType> extendDataFetchListener) {
        double verticalAccuracyMeters;
        double[] dArr;
        MiniAppSecrecyService miniAppSecrecyService = (MiniAppSecrecyService) this.d.getValue();
        BdpPermission bdpPermission = MiniGamePermissions.LOCATION;
        miniAppSecrecyService.notifyStateStop(bdpPermission.getPermissionId());
        if (((MiniAppSecrecyService) this.d.getValue()).isSecrecyDenied(getAppContext(), bdpPermission.getPermissionId())) {
            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) GetLocationEntity.FailType.PERMISSION_DENIED, (GetLocationEntity.FailType) null));
            return;
        }
        BdpLocation bdpLocation2 = new BdpLocation(bdpLocation);
        if (locateType == LocateType.WGS84) {
            double longitude = bdpLocation2.getLongitude();
            double latitude = bdpLocation2.getLatitude();
            if (longitude >= 72.004d && longitude <= 137.8347d && latitude >= 0.8293d && latitude <= 55.8271d) {
                double d = longitude - 105.0d;
                double d2 = latitude - 35.0d;
                double d3 = d * 2.0d;
                double d4 = d * 0.1d;
                double d5 = d4 * d2;
                double dSqrt = (d3 - 100.0d) + (d2 * 3.0d) + (d2 * 0.2d * d2) + d5 + (Math.sqrt(Math.abs(d)) * 0.2d);
                double d6 = 6.0d * d * 3.141592653589793d;
                double d7 = d3 * 3.141592653589793d;
                double d8 = d2 * 3.141592653589793d;
                double dSin = dSqrt + ((((Math.sin(d6) * 20.0d) + (Math.sin(d7) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(d8) * 20.0d) + (Math.sin((d2 / 3.0d) * 3.141592653589793d) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d2 / 12.0d) * 3.141592653589793d) * 160.0d) + (Math.sin(d8 / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
                double dSqrt2 = d + 300.0d + (d2 * 2.0d) + (d4 * d) + d5 + (Math.sqrt(Math.abs(d)) * 0.1d) + ((((Math.sin(d6) * 20.0d) + (Math.sin(d7) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(d * 3.141592653589793d) * 20.0d) + (Math.sin((d / 3.0d) * 3.141592653589793d) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d / 12.0d) * 3.141592653589793d) * 150.0d) + (Math.sin((d / 30.0d) * 3.141592653589793d) * 300.0d)) * 2.0d) / 3.0d);
                double d9 = (latitude / 180.0d) * 3.141592653589793d;
                double dSin2 = Math.sin(d9);
                double d10 = 1.0d - ((0.006693421622965943d * dSin2) * dSin2);
                double dSqrt3 = Math.sqrt(d10);
                dArr = new double[]{(longitude * 2.0d) - (longitude + ((dSqrt2 * 180.0d) / (((6378245.0d / dSqrt3) * Math.cos(d9)) * 3.141592653589793d))), (latitude * 2.0d) - (latitude + ((dSin * 180.0d) / ((6335552.717000426d / (d10 * dSqrt3)) * 3.141592653589793d)))};
            } else {
                dArr = new double[]{longitude, latitude};
            }
            bdpLocation2.setLongitude(dArr[0]);
            bdpLocation2.setLatitude(dArr[1]);
        }
        if (!C0JRK.LIZ(bdpLocation2.getLatitude(), bdpLocation2.getLongitude())) {
            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) GetLocationEntity.FailType.INVALID_LAT_LNG, (GetLocationEntity.FailType) null));
            return;
        }
        double longitude2 = bdpLocation2.getLongitude();
        double latitude2 = bdpLocation2.getLatitude();
        double speed = bdpLocation2.getSpeed();
        double accuracy = bdpLocation2.getAccuracy();
        double altitude = bdpLocation2.getAltitude();
        double horizontalAccuracy = bdpLocation2.getHorizontalAccuracy();
        if (Build.VERSION.SDK_INT >= 26) {
            verticalAccuracyMeters = bdpLocation2.getVerticalAccuracyMeters();
        } else {
            verticalAccuracyMeters = 0.0d;
        }
        String city = bdpLocation2.getCity();
        if (city == null) {
            city = "";
        }
        GetLocationEntity getLocationEntity = new GetLocationEntity(latitude2, longitude2, speed, accuracy, altitude, verticalAccuracyMeters, horizontalAccuracy, city);
        extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createOK(getLocationEntity));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("locate success:from");
        sb.append(bdpLocation2.getLocType());
        sb.append(" result:");
        sb.append(getLocationEntity);
        AppBrandLogger.d("LocationServiceImpl::getLocation", StringBuilderCache.release(sb));
    }
}
