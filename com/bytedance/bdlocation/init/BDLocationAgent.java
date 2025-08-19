package com.bytedance.bdlocation.init;

import android.app.Activity;
import android.content.Context;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.ISceneStatusCallback;
import com.bytedance.bdlocation.callback.LightLocationSubmitNotification;
import com.bytedance.bdlocation.callback.LocationNotification;
import com.bytedance.bdlocation.callback.LocationSubmitNotification;
import com.bytedance.bdlocation.callback.RegionUploadCallback;
import com.bytedance.bdlocation.client.BDPoint;
import com.bytedance.bdlocation.entity.gis.BdGisResult;
import com.bytedance.bdlocation.entity.region.RegionBean;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.permission.request.RequestPermissionUtils;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class BDLocationAgent {
    public static ISceneStatusCallback getSceneStatusCallback() {
        return BDLocationHelper.getInstance().getSceneStatusCallback();
    }

    public static boolean isInit() {
        return BDLocationHelper.getInstance().isInit();
    }

    public static boolean uploadRegionInfo() {
        return BDLocationHelper.getInstance().uploadRegionInfo();
    }

    public static void init(LocationInitConfig locationInitConfig) {
        BDLocationHelper.getInstance().init(locationInitConfig);
    }

    public static void removeSubmitNotification(LocationSubmitNotification locationSubmitNotification) {
        if (locationSubmitNotification == null) {
            return;
        }
        BDLocationHelper.removeSubmitNotification(locationSubmitNotification);
    }

    public static void setBaseUrl(String str) {
        BDLocationHelper.getInstance().setBaseUrl(str);
    }

    public static void uploadRegionInfoAsync(RegionUploadCallback regionUploadCallback) {
        BDLocationHelper.getInstance().uploadRegionInfoAsync(regionUploadCallback);
    }

    public static void addLightLocationSubmitNotification(LightLocationSubmitNotification lightLocationSubmitNotification) {
        if (lightLocationSubmitNotification == null) {
            return;
        }
        BDLocationHelper.getInstance();
        BDLocationHelper.addLightLocationSubmitNotification(lightLocationSubmitNotification);
    }

    public static BDPoint convertGCJ02(BDPoint bDPoint) {
        return BDLocationHelper.getInstance().convertGCJ02(bDPoint);
    }

    public static void removeLightLocationSubmitNotification(LightLocationSubmitNotification lightLocationSubmitNotification) {
        if (lightLocationSubmitNotification == null) {
            return;
        }
        BDLocationHelper.getInstance();
        BDLocationHelper.removeLightLocationSubmitNotification(lightLocationSubmitNotification);
    }

    public static RegionBean getRegion(boolean z) {
        return BDLocationHelper.getInstance().getRegion(z);
    }

    public static BDLocation getLastKnownLocation(Object obj) {
        return BDLocationHelper.getInstance().getLastKnowLocation(obj);
    }

    public static void addNotification(LocationNotification locationNotification, int i) {
        BDLocationHelper.addNotification(locationNotification, i);
    }

    public static void removeNotification(LocationNotification locationNotification, int i) {
        BDLocationHelper.removeNotification(locationNotification, i);
    }

    public static void addNotification(LocationNotification locationNotification, Object obj) {
        BDLocationHelper.addNotification(locationNotification, obj);
    }

    public static void addSubmitNotification(Object obj, LocationSubmitNotification locationSubmitNotification) {
        if (locationSubmitNotification == null) {
            return;
        }
        BDLocationHelper.addSubmitNotification(obj, locationSubmitNotification);
    }

    public static void updateSettings(Context context, JSONObject jSONObject) {
        BDLocationHelper.getInstance().updateSettings(context, jSONObject);
    }

    public static BDLocation getIPLocation(Object obj, int i) {
        return BDLocationHelper.getInstance().getIPLocation(obj, i);
    }

    public static BDLocation getLastKnownLocation(int i, boolean z) {
        return BDLocationHelper.getInstance().getLastKnowLocation(i, z);
    }

    public static RegionBean getRegion(boolean z, boolean z2) {
        return BDLocationHelper.getInstance().getRegion(z, z2);
    }

    public static void getLightLocation(Object obj, String str, boolean z) {
        BDLocationHelper.getInstance().getLightLocation(obj, str, z);
    }

    public static BDLocation getLastKnownLocation(Object obj, int i, boolean z) {
        return BDLocationHelper.getInstance().getLastKnowLocation(obj, i, z);
    }

    public static void requestLocationPermission(Activity activity, Object obj, int i, RequestPermissionUtils.OnPermissionListener onPermissionListener) {
        BDLocationHelper.getInstance().requestLocationPermission(activity, obj, i, onPermissionListener);
    }

    public static BDLocation geocode(double d, double d2, int i, boolean z) {
        return geocode(d, d2, i, z, 0);
    }

    public static BdGisResult getBdGisResult(double d, double d2, int i, Object obj) {
        return BDLocationHelper.getInstance().geocode(d, d2, i, obj);
    }

    public static BDLocation geocode(double d, double d2, int i, Object obj) {
        return geocode(d, d2, i, obj, 0);
    }

    public static BdGisResult getBdGisResult(double d, double d2, int i, boolean z) {
        return BDLocationHelper.getInstance().geocode(d, d2, i, z);
    }

    public static void doColdBootLocateDurationMonitor(boolean z, boolean z2, String str, long j, long j2) {
        LocationMonitor.doColdBootLocateDuration(z, z2, str, j, j2);
    }

    public static BDLocation geocode(double d, double d2, int i, boolean z, int i2) {
        BdGisResult bdGisResult = getBdGisResult(d, d2, i, z, i2);
        if (bdGisResult == null) {
            return null;
        }
        return LocationUtil.geoLocationResultToBDLocation(null, bdGisResult);
    }

    public static BdGisResult getBdGisResult(double d, double d2, int i, boolean z, int i2) {
        return BDLocationHelper.getInstance().geocode(d, d2, i, z, i2);
    }

    public static BDLocation geocode(double d, double d2, int i, Object obj, int i2) {
        BdGisResult bdGisResult = getBdGisResult(d, d2, i, obj, i2);
        if (bdGisResult == null) {
            return null;
        }
        return LocationUtil.geoLocationResultToBDLocation(null, bdGisResult);
    }

    public static BdGisResult getBdGisResult(double d, double d2, int i, Object obj, int i2) {
        return BDLocationHelper.getInstance().geocode(d, d2, i, obj, i2);
    }

    public static String getLightLocationInfoBeforeInit(boolean z, long j, String str, boolean z2, int i, int i2) {
        return BDLocationHelper.getInstance().getLightLocationInfoBeforeInit(z, j, str, z2, i, i2);
    }

    public static void requestLightLocationUpdateBeforeInit(Context context, boolean z, long j, boolean z2, boolean z3, long j2) {
        if (z3) {
            BDLocationHelper.getInstance().requestCellUpdateBeforeInit(context, z, j, z2, j2);
        } else {
            BDLocationHelper.getInstance().requestWifiUpdateBeforeInit(context, z, j, z2, j2);
        }
    }
}
