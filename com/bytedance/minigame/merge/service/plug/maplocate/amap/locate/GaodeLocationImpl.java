package com.bytedance.minigame.merge.service.plug.maplocate.amap.locate;

import android.content.Context;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.byted.mgl.merge.service.model.BdpLocation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes41.dex */
public class GaodeLocationImpl extends AbsLocationProvider {
    public AMapLocationListener locationListener;
    public final Context mContext;
    public boolean mDestroyed;
    public AMapLocationClient mLocationCLient;
    public final AMapLocationClientOption mLocationOption;

    public static void com_bytedance_minigame_merge_service_plug_maplocate_amap_locate_GaodeLocationImpl_948417559_com_amap_api_location_AMapLocationClient_startLocation(AMapLocationClient aMapLocationClient) {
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
        extraInfo.setHashTokenValue(948417559);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200100, "com/amap/api/location/AMapLocationClient", "startLocation", aMapLocationClient, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        aMapLocationClient.startLocation();
    }

    @Override // com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.AbsLocationProvider
    public int getLocationType() {
        return 2;
    }

    @Override // com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.AbsLocationProvider
    public String getSharedPreferenceSaveKey() {
        return "gd_loc_json";
    }

    private void destroyAmapInstance() {
        AMapLocationClient aMapLocationClient = this.mLocationCLient;
        if (aMapLocationClient != null) {
            aMapLocationClient.unRegisterLocationListener(this.locationListener);
            this.mLocationCLient.onDestroy();
        }
        this.mDestroyed = true;
    }

    public void onDestroy() {
        AMapLocationClient aMapLocationClient = this.mLocationCLient;
        if (aMapLocationClient != null) {
            aMapLocationClient.unRegisterLocationListener(this.locationListener);
            this.mLocationCLient.onDestroy();
            this.mLocationCLient = null;
        }
    }

    @Override // com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.AbsLocationProvider
    public void onRealLocateStop() {
        AMapLocationClient aMapLocationClient = this.mLocationCLient;
        if (aMapLocationClient == null) {
            return;
        }
        try {
            aMapLocationClient.stopLocation();
            destroyAmapInstance();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.se.plu1.map1.am.loc7.gao1", "orea1loc3sto", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("GaodeLocationImpl", "onRealLocateStop", th);
        }
    }

