package com.bytedane.aweme.map.api.service;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedane.aweme.map.api.IMarker;
import com.bytedane.aweme.map.api.IPolyline;
import com.bytedane.aweme.map.api.MapViewType;
import com.bytedane.aweme.map.api.OnMapScreenShotListener;
import com.bytedane.aweme.map.api.OnRouteDrawFinishListener;
import com.bytedane.aweme.map.api.OnRouteMarkerReadyListener;
import com.bytedane.aweme.map.api.OnRoutePlannedListener;
import com.bytedane.aweme.map.api.data.AnimationStyle;
import com.bytedane.aweme.map.api.data.HeatMapConfig;
import com.bytedane.aweme.map.api.data.MapStyle;
import com.bytedane.aweme.map.api.data.MyLocationConfig;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.bytedane.aweme.map.api.data.SimpleLatLng;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* loaded from: classes49.dex */
public interface IMapStrategy {
    void addCameraChangeListener(CameraChangeListener cameraChangeListener);

    void addGCJ02MapClickListener(MapClickListener mapClickListener);

    void addHeatMap(HeatMapConfig heatMapConfig);

    void addMapClickListener(MapClickListener mapClickListener);

    void addMapTouchListener(MapTouchListener mapTouchListener);

    IMarker addMarker(Bitmap bitmap, double d, double d2, float f, float f2, boolean z, float f3, float f4, float f5);

    IMarker addMarker(Bitmap bitmap, double d, double d2, float f, MarkerClickListener markerClickListener);

    IMarker addMarker(View view, double d, double d2, float f, float f2, float f3);

    IMarker addMarker(View view, double d, double d2, float f, MarkerClickListener markerClickListener);

    void addOnMapLoadedListener(MapLoadedListener mapLoadedListener);

    IPolyline addPolyline(List<SimpleLatLng> list, int i, int i2, boolean z, float f);

    void addRouteDrawFinishListener(OnRouteDrawFinishListener onRouteDrawFinishListener);

    void attachToParentView(ViewGroup viewGroup);

    float calculateLineDistance(SimpleLatLng simpleLatLng, SimpleLatLng simpleLatLng2);

    float calculateLineDistanceWithGcj02(SimpleLatLng simpleLatLng, SimpleLatLng simpleLatLng2);

    void clear();

    void clearHeatMap();

    void configMap(MapBaseConfig mapBaseConfig);

    SimpleLatLng fromScreenLocation(Point point);

    SimpleLatLng getCenter();

    SimpleLatLng getCenterGCJ02();

    SimpleLatLng getCornerLatLng(int i);

    void getMapScreenShot(OnMapScreenShotListener onMapScreenShotListener);

    float getMaxZoomLevel();

    float getMinZoomLevel();

    Point getPointFromLatLng(SimpleLatLng simpleLatLng);

    float getScalePerPixel();

    Point getScreenLocation(double d, double d2);

    Map<String, Double> getVisibleRegion();

    float getZoom();

    @Deprecated(message = "DO NOT use it", replaceWith = @ReplaceWith(expression = "init(center, zoom, MapViewType.MapView, String?)", imports = {}))
    void init(SimpleLatLng simpleLatLng, Float f);

    @Deprecated(message = "DO NOT use it", replaceWith = @ReplaceWith(expression = "init(center, zoom, MapViewType.MapView, String?)", imports = {}))
    void init(SimpleLatLng simpleLatLng, Float f, MapViewType mapViewType);

    void init(SimpleLatLng simpleLatLng, Float f, MapViewType mapViewType, String str);

    void initWithGcj02(SimpleLatLng simpleLatLng, Float f, MapViewType mapViewType, String str);

    boolean is3DMap();

    void moveCamera(double d, double d2, float f, boolean z);

    void moveCamera(double d, double d2, long j, boolean z);

    void moveCamera(double d, double d2, boolean z);

    void moveCamera(List<SimpleLatLng> list, int i, int i2, int i3, int i4, boolean z);

