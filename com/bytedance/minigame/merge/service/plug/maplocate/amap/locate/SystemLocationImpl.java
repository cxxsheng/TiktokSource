package com.bytedance.minigame.merge.service.plug.maplocate.amap.locate;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.location.IPrivacyLocation;
import com.byted.mgl.merge.service.model.BdpCoordinateTransformUtil;
import com.byted.mgl.merge.service.model.BdpLocation;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapphost.AppBrandLogger;
import java.io.IOException;
import java.util.List;

/* loaded from: classes30.dex */
public class SystemLocationImpl extends AbsLocationProvider {
    public Context context;
    public Geocoder geocoder;
    public LocationListener listener;
    public LocationManager locationManager;

    @Override // com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.AbsLocationProvider
    public int getLocationType() {
        return 1;
    }

    @Override // com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.AbsLocationProvider
    public String getSharedPreferenceSaveKey() {
        return "sys_loc_json";
    }

    @Override // com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.AbsLocationProvider
    public void onRealLocateStop() {
        try {
            this.locationManager.removeUpdates(this.listener);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.se.plu1.map1.am.loc7.sys17", "orea1loc3sto", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("SystemLocationImpl", "onRealLocateStop", th);
        }
    }

    public SystemLocationImpl(Context context) {
        super(context);
        this.context = context;
        this.locationManager = (LocationManager) context.getSystemService("location");
        this.geocoder = new Geocoder(context);
        this.listener = new LocationListener() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.SystemLocationImpl.1
            public AsyncContext _async_context;

            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                Object[] objArr = {location};
                if (!(HeliosOptimize.shouldSkip(100038, this, objArr) | HeliosOptimize.shouldSkip(100038, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/Location;)V");
                    extraInfo.setHashTokenValue(1366976148);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100038, "com/bytedance/minigame/merge/service/plug/maplocate/amap/locate/SystemLocationImpl$1", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_bytedance_minigame_merge_service_plug_maplocate_amap_locate_SystemLocationImpl$1_fork_by_transmit_onLocationChanged(location);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i, Bundle bundle) {
            }

            public void com_bytedance_minigame_merge_service_plug_maplocate_amap_locate_SystemLocationImpl$1_fork_by_transmit_onLocationChanged(Location location) {
                if (location == null || !BdpCoordinateTransformUtil.isValidLatLng(location.getLatitude(), location.getLongitude())) {
                    return;
                }
                SystemLocationImpl.this.fillGeoCoderInfoAndSave(new BdpLocation(location));
            }
        };
    }

    public void fillGeoCoderInfoAndSave(final BdpLocation bdpLocation) {
        final BdpThreadService bdpThreadService = (BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class);
        bdpThreadService.executeCPU(new Runnable() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.SystemLocationImpl.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    final Address addressed = SystemLocationImpl.this.getAddressed(bdpLocation);
                    bdpThreadService.runOnUIThread(new Runnable() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.SystemLocationImpl.2.1
                        public CallbackRunnable _d_p;

                        /* renamed from: com_bytedance_minigame_merge_service_plug_maplocate_amap_locate_SystemLocationImpl$2$1_-469874811_android_location_Address_getCountryName, reason: not valid java name */
                        public static String m605x8a007ea8(Address address) {
                            if (HeliosOptimize.shouldSkip(100044, address)) {
                                return address.getCountryName();
                            }
                            Object[] objArr = new Object[0];
                            if (HeliosOptimize.shouldSkip(100044, address, objArr)) {
                                return address.getCountryName();
                            }
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                            extraInfo.setHashTokenValue(-469874811);
                            extraInfo.psm = 0;
                            Result resultPreInvoke = heliosApiHook.preInvoke(100044, "android/location/Address", "getCountryName", address, objArr, "java.lang.String", extraInfo);
                            return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : address.getCountryName();
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            Address address = addressed;
                            if (address == null) {
                                SystemLocationImpl.this.notifyFailed(1);
                                return;
                            }
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            BdpLocation bdpLocation2 = bdpLocation;
                            if (bdpLocation2 == null) {
                                SystemLocationImpl.this.notifyFailed(1);
                                return;
                            }
                            bdpLocation2.setCountry(m605x8a007ea8(address));
                            bdpLocation.setProvider(addressed.getAdminArea());
                            bdpLocation.setCity(addressed.getLocality());
                            bdpLocation.setDistrict(addressed.getSubLocality());
                            bdpLocation.setAddress(addressed.getThoroughfare());
                            double[] dArrWgs84togcj02 = BdpCoordinateTransformUtil.wgs84togcj02(bdpLocation.getLongitude(), bdpLocation.getLatitude());
                            bdpLocation.setLongitude(dArrWgs84togcj02[0]);
                            bdpLocation.setLatitude(dArrWgs84togcj02[1]);
                            AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                            SystemLocationImpl.this.notifySuccess(bdpLocation);
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.mi.me.se.plu1.map1.am.loc7.SystemLocationImpl$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    AppBrandLogger.d("SystemLocationImpl", null);
                    SystemLocationImpl.this.notifySuccess(bdpLocation);
                }
            }
        });
    }

    public Address getAddressed(BdpLocation bdpLocation) throws IOException {
        try {
            List<Address> fromLocation = this.geocoder.getFromLocation(bdpLocation.getLatitude(), bdpLocation.getLongitude(), 1);
            if (fromLocation == null || fromLocation.size() <= 0) {
                return null;
            }
            return fromLocation.get(0);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.se.plu1.map1.am.loc7.sys17", "gadd11", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.AbsLocationProvider
    public void onRealLocateStart(boolean z) {
        final String str;
        if (z) {
            str = "gps";
        } else {
            str = "network";
        }
        final BdpThreadService bdpThreadService = (BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class);
        if (!this.locationManager.getProviders(true).contains(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("system not enable the ");
            sb.append(str);
            AppBrandLogger.d("SystemLocationImpl", StringBuilderCache.release(sb));
            bdpThreadService.runOnUIThread(new Runnable() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.SystemLocationImpl.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                }
            });
            return;
        }
        bdpThreadService.executeCPU(new Runnable() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.SystemLocationImpl.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    IPrivacyLocation locationDelegate = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getLocationDelegate();
                    SystemLocationImpl systemLocationImpl = SystemLocationImpl.this;
                    locationDelegate.requestLocationUpdates(systemLocationImpl.locationManager, str, 2000L, 0.0f, systemLocationImpl.listener, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), PrivacyTokenUtil.INSTANCE.getLocToken("lo.sdk"));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.mi.me.se.plu1.map1.am.loc7.SystemLocationImpl$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    AppBrandLogger.e("SystemLocationImpl", th);
                    bdpThreadService.runOnUIThread(new Runnable() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.SystemLocationImpl.4.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                        }
                    });
                }
            }
        });
    }
}
