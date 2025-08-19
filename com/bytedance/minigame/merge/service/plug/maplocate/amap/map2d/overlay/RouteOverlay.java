package com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.overlay;

import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.CameraUpdateFactory;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.Polyline;
import com.amap.api.maps2d.model.PolylineOptions;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class RouteOverlay {
    public Bitmap busBit;
    public Bitmap driveBit;
    public Bitmap endBit;
    public Marker endMarker;
    public LatLng endPoint;
    public AMap mAMap;
    public Context mContext;
    public Bitmap startBit;
    public Marker startMarker;
    public LatLng startPoint;
    public Bitmap walkBit;
    public List<Marker> stationMarkers = new ArrayList();
    public List<Polyline> allPolyLines = new ArrayList();
    public boolean nodeIconVisible = true;

    public float getRouteWidth() {
        return 18.0f;
    }

    public BitmapDescriptor getBusBitmapDescriptor() {
        return BitmapDescriptorFactory.fromResource(R.drawable.__res_0x7f0806fa);
    }

    public int getBusColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#537edc");
    }

    public BitmapDescriptor getDriveBitmapDescriptor() {
        return BitmapDescriptorFactory.fromResource(R.drawable.__res_0x7f0806fb);
    }

    public int getDriveColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2a90d7");
    }

    public BitmapDescriptor getEndBitmapDescriptor() {
        return BitmapDescriptorFactory.fromResource(R.drawable.__res_0x7f080717);
    }

    public BitmapDescriptor getStartBitmapDescriptor() {
        return BitmapDescriptorFactory.fromResource(R.drawable.__res_0x7f080718);
    }

    public BitmapDescriptor getWalkBitmapDescriptor() {
        return BitmapDescriptorFactory.fromResource(R.drawable.__res_0x7f0806fc);
    }

    public int getWalkColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#6db74d");
    }

    private void destroyBit() {
        Bitmap bitmap = this.startBit;
        if (bitmap != null) {
            bitmap.recycle();
            this.startBit = null;
        }
        Bitmap bitmap2 = this.endBit;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.endBit = null;
        }
        Bitmap bitmap3 = this.busBit;
        if (bitmap3 != null) {
            bitmap3.recycle();
            this.busBit = null;
        }
        Bitmap bitmap4 = this.walkBit;
        if (bitmap4 != null) {
            bitmap4.recycle();
            this.walkBit = null;
        }
        Bitmap bitmap5 = this.driveBit;
        if (bitmap5 != null) {
            bitmap5.recycle();
            this.driveBit = null;
        }
    }

    public void addStartAndEndMarker() {
        AMap aMap = this.mAMap;
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.position(this.startPoint);
        Marker markerAddMarker = aMap.addMarker(markerOptions);
        this.startMarker = markerAddMarker;
        markerAddMarker.hideInfoWindow();
        this.startMarker.setVisible(false);
        AMap aMap2 = this.mAMap;
        MarkerOptions markerOptions2 = new MarkerOptions();
        markerOptions2.position(this.endPoint);
        Marker markerAddMarker2 = aMap2.addMarker(markerOptions2);
        this.endMarker = markerAddMarker2;
        markerAddMarker2.hideInfoWindow();
        this.endMarker.setVisible(false);
    }

    public LatLngBounds getLatLngBounds() {
        LatLngBounds.Builder builder = LatLngBounds.builder();
        LatLng latLng = this.startPoint;
        builder.include(new LatLng(latLng.latitude, latLng.longitude));
        LatLng latLng2 = this.endPoint;
        builder.include(new LatLng(latLng2.latitude, latLng2.longitude));
        return builder.build();
    }

    public void removeFromMap() {
        Marker marker = this.startMarker;
        if (marker != null) {
            marker.remove();
        }
        Marker marker2 = this.endMarker;
        if (marker2 != null) {
            marker2.remove();
        }
        Iterator<Marker> it = this.stationMarkers.iterator();
        while (it.hasNext()) {
            it.next().remove();
        }
        Iterator<Polyline> it2 = this.allPolyLines.iterator();
        while (it2.hasNext()) {
            it2.next().remove();
        }
        destroyBit();
    }

    public void zoomToSpan() {
        if (this.startPoint == null || this.mAMap == null) {
            return;
        }
        try {
            this.mAMap.animateCamera(CameraUpdateFactory.newLatLngBounds(getLatLngBounds(), 100));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.se.plu1.map1.am.map2.ov.rou6", "zoomToSpan", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "RouteOverlay", th.getStackTrace());
        }
    }

    public RouteOverlay(Context context) {
        this.mContext = context;
    }

    public void addPolyLine(PolylineOptions polylineOptions) {
        Polyline polylineAddPolyline;
        if (polylineOptions != null && (polylineAddPolyline = this.mAMap.addPolyline(polylineOptions)) != null) {
            this.allPolyLines.add(polylineAddPolyline);
        }
    }

    public void addStationMarker(MarkerOptions markerOptions) {
        Marker markerAddMarker;
        if (markerOptions != null && (markerAddMarker = this.mAMap.addMarker(markerOptions)) != null) {
            this.stationMarkers.add(markerAddMarker);
        }
    }

    public void setNodeIconVisibility(boolean z) {
        try {
            this.nodeIconVisible = z;
            List<Marker> list = this.stationMarkers;
            if (list != null && list.size() > 0) {
                for (int i = 0; i < this.stationMarkers.size(); i++) {
                    this.stationMarkers.get(i).setVisible(z);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.se.plu1.map1.am.map2.ov.rou6", "setNodeIconVisibility", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "RouteOverlay", th.getStackTrace());
        }
    }
}