    void moveCameraToBounds(double d, double d2, double d3, double d4, int i, int i2, int i3, int i4, int i5);

    void moveCameraWithGcj02(double d, double d2, boolean z);

    void onCreate(Bundle bundle);

    void onDestroy();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void removeMarker(double d, double d2);

    void removeMarker(IMarker iMarker);

    void searchRoutes(SimpleLatLng simpleLatLng, SimpleLatLng simpleLatLng2, boolean z, boolean z2, boolean z3, boolean z4, String str, OnRoutePlannedListener onRoutePlannedListener, OnRouteMarkerReadyListener onRouteMarkerReadyListener);

    void setAllGesturesEnabled(boolean z);

    void setBound(List<SimpleLatLng> list, int i, int i2, int i3, int i4, boolean z);

    void setCenterAndZoomGCJ02(double d, double d2, float f, boolean z);

    void setCenterGCJ02(double d, double d2, boolean z);

    void setCompassEnabled(boolean z);

    void setCustomMapStyle(boolean z, String str);

    void setCustomStyle(MapStyle mapStyle);

    void setGestureScaleByMapCenter(boolean z);

    void setLatLngBoundsRect(double d, double d2, double d3, double d4, int i, boolean z);

    void setLogoBottomMargin(int i);

    void setLogoLeftMargin(int i);

    void setLogoPosition(int i);

    void setMaxZoomLevel(float f);

    void setMinZoomLevel(float f);

    void setMyLocationButtonEnabled(boolean z);

    void setMyLocationConfig(MyLocationConfig myLocationConfig);

    void setRotateGesturesEnabled(boolean z);

    void setScrollGesturesEnabled(boolean z);

    void setTiltGesturesEnabled(boolean z);

    void setZoom(float f, long j, boolean z);

    void setZoom(float f, boolean z);

    void setZoomControlsEnabled(boolean z);

    void setZoomGesturesEnabled(boolean z);

    void showScale(boolean z);

    void startMarkerAnimation(IMarker iMarker, List<AnimationStyle> list);

    void switchRoute(RoutePlan routePlan, boolean z, boolean z2);

    /* loaded from: classes38.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void moveCameraWithGcj02$default(IMapStrategy iMapStrategy, double d, double d2, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = true;
                }
                iMapStrategy.moveCameraWithGcj02(d, d2, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: moveCameraWithGcj02");
        }

        public static /* synthetic */ void init$default(IMapStrategy iMapStrategy, SimpleLatLng simpleLatLng, Float f, MapViewType mapViewType, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    simpleLatLng = null;
                }
                if ((i & 2) != 0) {
                    f = null;
                }
                if ((i & 4) != 0) {
                    mapViewType = MapViewType.MapView;
                }
                if ((i & 8) != 0) {
                    str = null;
                }
                iMapStrategy.init(simpleLatLng, f, mapViewType, str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
        }

        public static /* synthetic */ void initWithGcj02$default(IMapStrategy iMapStrategy, SimpleLatLng simpleLatLng, Float f, MapViewType mapViewType, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    simpleLatLng = null;
                }
                if ((i & 2) != 0) {
                    f = null;
                }
                if ((i & 4) != 0) {
                    mapViewType = MapViewType.MapView;
                }
                if ((i & 8) != 0) {
                    str = null;
                }
                iMapStrategy.initWithGcj02(simpleLatLng, f, mapViewType, str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initWithGcj02");
        }

        public static /* synthetic */ IMarker addMarker$default(IMapStrategy iMapStrategy, View view, double d, double d2, float f, float f2, float f3, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    f = 1.0f;
                }
                if ((i & 16) != 0) {
                    f2 = 0.5f;
                }
                if ((i & 32) != 0) {
                    f3 = 1.0f;
                }
                return iMapStrategy.addMarker(view, d, d2, f, f2, f3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addMarker");
        }
    }
}
