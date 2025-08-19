package com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.overlay;

import android.content.Context;
import com.GlobalProxyLancet;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.PolylineOptions;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.DrivePath;
import com.amap.api.services.route.DriveStep;
import com.amap.api.services.route.TMC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.utils.AMapServicesUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class DrivingRouteOverlay extends RouteOverlay {
    public DrivePath drivePath;
    public boolean isColorfulline;
    public Context mContext;
    public List<LatLng> mLatLngsOfPath;
    public PolylineOptions mPolylineOptions;
    public PolylineOptions mPolylineOptionscolor;
    public float mWidth;
    public List<LatLonPoint> throughPointList;
    public List<Marker> throughPointMarkerList;
    public boolean throughPointMarkerVisible;
    public List<TMC> tmcs;

    @Override // com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.overlay.RouteOverlay
    public float getRouteWidth() {
        return this.mWidth;
    }

    private BitmapDescriptor getThroughPointBitDes() {
        return BitmapDescriptorFactory.fromResource(R.drawable.__res_0x7f0806fd);
    }

    private void showPolyline() {
        addPolyLine(this.mPolylineOptions);
    }

    private void showcolorPolyline() {
        addPolyLine(this.mPolylineOptionscolor);
    }

    private void initPolylineOptions() {
        this.mPolylineOptions = null;
        PolylineOptions polylineOptions = new PolylineOptions();
        this.mPolylineOptions = polylineOptions;
        polylineOptions.color(getDriveColor());
        polylineOptions.width(getRouteWidth());
    }

    private void addThroughPointMarker() {
        List<LatLonPoint> list = this.throughPointList;
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.throughPointList.size(); i++) {
                LatLonPoint latLonPoint = this.throughPointList.get(i);
                if (latLonPoint != null) {
                    List<Marker> list2 = this.throughPointMarkerList;
                    AMap aMap = this.mAMap;
                    MarkerOptions markerOptions = new MarkerOptions();
                    markerOptions.position(new LatLng(latLonPoint.getLatitude(), latLonPoint.getLongitude()));
                    markerOptions.visible(this.throughPointMarkerVisible);
                    markerOptions.icon(getThroughPointBitDes());
                    markerOptions.title("途经点");
                    list2.add(aMap.addMarker(markerOptions));
                }
            }
        }
    }

    @Override // com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.overlay.RouteOverlay
    public LatLngBounds getLatLngBounds() {
        LatLngBounds.Builder builder = LatLngBounds.builder();
        LatLng latLng = this.startPoint;
        builder.include(new LatLng(latLng.latitude, latLng.longitude));
        LatLng latLng2 = this.endPoint;
        builder.include(new LatLng(latLng2.latitude, latLng2.longitude));
        List<LatLonPoint> list = this.throughPointList;
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.throughPointList.size(); i++) {
                builder.include(new LatLng(this.throughPointList.get(i).getLatitude(), this.throughPointList.get(i).getLongitude()));
            }
        }
        return builder.build();
    }

    @Override // com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.overlay.RouteOverlay
    public void removeFromMap() {
        try {
            super.removeFromMap();
            List<Marker> list = this.throughPointMarkerList;
            if (list != null && list.size() > 0) {
                for (int i = 0; i < this.throughPointMarkerList.size(); i++) {
                    this.throughPointMarkerList.get(i).remove();
                }
                this.throughPointMarkerList.clear();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.se.plu1.map1.am.map2.ov.dri", "remfma", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "DrivingRouteOverlay", th.getStackTrace());
        }
    }

    public void addToMap() {
        initPolylineOptions();
        try {
            if (this.mAMap != null && this.mWidth != 0.0f && this.drivePath != null) {
                this.mLatLngsOfPath = new ArrayList();
                this.tmcs = new ArrayList();
                List<DriveStep> steps = this.drivePath.getSteps();
                this.mPolylineOptions.add(this.startPoint);
                for (DriveStep driveStep : steps) {
                    List<LatLonPoint> polyline = driveStep.getPolyline();
                    this.tmcs.addAll(driveStep.getTMCs());
                    addDrivingStationMarkers(driveStep, convertToLatLng(polyline.get(0)));
                    for (LatLonPoint latLonPoint : polyline) {
                        this.mPolylineOptions.add(convertToLatLng(latLonPoint));
                        this.mLatLngsOfPath.add(convertToLatLng(latLonPoint));
                    }
                }
                this.mPolylineOptions.add(this.endPoint);
                Marker marker = this.startMarker;
                if (marker != null) {
                    marker.remove();
                    this.startMarker = null;
                }
                Marker marker2 = this.endMarker;
                if (marker2 != null) {
                    marker2.remove();
                    this.endMarker = null;
                }
                addStartAndEndMarker();
                addThroughPointMarker();
                if (this.isColorfulline && this.tmcs.size() > 0) {
                    colorWayUpdate(this.tmcs);
                    showcolorPolyline();
                } else {
                    showPolyline();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.se.plu1.map1.am.map2.ov.dri", "atma", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "DrivingRouteOverlay", th.getStackTrace());
        }
    }

    public void setIsColorfulline(boolean z) {
        this.isColorfulline = z;
    }

    public void setRouteWidth(float f) {
        this.mWidth = f;
    }

    public LatLng convertToLatLng(LatLonPoint latLonPoint) {
        return new LatLng(latLonPoint.getLatitude(), latLonPoint.getLongitude());
    }

    private int getcolor(String str) {
        if ("畅通".equals(str)) {
            return -16711936;
        }
        if ("缓行".equals(str)) {
            return -256;
        }
        if ("拥堵".equals(str)) {
            return -65536;
        }
        if ("严重拥堵".equals(str)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#990033");
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#537edc");
    }

    public void setThroughPointIconVisibility(boolean z) {
        try {
            this.throughPointMarkerVisible = z;
            List<Marker> list = this.throughPointMarkerList;
            if (list != null && list.size() > 0) {
                for (int i = 0; i < this.throughPointMarkerList.size(); i++) {
                    this.throughPointMarkerList.get(i).setVisible(z);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.se.plu1.map1.am.map2.ov.dri", "sethrpoi1icvis1", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "DrivingRouteOverlay", th.getStackTrace());
        }
    }

    private void colorWayUpdate(List<TMC> list) {
        if (this.mAMap != null && list != null && list.size() > 0) {
            this.mPolylineOptionscolor = null;
            PolylineOptions polylineOptions = new PolylineOptions();
            this.mPolylineOptionscolor = polylineOptions;
            polylineOptions.width(getRouteWidth());
            ArrayList arrayList = new ArrayList();
            this.mPolylineOptionscolor.add(this.startPoint);
            this.mPolylineOptionscolor.add(AMapServicesUtil.convertToLatLng(list.get(0).getPolyline().get(0)));
            arrayList.add(Integer.valueOf(getDriveColor()));
            for (int i = 0; i < list.size(); i++) {
                TMC tmc = list.get(i);
                int i2 = getcolor(tmc.getStatus());
                List<LatLonPoint> polyline = tmc.getPolyline();
                for (int i3 = 1; i3 < polyline.size(); i3++) {
                    this.mPolylineOptionscolor.add(AMapServicesUtil.convertToLatLng(polyline.get(i3)));
                    arrayList.add(Integer.valueOf(i2));
                }
            }
            this.mPolylineOptionscolor.add(this.endPoint);
            arrayList.add(Integer.valueOf(getDriveColor()));
            this.mPolylineOptionscolor.color(getDriveColor());
        }
    }

    public static int calculateDistance(LatLng latLng, LatLng latLng2) {
        return calculateDistance(latLng.longitude, latLng.latitude, latLng2.longitude, latLng2.latitude);
    }

    private void addDrivingStationMarkers(DriveStep driveStep, LatLng latLng) {
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.position(latLng);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("方向:");
        sb.append(driveStep.getAction());
        sb.append("\n道路:");
        sb.append(driveStep.getRoad());
        markerOptions.title(StringBuilderCache.release(sb));
        markerOptions.snippet(driveStep.getInstruction());
        markerOptions.visible(this.nodeIconVisible);
        markerOptions.anchor(0.5f, 0.5f);
        markerOptions.icon(getDriveBitmapDescriptor());
        addStationMarker(markerOptions);
    }

    public static LatLng getPointForDis(LatLng latLng, LatLng latLng2, double d) {
        double dCalculateDistance = d / calculateDistance(latLng, latLng2);
        double d2 = latLng2.latitude;
        double d3 = latLng.latitude;
        double d4 = ((d2 - d3) * dCalculateDistance) + d3;
        double d5 = latLng2.longitude;
        double d6 = latLng.longitude;
        return new LatLng(d4, ((d5 - d6) * dCalculateDistance) + d6);
    }

    public static int calculateDistance(double d, double d2, double d3, double d4) {
        double d5 = d * 0.01745329251994329d;
        double d6 = d2 * 0.01745329251994329d;
        double d7 = d3 * 0.01745329251994329d;
        double d8 = d4 * 0.01745329251994329d;
        double dSin = Math.sin(d5);
        double dSin2 = Math.sin(d6);
        double dCos = Math.cos(d5);
        double dCos2 = Math.cos(d6);
        double dSin3 = Math.sin(d7);
        double dSin4 = Math.sin(d8);
        double dCos3 = Math.cos(d7);
        double dCos4 = Math.cos(d8);
        double d9 = (dCos * dCos2) - (dCos3 * dCos4);
        double d10 = (dCos2 * dSin) - (dCos4 * dSin3);
        double d11 = dSin2 - dSin4;
        return (int) (Math.asin(Math.sqrt(((d9 * d9) + (d10 * d10)) + (d11 * d11)) / 2.0d) * 1.27420015798544E7d);
    }

    public DrivingRouteOverlay(Context context, AMap aMap, DrivePath drivePath, LatLonPoint latLonPoint, LatLonPoint latLonPoint2, List<LatLonPoint> list) {
        super(context);
        this.throughPointMarkerList = new ArrayList();
        this.throughPointMarkerVisible = true;
        this.isColorfulline = true;
        this.mWidth = 25.0f;
        this.mContext = context;
        this.mAMap = aMap;
        this.drivePath = drivePath;
        this.startPoint = AMapServicesUtil.convertToLatLng(latLonPoint);
        this.endPoint = AMapServicesUtil.convertToLatLng(latLonPoint2);
        this.throughPointList = list;
    }
}
