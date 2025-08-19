package com.tt.miniapp.locate;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.appbase.location.contextservice.entity.LocationEntity;
import com.bytedance.bdp.appbase.service.protocol.locate.LocateReporterService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocation;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestOptions;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.AppbrandConstantFlavor;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.thread.sync.Function;
import com.tt.miniapp.thread.sync.Observable;
import com.tt.miniapp.thread.sync.Subscriber;
import com.tt.miniapphost.util.CoordinateTransformUtil;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class LocateReporterImpl extends LocateReporterService {
    public static final String BASE_URL = AppbrandConstantFlavor.OpenApi.getUserLocationURL();
    public BdpAppContext context;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.locate.LocateReporterService
    public void report() {
        reportLocationAsyncWhenAppinfoReady();
    }

    public void reportLocationAsyncWhenAppinfoReady() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("LocateReporter", "reportLocationAsyncWhenAppinfoReady");
        }
        Observable observableCreate = Observable.create(new Function<Void>() { // from class: com.tt.miniapp.locate.LocateReporterImpl.1
            @Override // com.tt.miniapp.thread.sync.Function
            public Void fun() {
                LocateReporterImpl.this.reportLocationWithSession();
                return null;
            }
        });
        observableCreate.schudleOn(ThreadPools.longIO());
        observableCreate.subscribeSimple();
    }

    public void requireAndReportLocation() {
        if (this.context.getAppInfo().getIsOpenLocation() == 1) {
            ((LocationService) this.context.getService(LocationService.class)).getLocation("gcj02", true, new ExtendDataFetchListener<LocationEntity, LocationEntity.FailType>() { // from class: com.tt.miniapp.locate.LocateReporterImpl.2
                public void onBusinessError(LocationEntity.FailType failType, ExtendDataFetchResult<LocationEntity, LocationEntity.FailType> extendDataFetchResult) {
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                public void onCommonError(ExtendDataFetchResult<LocationEntity, LocationEntity.FailType> extendDataFetchResult) {
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                public void onSuccess(LocationEntity locationEntity) {
                    BdpLocation bdpLocation = new BdpLocation("");
                    bdpLocation.setLatitude(locationEntity.latitude);
                    bdpLocation.setLongitude(locationEntity.longitude);
                    LocateReporterImpl locateReporterImpl = LocateReporterImpl.this;
                    locateReporterImpl.startNetworkRequest(bdpLocation, locateReporterImpl.context.getAppInfo().getAppId());
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendDataFetchResult extendDataFetchResult) {
                    onBusinessError((LocationEntity.FailType) r1, (ExtendDataFetchResult<LocationEntity, LocationEntity.FailType>) extendDataFetchResult);
                }
            });
        } else if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("LocateReporter", "isOpenLocation false.return");
        }
    }

    public void reportLocationWithSession() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("LocateReporter", "requireAndReportLocation");
        }
        Activity currentActivity = this.context.getCurrentActivity();
        if (currentActivity == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("LocateReporter", "activity null");
            }
        } else {
            if (!((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniAppPermissions.LOCATION)) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("LocateReporter", "no appbrand permission");
                    return;
                }
                return;
            }
            BdpPermissionService bdpPermissionService = (BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class);
            if (!bdpPermissionService.hasPermission(currentActivity, "android.permission.ACCESS_COARSE_LOCATION") && !bdpPermissionService.hasPermission(currentActivity, "android.permission.ACCESS_FINE_LOCATION")) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("LocateReporter", "no app permission");
                    return;
                }
                return;
            }
            requireAndReportLocation();
        }
    }

    public LocateReporterImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.context = bdpAppContext;
    }

    public void startNetworkRequest(BdpLocation bdpLocation, String str) {
        if (bdpLocation == null) {
            return;
        }
        double[] dArrGcj02towgs84 = CoordinateTransformUtil.gcj02towgs84(bdpLocation.getLongitude(), bdpLocation.getLatitude());
        double d = dArrGcj02towgs84[0];
        double d2 = dArrGcj02towgs84[1];
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startNetworkRequest:");
            sb.append(bdpLocation.getLatitude());
            sb.append(" ");
            sb.append(bdpLocation.getLongitude());
            BdpLogger.d("LocateReporter", StringBuilderCache.release(sb));
        }
        try {
            String platformSession = InnerHostProcessBridge.getPlatformSession(str);
            if (TextUtils.isEmpty(platformSession)) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("LocateReporter", "session null,not report");
                    return;
                }
                return;
            }
            Uri.Builder builderBuildUpon = Uri.parse(BASE_URL).buildUpon();
            builderBuildUpon.appendQueryParameter("session", platformSession);
            builderBuildUpon.appendQueryParameter("appid", str);
            builderBuildUpon.appendQueryParameter("aid", BdpAppInfoUtil.getInstance().getAppId());
            builderBuildUpon.appendQueryParameter("longitude", String.valueOf(d));
            builderBuildUpon.appendQueryParameter("latitude", String.valueOf(d2));
            final String string = builderBuildUpon.build().toString();
            final BdpRequestOptions bdpRequestOptions = new BdpRequestOptions();
            bdpRequestOptions.writeTimeout = 6000L;
            bdpRequestOptions.readTimeout = 6000L;
            bdpRequestOptions.connectTimeout = 6000L;
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("LocateReporter", "post str is nothing");
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("LocateReporter", "completeUrl:", string);
            }
            Observable observableCreate = Observable.create(new Function<String>() { // from class: com.tt.miniapp.locate.LocateReporterImpl.4
                @Override // com.tt.miniapp.thread.sync.Function
                public String fun() {
                    String stringBody = ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).postJSON(BdpBaseApp.getApplication(), string, (Map<String, String>) null, (JSONObject) null, bdpRequestOptions, BdpRequest.FromSource.locate, LocateReporterImpl.this.context.getAppInfo().getSchemeInfo()).getStringBody();
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("LocateReporter", "requestResult = ", stringBody);
                    }
                    return stringBody;
                }
            });
            observableCreate.schudleOn(ThreadPools.longIO());
            observableCreate.subscribe(new Subscriber.ResultableSubscriber<String>() { // from class: com.tt.miniapp.locate.LocateReporterImpl.3
                @Override // com.tt.miniapp.thread.sync.Subscriber
                public void onError(Throwable th) {
                    BdpLogger.e("LocateReporter", "jsonerror", th);
                }

                @Override // com.tt.miniapp.thread.sync.Subscriber
                public void onSuccess(String str2) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("LocateReporter", str2);
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("LocateReporter", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                        if (JSONObjectProtectorUtils.getInt(jSONObject, "error") == 0) {
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("LocateReporter", "report success");
                            }
                        } else if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("LocateReporter", "report not success");
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.loc7.LocateReporterImpl$3", "osu", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("LocateReporter", "jsonerror", e);
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.loc7.loc37", "stnetre", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("LocateReporter", "jsonerror", th);
        }
    }
}
