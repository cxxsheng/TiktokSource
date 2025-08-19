package com.bytedance.bdp.serviceapi.defaults.map.model;

import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import java.util.List;

/* loaded from: classes30.dex */
public interface BdpLocator {

    public interface ILocationListener {
        void onError(Exception exc);

        void onLocationChanged(BdpLocation bdpLocation);
    }

    public interface ISearchTask {
        void cancel();
    }

    public static class LocateConfig {
        public boolean isHighAccuracy;
        public long timeout = 7000;
        public long maxCacheTime = 60000;
        public long interval = 5000;
    }

    public interface PoiResultCallback {
        void onFailed();

        void onSucceed(List<BdpPoiInfo> list);
    }

    void getLocation(LocateConfig locateConfig, ILocationListener iLocationListener);

    BdpLocation getLocationCache();

    void onAppBackgroundSwitch(boolean z);

    ISearchTask searchPoiListByKeyword(BdpLatLng bdpLatLng, String str, String str2, int i, int i2, PoiResultCallback poiResultCallback);

    ISearchTask searchPoiListByLatLng(BdpLatLng bdpLatLng, int i, int i2, int i3, PoiResultCallback poiResultCallback);

    void startLocation(LocateConfig locateConfig, ILocationListener iLocationListener);

    void stopLocation();
}