    private void ensureAmapInstanceInit() {
        try {
            if (this.mDestroyed) {
                AMapLocationClient aMapLocationClient = new AMapLocationClient(this.mContext.getApplicationContext());
                this.mLocationCLient = aMapLocationClient;
                aMapLocationClient.setLocationListener(this.locationListener);
                this.mDestroyed = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.se.plu1.map1.am.loc7.gao1", "ensamains1in", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public GaodeLocationImpl(Context context) {
        super(context);
        this.mDestroyed = true;
        this.locationListener = new AMapLocationListener() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.GaodeLocationImpl.1
            /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
            @Override // com.amap.api.location.AMapLocationListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onLocationChanged(com.amap.api.location.AMapLocation r14) {
                /*
                    r13 = this;
                    r0 = 101329(0x18bd1, float:1.41992E-40)
                    r9 = r13
                    boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r0, r9)
                    r2 = 1
                    java.lang.Object[] r10 = new java.lang.Object[r2]
                    r4 = 0
                    r10[r4] = r14
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r0, r9, r10)
                    r0 = r0 | r1
                    if (r0 != 0) goto L3e
                    com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
                    r5.<init>()
                    com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
                    java.lang.String r0 = "(Lcom/amap/api/location/AMapLocation;)V"
                    r12.<init>(r4, r0)
                    r0 = -1837765113(0xffffffff9275ee07, float:-7.760176E-28)
                    r12.setHashTokenValue(r0)
                    r12.psm = r4
                    r6 = 101329(0x18bd1, float:1.41992E-40)
                    java.lang.String r7 = "com/bytedance/minigame/merge/service/plug/maplocate/amap/locate/GaodeLocationImpl$1"
                    java.lang.String r8 = "onLocationChanged"
                    java.lang.String r11 = "void"
                    com.bytedance.helios.statichook.api.Result r0 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
                    boolean r0 = r0.isIntercept()
                    if (r0 == 0) goto L3e
                    return
                L3e:
                    if (r14 == 0) goto L78
                    int r3 = r14.getErrorCode()
                    java.lang.String r6 = r14.getErrorInfo()
                    java.lang.Object[] r5 = new java.lang.Object[r2]
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r0 = "amap error code: "
                    r1.<init>(r0)
                    r1.append(r3)
                    java.lang.String r0 = " detail:"
                    r1.append(r0)
                    r1.append(r6)
                    java.lang.String r0 = r1.toString()
                    r5[r4] = r0
                    java.lang.String r0 = "GaodeLocationImpl"
                    com.tt.miniapphost.AppBrandLogger.d(r0, r5)
                    int r0 = r14.getErrorCode()
                    if (r0 != 0) goto L79
                    com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.GaodeLocationImpl r0 = com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.GaodeLocationImpl.this
                    com.byted.mgl.merge.service.model.BdpLocation r1 = r0.convertAmapToTMALocation(r14)
                    com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.GaodeLocationImpl r0 = com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.GaodeLocationImpl.this
                    r0.notifySuccess(r1)
                L78:
                    return
                L79:
                    r0 = 2
                    r1 = 5
                    if (r3 == r0) goto L98
                    r0 = 3
                    if (r3 == r0) goto L98
                    r0 = 4
                    if (r3 == r0) goto L98
                    if (r3 == r1) goto L98
                    r0 = 18
                    if (r3 == r0) goto L98
                    r0 = 19
                    if (r3 == r0) goto L98
                    switch(r3) {
                        case 11: goto L98;
                        case 12: goto L96;
                        case 13: goto L98;
                        case 14: goto L98;
                        default: goto L90;
                    }
                L90:
                    com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.GaodeLocationImpl r0 = com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.GaodeLocationImpl.this
                    r0.notifyFailed(r2, r3)
                    return
                L96:
                    r2 = 4
                    goto L90
                L98:
                    r2 = 5
                    goto L90
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.GaodeLocationImpl.AnonymousClass1.onLocationChanged(com.amap.api.location.AMapLocation):void");
            }
        };
        this.mContext = context;
        this.mLocationOption = new AMapLocationClientOption();
    }

    @Override // com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.AbsLocationProvider
    public void onRealLocateStart(boolean z) {
        try {
            this.mLocationOption.setGpsFirst(z);
            this.mLocationOption.setInterval(2000L);
            this.mLocationOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
            ensureAmapInstanceInit();
            this.mLocationCLient.setLocationOption(this.mLocationOption);
            com_bytedance_minigame_merge_service_plug_maplocate_amap_locate_GaodeLocationImpl_948417559_com_amap_api_location_AMapLocationClient_startLocation(this.mLocationCLient);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.se.plu1.map1.am.loc7.gao1", "orea1loc3st", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("GaodeLocationImpl", "locate exception", e);
        }
    }

    public BdpLocation convertAmapToTMALocation(AMapLocation aMapLocation) {
        BdpLocation bdpLocation = new BdpLocation("");
        bdpLocation.setProvider(aMapLocation.getProvider());
        bdpLocation.setLatitude(aMapLocation.getLatitude());
        bdpLocation.setLongitude(aMapLocation.getLongitude());
        bdpLocation.setTime(aMapLocation.getTime());
        bdpLocation.setSpeed(aMapLocation.getSpeed());
        bdpLocation.setAccuracy(aMapLocation.getAccuracy());
        bdpLocation.setAltitude(aMapLocation.getAltitude());
        bdpLocation.setAddress(aMapLocation.getAddress());
        bdpLocation.setCountry(aMapLocation.getCountry());
        bdpLocation.setProvider(aMapLocation.getProvince());
        bdpLocation.setCity(aMapLocation.getCity());
        bdpLocation.setDistrict(aMapLocation.getDistrict());
        bdpLocation.setRawImplStatusCode(aMapLocation.getErrorCode());
        return bdpLocation;
    }
}
