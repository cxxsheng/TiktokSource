package com.bytedance.minigame.merge.service.plug.maplocate.amap.locate;

import android.content.Context;
import com.byted.mgl.merge.service.model.BdpLatLng;
import com.byted.mgl.merge.service.model.BdpLocation;
import com.byted.mgl.merge.service.model.BdpLocator;

/* loaded from: classes30.dex */
public class TmaLocateInstance implements BdpLocator {
    public Context context;
    public TMALocationManager mLocationManager;

    @Override // com.byted.mgl.merge.service.model.BdpLocator
    public BdpLocation getLastKnwonLocation() {
        return this.mLocationManager.getLastKnwonLocation();
    }

    @Override // com.byted.mgl.merge.service.model.BdpLocator
    public void stopLocate(BdpLocator.ILocationListener iLocationListener) {
        this.mLocationManager.stopLocate(iLocationListener);
    }

    public TmaLocateInstance(Context context) {
        this.mLocationManager = new TMALocationManager(context);
    }

    @Override // com.byted.mgl.merge.service.model.BdpLocator
    public void startLocate(BdpLocator.LocateConfig locateConfig, BdpLocator.ILocationListener iLocationListener) {
        this.mLocationManager.startLocate(locateConfig, iLocationListener);
    }

    @Override // com.byted.mgl.merge.service.model.BdpLocator
    public BdpLocator.ISearchTask searchPoiListByLatLng(BdpLatLng bdpLatLng, int i, int i2, int i3, BdpLocator.PoiResultCallback poiResultCallback) {
        return this.mLocationManager.searchPoiListByLatLng(bdpLatLng, i, i2, i3, poiResultCallback);
    }

    @Override // com.byted.mgl.merge.service.model.BdpLocator
    public BdpLocator.ISearchTask searchPoiListByKeyword(BdpLatLng bdpLatLng, String str, String str2, int i, int i2, BdpLocator.PoiResultCallback poiResultCallback) {
        return this.mLocationManager.searchPoiListByKeyword(bdpLatLng, str, str2, i, i2, poiResultCallback);
    }
}
