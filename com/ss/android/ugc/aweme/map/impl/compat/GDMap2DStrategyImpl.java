package com.ss.android.ugc.aweme.map.impl.compat;

import X.C160I;
import X.C1A1E;
import X.C21758819yx;
import Y.ACallableS138S0200000_45;
import Y.AContinuationS687S0100000_42;
import Y.AContinuationS689S0100000_45;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.location.Location;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.AMapOptions;
import com.amap.api.maps2d.AMapUtils;
import com.amap.api.maps2d.CameraUpdate;
import com.amap.api.maps2d.CameraUpdateFactory;
import com.amap.api.maps2d.MapView;
import com.amap.api.maps2d.MapsInitializer;
import com.amap.api.maps2d.Projection;
import com.amap.api.maps2d.UiSettings;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.maps2d.model.Polyline;
import com.amap.api.maps2d.model.PolylineOptions;
import com.amap.api.maps2d.model.VisibleRegion;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.route.BusPath;
import com.amap.api.services.route.DrivePath;
import com.amap.api.services.route.RidePath;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.WalkPath;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.aha.util.Coordinate;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import com.bytedane.aweme.map.api.data.MyLocationChangeListener;
import com.bytedane.aweme.map.api.data.MyLocationConfig;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.bytedane.aweme.map.api.data.SimpleLatLng;
import com.bytedane.aweme.map.api.mob.MapMobData;
import com.bytedane.aweme.map.api.mob.MapMobUtil;
import com.bytedane.aweme.map.api.service.CameraChangeListener;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.bytedane.aweme.map.api.service.MapBaseConfig;
import com.bytedane.aweme.map.api.service.MapClickListener;
import com.bytedane.aweme.map.api.service.MapLoadedListener;
import com.bytedane.aweme.map.api.service.MapTouchListener;
import com.bytedane.aweme.map.api.service.MarkerClickListener;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS570S0200000_45;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes41.dex */
public final class GDMap2DStrategyImpl implements IMapStrategy, AMap.OnCameraChangeListener, AMap.OnMapClickListener, AMap.OnMarkerClickListener, AMap.OnMapLoadedListener, AMap.OnMapTouchListener {
    public LatLonPoint A;
    public final Context a;
    public AMap b;
    public MapView c;
    public final List<CameraChangeListener> d;
    public final List<MapTouchListener> e;
    public final List<MapClickListener> f;
    public final List<MapClickListener> g;
    public final List<C1A1E> h;
    public final List<MapLoadedListener> i;
    public double j;
    public double k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public double f11174m;
    public double n;
    public float o;
    public Float p;
    public Float q;
    public final LatLng r;
    public DrivePath s;

    /* renamed from: t, reason: collision with root package name */
    public WalkPath f11175t;
    public RidePath u;
    public BusPath v;
    public OnRoutePlannedListener w;
    public OnRouteDrawFinishListener x;
    public C21758819yx y;
    public LatLonPoint z;

    public static void LIZ(MapView mapView, Bundle bundle) {
        if (HeliosOptimize.shouldSkip(200104, mapView)) {
            mapView.onCreate(bundle);
            return;
        }
        Object[] objArr = {bundle};
        if (HeliosOptimize.shouldSkip(200104, mapView, objArr)) {
            mapView.onCreate(bundle);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/os/Bundle;)V");
        extraInfo.setHashTokenValue(-478215386);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200104, "com/amap/api/maps2d/MapView", "onCreate", mapView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        mapView.onCreate(bundle);
    }

    public static void LIZIZ(MapView mapView) {
        if (HeliosOptimize.shouldSkip(200104, mapView)) {
            mapView.onCreate(null);
            return;
        }
        Object[] objArr = {null};
        if (HeliosOptimize.shouldSkip(200104, mapView, objArr)) {
            mapView.onCreate(null);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/os/Bundle;)V");
        extraInfo.setHashTokenValue(-559037681);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200104, "com/amap/api/maps2d/MapView", "onCreate", mapView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        mapView.onCreate(null);
    }

    public static void LIZJ(MapView mapView) {
        if (HeliosOptimize.shouldSkip(200105, mapView)) {
            mapView.onDestroy();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(200105, mapView, objArr)) {
            mapView.onDestroy();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-675748676);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200105, "com/amap/api/maps2d/MapView", "onDestroy", mapView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        mapView.onDestroy();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addHeatMap(HeatMapConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void clearHeatMap() {
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final boolean is3DMap() {
        return false;
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setCustomMapStyle(boolean z, String styleDataId) {
        Intrinsics.checkNotNullParameter(styleDataId, "styleDataId");
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setCustomStyle(MapStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setGestureScaleByMapCenter(boolean z) {
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setLogoBottomMargin(int i) {
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setLogoLeftMargin(int i) {
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setRotateGesturesEnabled(boolean z) {
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setTiltGesturesEnabled(boolean z) {
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void startMarkerAnimation(IMarker marker, List<AnimationStyle> animationParams) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(animationParams, "animationParams");
    }

    @Override // com.amap.api.maps2d.AMap.OnMapLoadedListener
    public final void onMapLoaded() {
        Iterator<MapLoadedListener> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().onMapLoaded();
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void clear() {
        Object objCreateFailure;
        try {
            AMap aMap = this.b;
            if (aMap != null) {
                aMap.clear();
            }
            ((ArrayList) this.h).clear();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "cle", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "clear");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final float getMaxZoomLevel() {
        AMap aMap;
        float fFloatValue = 20.0f;
        try {
            Float fValueOf = this.q;
            if (fValueOf == null && ((aMap = this.b) == null || (fValueOf = Float.valueOf(aMap.getMaxZoomLevel())) == null)) {
                return 20.0f;
            }
            fFloatValue = fValueOf.floatValue();
            return fFloatValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "gmaxzolev", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "getMaxZoomLevel");
            }
            return fFloatValue;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final float getMinZoomLevel() {
        AMap aMap;
        float fFloatValue = 1.0f;
        try {
            Float fValueOf = this.p;
            if (fValueOf == null && ((aMap = this.b) == null || (fValueOf = Float.valueOf(aMap.getMinZoomLevel())) == null)) {
                return 1.0f;
            }
            fFloatValue = fValueOf.floatValue();
            return fFloatValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "gminzolev", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "getMinZoomLevel");
            }
            return fFloatValue;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final float getScalePerPixel() {
        float scalePerPixel = 0.0f;
        try {
            AMap aMap = this.b;
            if (aMap == null) {
                return 0.0f;
            }
            scalePerPixel = aMap.getScalePerPixel();
            return scalePerPixel;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "gsca1per12pix", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "getScalePerPixel");
            }
            return scalePerPixel;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final float getZoom() {
        CameraPosition cameraPosition;
        float f = -1.0f;
        try {
            AMap aMap = this.b;
            if (aMap == null || (cameraPosition = aMap.getCameraPosition()) == null) {
                return -1.0f;
            }
            f = cameraPosition.zoom;
            return f;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "gzo", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "getZoom");
            }
            return f;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void onDestroy() {
        Object objCreateFailure;
        try {
            MapView mapView = this.c;
            if (mapView != null) {
                LIZJ(mapView);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "onDestroy");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void onPause() {
        Object objCreateFailure;
        try {
            MapView mapView = this.c;
            if (mapView != null) {
                mapView.onPause();
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "opau", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "onPause");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void onResume() {
        Object objCreateFailure;
        try {
            MapView mapView = this.c;
            if (mapView != null) {
                mapView.onResume();
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "ores3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "onResume");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final SimpleLatLng getCenter() {
        double d;
        double d2;
        CameraPosition cameraPosition;
        LatLng latLng;
        CameraPosition cameraPosition2;
        LatLng latLng2;
        try {
            AMap aMap = this.b;
            if (aMap != null && (cameraPosition2 = aMap.getCameraPosition()) != null && (latLng2 = cameraPosition2.target) != null) {
                d = latLng2.latitude;
            } else {
                d = -1.0d;
            }
            AMap aMap2 = this.b;
            if (aMap2 != null && (cameraPosition = aMap2.getCameraPosition()) != null && (latLng = cameraPosition.target) != null) {
                d2 = latLng.longitude;
            } else {
                d2 = -1.0d;
            }
            return LJI(new SimpleLatLng(d, d2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "gce", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "getCenter");
            }
            return LJI(new SimpleLatLng(-1.0d, -1.0d));
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final SimpleLatLng getCenterGCJ02() {
        double d;
        double d2;
        CameraPosition cameraPosition;
        LatLng latLng;
        CameraPosition cameraPosition2;
        LatLng latLng2;
        try {
            AMap aMap = this.b;
            if (aMap != null && (cameraPosition2 = aMap.getCameraPosition()) != null && (latLng2 = cameraPosition2.target) != null) {
                d = latLng2.latitude;
            } else {
                d = -1.0d;
            }
            AMap aMap2 = this.b;
            if (aMap2 != null && (cameraPosition = aMap2.getCameraPosition()) != null && (latLng = cameraPosition.target) != null) {
                d2 = latLng.longitude;
            } else {
                d2 = -1.0d;
            }
            return new SimpleLatLng(d, d2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "gcegcj0", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "getCenterGCJ02_2");
            }
            return new SimpleLatLng(-1.0d, -1.0d);
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final Map<String, Double> getVisibleRegion() {
        Object objCreateFailure;
        VisibleRegion visibleRegion;
        LatLng latLng;
        LatLng latLng2;
        LatLng latLng3;
        LatLng latLng4;
        LatLng latLng5;
        LatLng latLng6;
        LatLng latLng7;
        Projection projection;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            AMap aMap = this.b;
            LatLng latLng8 = null;
            if (aMap != null && (projection = aMap.getProjection()) != null) {
                visibleRegion = projection.getVisibleRegion();
            } else {
                visibleRegion = null;
            }
            if (visibleRegion != null) {
                latLng = visibleRegion.farLeft;
            } else {
                latLng = null;
            }
            Intrinsics.checkNotNull(latLng);
            linkedHashMap.put("far_left_lat", Double.valueOf(latLng.latitude));
            if (visibleRegion != null) {
                latLng2 = visibleRegion.farLeft;
            } else {
                latLng2 = null;
            }
            Intrinsics.checkNotNull(latLng2);
            linkedHashMap.put("far_left_lng", Double.valueOf(latLng2.longitude));
            if (visibleRegion != null) {
                latLng3 = visibleRegion.farRight;
            } else {
                latLng3 = null;
            }
            Intrinsics.checkNotNull(latLng3);
            linkedHashMap.put("far_right_lat", Double.valueOf(latLng3.latitude));
            if (visibleRegion != null) {
                latLng4 = visibleRegion.farRight;
            } else {
                latLng4 = null;
            }
            Intrinsics.checkNotNull(latLng4);
            linkedHashMap.put("far_right_lng", Double.valueOf(latLng4.longitude));
            if (visibleRegion != null) {
                latLng5 = visibleRegion.nearLeft;
            } else {
                latLng5 = null;
            }
            Intrinsics.checkNotNull(latLng5);
            linkedHashMap.put("near_left_lat", Double.valueOf(latLng5.latitude));
            if (visibleRegion != null) {
                latLng6 = visibleRegion.nearLeft;
            } else {
                latLng6 = null;
            }
            Intrinsics.checkNotNull(latLng6);
            linkedHashMap.put("near_left_lng", Double.valueOf(latLng6.longitude));
            if (visibleRegion != null) {
                latLng7 = visibleRegion.nearRight;
            } else {
                latLng7 = null;
            }
            Intrinsics.checkNotNull(latLng7);
            linkedHashMap.put("near_right_lat", Double.valueOf(latLng7.latitude));
            if (visibleRegion != null) {
                latLng8 = visibleRegion.nearRight;
            }
            Intrinsics.checkNotNull(latLng8);
            linkedHashMap.put("near_right_lng", Double.valueOf(latLng8.longitude));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "gvisreg1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "getVisibleRegion");
        }
        return linkedHashMap;
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addRouteDrawFinishListener(OnRouteDrawFinishListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.x = listener;
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setMaxZoomLevel(float f) {
        this.q = Float.valueOf(f);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setMinZoomLevel(float f) {
        this.p = Float.valueOf(f);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addCameraChangeListener(CameraChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.d).add(listener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addGCJ02MapClickListener(MapClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.g).add(listener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addMapClickListener(MapClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.f).add(listener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addMapTouchListener(MapTouchListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.e).add(listener);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void addOnMapLoadedListener(MapLoadedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.i).add(listener);
    }

    public static SimpleLatLng LJ(SimpleLatLng simpleLatLng) {
        double[] dArrWgs84ToGcj02 = Coordinate.INSTANCE.wgs84ToGcj02(simpleLatLng.lng, simpleLatLng.lat);
        return new SimpleLatLng(dArrWgs84ToGcj02[1], dArrWgs84ToGcj02[0]);
    }

    public final SimpleLatLng LJI(SimpleLatLng simpleLatLng) {
        double[] dArrGcj02ToWGS84 = Coordinate.INSTANCE.gcj02ToWGS84(simpleLatLng.lng, simpleLatLng.lat);
        return new SimpleLatLng(dArrGcj02ToWGS84[1], dArrGcj02ToWGS84[0]);
    }

    @Override // com.amap.api.maps2d.AMap.OnMapTouchListener
    public final void onTouch(MotionEvent motionEvent) {
        Iterator<MapTouchListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onTouch(motionEvent);
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void removeMarker(IMarker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        TypeIntrinsics.asMutableCollection(this.h).remove(marker);
        marker.destroy();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void getMapScreenShot(final OnMapScreenShotListener listener) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            AMap aMap = this.b;
            if (aMap != null) {
                aMap.getMapScreenShot(new AMap.OnMapScreenShotListener() { // from class: X.1A1O
                    @Override // com.amap.api.maps2d.AMap.OnMapScreenShotListener
                    public final void onMapScreenShot(Bitmap bitmap) {
                        if (bitmap != null) {
                            listener.onMapScreenShot(bitmap);
                        }
                    }
                });
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "gmascrsho6", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "getMapScreenShot");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void onCreate(Bundle bundle) {
        Object objCreateFailure;
        try {
            MapView mapView = this.c;
            if (mapView != null) {
                LIZ(mapView, bundle);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "onCreate");
        }
    }

    @Override // com.amap.api.maps2d.AMap.OnMarkerClickListener
    public final boolean onMarkerClick(Marker marker) {
        for (C1A1E c1a1e : this.h) {
            if (Intrinsics.areEqual(c1a1e.LIZ, marker)) {
                MarkerClickListener markerClickListener = c1a1e.LIZJ;
                if (markerClickListener != null) {
                    markerClickListener.onMarkerClick(c1a1e);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void onSaveInstanceState(Bundle bundle) {
        Object objCreateFailure;
        try {
            MapView mapView = this.c;
            if (mapView != null) {
                mapView.onSaveInstanceState(bundle);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "osains1sta1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "onSaveInstanceState");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setAllGesturesEnabled(boolean z) {
        Object objCreateFailure;
        UiSettings uiSettings;
        try {
            AMap aMap = this.b;
            if (aMap != null && (uiSettings = aMap.getUiSettings()) != null) {
                uiSettings.setAllGesturesEnabled(z);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "sealges1ena2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setAllGesturesEnabled");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setCompassEnabled(boolean z) {
        Object objCreateFailure;
        UiSettings uiSettings;
        try {
            AMap aMap = this.b;
            if (aMap != null && (uiSettings = aMap.getUiSettings()) != null) {
                uiSettings.setCompassEnabled(z);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "secom35ena2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setCompassEnabled");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setMyLocationButtonEnabled(boolean z) {
        Object objCreateFailure;
        UiSettings uiSettings;
        try {
            AMap aMap = this.b;
            if (aMap != null && (uiSettings = aMap.getUiSettings()) != null) {
                uiSettings.setMyLocationButtonEnabled(z);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "semyloc1butena2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setMyLocationButtonEnabled");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setScrollGesturesEnabled(boolean z) {
        Object objCreateFailure;
        UiSettings uiSettings;
        try {
            AMap aMap = this.b;
            if (aMap != null && (uiSettings = aMap.getUiSettings()) != null) {
                uiSettings.setScrollGesturesEnabled(z);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "sescr1ges1ena2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setScrollGesturesEnabled");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setZoomControlsEnabled(boolean z) {
        Object objCreateFailure;
        UiSettings uiSettings;
        try {
            AMap aMap = this.b;
            if (aMap != null && (uiSettings = aMap.getUiSettings()) != null) {
                uiSettings.setZoomControlsEnabled(z);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "sezocon48ena2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setZoomControlsEnabled");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setZoomGesturesEnabled(boolean z) {
        Object objCreateFailure;
        UiSettings uiSettings;
        try {
            AMap aMap = this.b;
            if (aMap != null && (uiSettings = aMap.getUiSettings()) != null) {
                uiSettings.setZoomGesturesEnabled(z);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "sezoges1ena2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setZoomGesturesEnabled");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void showScale(boolean z) {
        Object objCreateFailure;
        UiSettings uiSettings;
        try {
            AMap aMap = this.b;
            if (aMap != null && (uiSettings = aMap.getUiSettings()) != null) {
                uiSettings.setScaleControlsEnabled(z);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "ssca1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "showScale");
        }
    }

    public GDMap2DStrategyImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = -1.0d;
        this.k = -1.0d;
        this.l = -1.0f;
        this.f11174m = -1.0d;
        this.n = -1.0d;
        this.o = -1.0f;
        this.r = new LatLng(33.620214d, 105.396936d);
        new ArrayList();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void attachToParentView(ViewGroup parent) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            MapView mapView = this.c;
            if (mapView != null) {
                LIZIZ(mapView);
            }
            parent.addView(this.c, 0, new ViewGroup.LayoutParams(-1, -1));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "atttpar4v", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "attachToParentView");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void configMap(MapBaseConfig config) {
        Object objCreateFailure;
        int i;
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            ServiceSettings.updatePrivacyShow(config.getContext(), config.isContains(), config.isShow());
            ServiceSettings.updatePrivacyAgree(config.getContext(), config.isAgree());
            int i2 = 1;
            if (config.isMapUseHttp()) {
                i = 1;
            } else {
                i = 2;
            }
            MapsInitializer.setProtocol(i);
            ServiceSettings serviceSettings = ServiceSettings.getInstance();
            if (serviceSettings != null) {
                if (!config.isServiceUseHttp()) {
                    i2 = 2;
                }
                serviceSettings.setProtocol(i2);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "conma", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "configMap");
        }
        CrashlyticsWrapper.log("GDMap2DStrategyImpl", "config 2D Map " + config);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final SimpleLatLng fromScreenLocation(Point point) {
        LatLng latLngFromScreenLocation;
        Projection projection;
        Intrinsics.checkNotNullParameter(point, "point");
        try {
            AMap aMap = this.b;
            if (aMap != null && (projection = aMap.getProjection()) != null) {
                latLngFromScreenLocation = projection.fromScreenLocation(point);
            } else {
                latLngFromScreenLocation = null;
            }
            Intrinsics.checkNotNull(latLngFromScreenLocation);
            return new SimpleLatLng(latLngFromScreenLocation.latitude, latLngFromScreenLocation.longitude);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "fscrloc1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "fromScreenLocation");
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedane.aweme.map.api.data.SimpleLatLng getCornerLatLng(int r7) {
        /*
            r6 = this;
            r5 = 0
            r3 = 0
            if (r7 == 0) goto L10
            r0 = 1
            if (r7 == r0) goto L10
            com.amap.api.maps2d.MapView r0 = r6.c     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L10
            int r2 = r0.getWidth()     // Catch: java.lang.Throwable -> L42
            goto L13
        L10:
            r2 = 0
            if (r7 == 0) goto L1e
        L13:
            r0 = 2
            if (r7 == r0) goto L1e
            com.amap.api.maps2d.MapView r0 = r6.c     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L1e
            int r3 = r0.getHeight()     // Catch: java.lang.Throwable -> L42
        L1e:
            com.amap.api.maps2d.AMap r0 = r6.b     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L41
            com.amap.api.maps2d.Projection r1 = r0.getProjection()     // Catch: java.lang.Throwable -> L42
            if (r1 == 0) goto L41
            android.graphics.Point r0 = new android.graphics.Point     // Catch: java.lang.Throwable -> L42
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L42
            com.amap.api.maps2d.model.LatLng r0 = r1.fromScreenLocation(r0)     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L41
            com.bytedane.aweme.map.api.data.SimpleLatLng r4 = new com.bytedane.aweme.map.api.data.SimpleLatLng     // Catch: java.lang.Throwable -> L42
            double r2 = r0.latitude     // Catch: java.lang.Throwable -> L42
            double r0 = r0.longitude     // Catch: java.lang.Throwable -> L42
            r4.<init>(r2, r0)     // Catch: java.lang.Throwable -> L42
            com.bytedane.aweme.map.api.data.SimpleLatLng r0 = r6.LJI(r4)     // Catch: java.lang.Throwable -> L42
            return r0
        L41:
            return r5
        L42:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.map.im.com10.gd"
            java.lang.String r0 = "gcor3lat1ln"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L66
            com.bytedane.aweme.map.api.mob.MapMobUtil r2 = com.bytedane.aweme.map.api.mob.MapMobUtil.INSTANCE
            java.lang.String r1 = r0.getMessage()
            java.lang.String r0 = "getCornerLatLng"
            r2.mob2DFail(r1, r0)
        L66:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.map.impl.compat.GDMap2DStrategyImpl.getCornerLatLng(int):com.bytedane.aweme.map.api.data.SimpleLatLng");
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final Point getPointFromLatLng(SimpleLatLng point) {
        Projection projection;
        Intrinsics.checkNotNullParameter(point, "point");
        Point screenLocation = null;
        try {
            SimpleLatLng simpleLatLngLJ = LJ(point);
            AMap aMap = this.b;
            if (aMap == null || (projection = aMap.getProjection()) == null) {
                return null;
            }
            screenLocation = projection.toScreenLocation(new LatLng(simpleLatLngLJ.lat, simpleLatLngLJ.lng));
            return screenLocation;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "gpoi1flat1ln", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "getPointFromLatLng");
            }
            return screenLocation;
        }
    }

    @Override // com.amap.api.maps2d.AMap.OnCameraChangeListener
    public final void onCameraChangeFinish(CameraPosition cameraPosition) {
        if (cameraPosition != null && cameraPosition.target != null) {
            for (CameraChangeListener cameraChangeListener : this.d) {
                float f = cameraPosition.zoom;
                if (f != this.l) {
                    cameraChangeListener.onZoomFinish(f);
                }
                LatLng latLng = cameraPosition.target;
                double d = latLng.latitude;
                if (d != this.j || latLng.longitude != this.k) {
                    cameraChangeListener.onMoveFinish(LJI(new SimpleLatLng(d, latLng.longitude)));
                }
            }
            LatLng latLng2 = cameraPosition.target;
            this.j = latLng2.latitude;
            this.k = latLng2.longitude;
            this.l = cameraPosition.zoom;
        }
    }

    @Override // com.amap.api.maps2d.AMap.OnMapClickListener
    public final void onMapClick(LatLng latLng) {
        if (latLng == null) {
            return;
        }
        Iterator<MapClickListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onMapClick(LJI(new SimpleLatLng(latLng.latitude, latLng.longitude)));
        }
        Iterator<MapClickListener> it2 = this.g.iterator();
        while (it2.hasNext()) {
            it2.next().onMapClick(new SimpleLatLng(latLng.latitude, latLng.longitude));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0014 A[PHI: r0
      0x0014: PHI (r0v8 int) = (r0v7 int), (r0v9 int) binds: [B:9:0x000e, B:11:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setLogoPosition(int r6) {
        /*
            r5 = this;
            com.amap.api.maps2d.AMap r0 = r5.b     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L18
            com.amap.api.maps2d.UiSettings r2 = r0.getUiSettings()     // Catch: java.lang.Throwable -> L1e
            if (r2 == 0) goto L18
            r1 = 0
            if (r6 == 0) goto L15
            r0 = 1
            if (r6 == r0) goto L14
            r0 = 2
            if (r6 == r0) goto L14
            goto L15
        L14:
            r1 = r0
        L15:
            r2.setLogoPosition(r1)     // Catch: java.lang.Throwable -> L1e
        L18:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1e
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L1e
            goto L31
        L1e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.map.im.com10.gd"
            java.lang.String r0 = "selog13pos"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L31:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L42
            com.bytedane.aweme.map.api.mob.MapMobUtil r2 = com.bytedane.aweme.map.api.mob.MapMobUtil.INSTANCE
            java.lang.String r1 = r0.getMessage()
            java.lang.String r0 = "setLogoPosition"
            r2.mob2DFail(r1, r0)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.map.impl.compat.GDMap2DStrategyImpl.setLogoPosition(int):void");
    }

    @Override // com.amap.api.maps2d.AMap.OnCameraChangeListener
    public final void onCameraChange(CameraPosition cameraPosition) {
        SimpleLatLng simpleLatLngLJI;
        if (cameraPosition != null && cameraPosition.target != null) {
            if (cameraPosition.zoom > getMaxZoomLevel()) {
                setZoom(getMaxZoomLevel(), false);
                return;
            }
            if (cameraPosition.zoom < getMinZoomLevel()) {
                setZoom(getMinZoomLevel(), false);
                return;
            }
            for (CameraChangeListener cameraChangeListener : this.d) {
                LatLng latLng = cameraPosition.target;
                if (latLng.latitude != this.f11174m || latLng.longitude != this.n) {
                    if (cameraChangeListener.getWithGcj02()) {
                        LatLng latLng2 = cameraPosition.target;
                        simpleLatLngLJI = new SimpleLatLng(latLng2.latitude, latLng2.longitude);
                    } else {
                        LatLng latLng3 = cameraPosition.target;
                        simpleLatLngLJI = LJI(new SimpleLatLng(latLng3.latitude, latLng3.longitude));
                    }
                    cameraChangeListener.onMove(simpleLatLngLJI);
                    this.j = -1.0d;
                    this.k = -1.0d;
                }
                float f = cameraPosition.zoom;
                if (f != this.o) {
                    cameraChangeListener.onZoom(f);
                    this.l = -1.0f;
                }
            }
            LatLng latLng4 = cameraPosition.target;
            this.f11174m = latLng4.latitude;
            this.n = latLng4.longitude;
            this.o = cameraPosition.zoom;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setMyLocationConfig(final MyLocationConfig config) {
        Object objCreateFailure;
        int i;
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            MyLocationStyle myLocationStyle = new MyLocationStyle();
            myLocationStyle.interval(config.getInterval());
            myLocationStyle.strokeColor(config.getStrokeColor());
            myLocationStyle.radiusFillColor(config.getRadiusFillColor());
            myLocationStyle.strokeWidth(config.getStrokeWidth());
            if (config.getIconBitmap() != null) {
                myLocationStyle.myLocationIcon(BitmapDescriptorFactory.fromBitmap(config.getIconBitmap()));
            }
            Pair<Float, Float> anchor = config.getAnchor();
            myLocationStyle.anchor(anchor.getFirst().floatValue(), anchor.getSecond().floatValue());
            AMap aMap = this.b;
            if (aMap != null) {
                aMap.setOnMyLocationChangeListener(new AMap.OnMyLocationChangeListener() { // from class: X.16K8
                    @Override // com.amap.api.maps2d.AMap.OnMyLocationChangeListener
                    public final void onMyLocationChange(Location location) {
                        SimpleLatLng simpleLatLngLJI;
                        if (config.getWithGcj02()) {
                            simpleLatLngLJI = new SimpleLatLng(location.getLatitude(), location.getLongitude());
                        } else {
                            simpleLatLngLJI = this.LJI(new SimpleLatLng(location.getLatitude(), location.getLongitude()));
                        }
                        MyLocationChangeListener onMyLocationChangeListener = config.getOnMyLocationChangeListener();
                        if (onMyLocationChangeListener != null) {
                            onMyLocationChangeListener.onMyLocationChange(simpleLatLngLJI);
                        }
                    }
                });
            }
            int type = config.getType();
            if (type != 0) {
                i = 1;
                if (type != 1) {
                    i = 2;
                    if (type != 2) {
                        i = 6;
                    }
                }
            } else {
                i = 0;
            }
            myLocationStyle.myLocationType(i);
            myLocationStyle.showMyLocation(config.getShow());
            AMap aMap2 = this.b;
            if (aMap2 != null) {
                aMap2.setMyLocationEnabled(config.getEnable());
            }
            AMap aMap3 = this.b;
            if (aMap3 != null) {
                aMap3.setMyLocationStyle(myLocationStyle);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "semyloc1con", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setMyLocationConfig");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void init(SimpleLatLng simpleLatLng, Float f) {
        init(simpleLatLng, f, MapViewType.MapView);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final float calculateLineDistance(SimpleLatLng latLng1, SimpleLatLng latLng2) {
        Intrinsics.checkNotNullParameter(latLng1, "latLng1");
        Intrinsics.checkNotNullParameter(latLng2, "latLng2");
        return calculateLineDistanceWithGcj02(LJ(latLng1), LJ(latLng2));
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final Point getScreenLocation(double d, double d2) {
        Projection projection;
        Point screenLocation = null;
        try {
            AMap aMap = this.b;
            if (aMap == null || (projection = aMap.getProjection()) == null) {
                return null;
            }
            screenLocation = projection.toScreenLocation(new LatLng(d, d2));
            return screenLocation;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "gscrloc1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "getScreenLocation");
            }
            return screenLocation;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void removeMarker(double d, double d2) {
        SimpleLatLng simpleLatLngLJ = LJ(new SimpleLatLng(d, d2));
        Iterator it = ((ArrayList) this.h).iterator();
        while (it.hasNext()) {
            C1A1E c1a1e = (C1A1E) it.next();
            if (c1a1e.getLat() == simpleLatLngLJ.lat && c1a1e.getLng() == simpleLatLngLJ.lng) {
                c1a1e.destroy();
                it.remove();
            }
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final float calculateLineDistanceWithGcj02(SimpleLatLng latLng1, SimpleLatLng latLng2) {
        Intrinsics.checkNotNullParameter(latLng1, "latLng1");
        Intrinsics.checkNotNullParameter(latLng2, "latLng2");
        try {
            return AMapUtils.calculateLineDistance(new LatLng(latLng1.lat, latLng1.lng), new LatLng(latLng2.lat, latLng2.lng));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "cal2lin1dis5wgcj", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "calculateLineDistance");
                return 0.0f;
            }
            return 0.0f;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setZoom(float f, boolean z) {
        Object objCreateFailure;
        try {
            CameraUpdate cameraUpdateZoomTo = CameraUpdateFactory.zoomTo(f);
            objCreateFailure = null;
            if (z) {
                AMap aMap = this.b;
                if (aMap != null) {
                    aMap.animateCamera(cameraUpdateZoomTo);
                    objCreateFailure = Unit.INSTANCE;
                }
            } else {
                AMap aMap2 = this.b;
                if (aMap2 != null) {
                    aMap2.moveCamera(cameraUpdateZoomTo);
                    objCreateFailure = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "sezo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setZoom_1");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.19yv, X.19yx] */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.19yu, X.19yx] */
    /* JADX WARN: Type inference failed for: r1v17, types: [X.19ys, X.19yx] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.19yt, X.19yx] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedane.aweme.map.api.data.RoutePlan r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.map.impl.compat.GDMap2DStrategyImpl.LIZLLL(com.bytedane.aweme.map.api.data.RoutePlan, boolean):void");
    }

    public final void LJFF(SimpleLatLng simpleLatLng, Float f) {
        Object obj;
        LatLng latLng;
        float fFloatValue;
        float fFloatValue2;
        AMap aMap;
        try {
            AMapOptions aMapOptions = new AMapOptions();
            if (simpleLatLng != null) {
                latLng = new LatLng(simpleLatLng.lat, simpleLatLng.lng);
            } else {
                latLng = this.r;
            }
            float fFloatValue3 = 16.0f;
            if (f == null) {
                fFloatValue = 16.0f;
            } else {
                fFloatValue = f.floatValue();
            }
            CameraPosition cameraPositionFromLatLngZoom = CameraPosition.fromLatLngZoom(latLng, fFloatValue);
            if (f != null) {
                fFloatValue2 = f.floatValue();
            } else {
                fFloatValue2 = 16.0f;
            }
            this.l = fFloatValue2;
            if (f != null) {
                fFloatValue3 = f.floatValue();
            }
            this.o = fFloatValue3;
            aMapOptions.camera(cameraPositionFromLatLngZoom);
            aMapOptions.zoomControlsEnabled(false);
            MapView mapView = new MapView(this.a, aMapOptions);
            this.c = mapView;
            this.b = mapView.getMap();
            AMap aMap2 = this.b;
            if (aMap2 != null) {
                aMap2.setOnMapLoadedListener(this);
                aMap2.setOnMapTouchListener(this);
                aMap2.setOnCameraChangeListener(this);
                aMap2.setOnMapClickListener(this);
                aMap2.setOnMarkerClickListener(this);
                aMap = aMap2;
            } else {
                aMap = null;
            }
            Result.m1866constructorimpl(aMap);
            obj = aMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "inma", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "initMap");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void init(SimpleLatLng simpleLatLng, Float f, MapViewType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        init(simpleLatLng, f, type, "default");
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void moveCamera(double d, double d2, boolean z) {
        SimpleLatLng simpleLatLngLJ = LJ(new SimpleLatLng(d, d2));
        moveCameraWithGcj02(simpleLatLngLJ.lat, simpleLatLngLJ.lng, z);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void switchRoute(RoutePlan routePlan, boolean z, boolean z2) {
        if (routePlan != null) {
            int i = C160I.LIZ[routePlan.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                LIZLLL(routePlan, z2);
                                return;
                            }
                            return;
                        } else {
                            if (this.v == null) {
                                return;
                            }
                            LIZLLL(routePlan, z2);
                            return;
                        }
                    }
                    if (this.u == null) {
                        return;
                    }
                    LIZLLL(routePlan, z2);
                    return;
                }
                if (this.f11175t == null) {
                    return;
                }
                LIZLLL(routePlan, z2);
                return;
            }
            if (this.s == null) {
                return;
            }
            LIZLLL(routePlan, z2);
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void moveCameraWithGcj02(double d, double d2, boolean z) {
        Object objCreateFailure;
        SimpleLatLng simpleLatLng = new SimpleLatLng(d, d2);
        if (this.o < 0.0f) {
            this.o = 16.0f;
        }
        try {
            CameraUpdate cameraUpdateNewLatLngZoom = CameraUpdateFactory.newLatLngZoom(new LatLng(simpleLatLng.lat, simpleLatLng.lng), this.o);
            objCreateFailure = null;
            if (z) {
                AMap aMap = this.b;
                if (aMap != null) {
                    aMap.animateCamera(cameraUpdateNewLatLngZoom);
                    objCreateFailure = Unit.INSTANCE;
                }
            } else {
                AMap aMap2 = this.b;
                if (aMap2 != null) {
                    aMap2.moveCamera(cameraUpdateNewLatLngZoom);
                    objCreateFailure = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "movcamwgcj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "moveCamera_1");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setCenterGCJ02(double d, double d2, boolean z) {
        Object objCreateFailure;
        SimpleLatLng simpleLatLng = new SimpleLatLng(d, d2);
        if (this.o < 0.0f) {
            this.o = 16.0f;
        }
        try {
            CameraUpdate cameraUpdateNewLatLngZoom = CameraUpdateFactory.newLatLngZoom(new LatLng(simpleLatLng.lat, simpleLatLng.lng), this.o);
            objCreateFailure = null;
            if (z) {
                AMap aMap = this.b;
                if (aMap != null) {
                    aMap.animateCamera(cameraUpdateNewLatLngZoom);
                    objCreateFailure = Unit.INSTANCE;
                }
            } else {
                AMap aMap2 = this.b;
                if (aMap2 != null) {
                    aMap2.moveCamera(cameraUpdateNewLatLngZoom);
                    objCreateFailure = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "secegcj0", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setCenterGCJ02_1");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setZoom(float f, long j, boolean z) {
        Object objCreateFailure;
        try {
            CameraUpdate cameraUpdateZoomTo = CameraUpdateFactory.zoomTo(f);
            objCreateFailure = null;
            if (z) {
                if (j <= 0) {
                    AMap aMap = this.b;
                    if (aMap != null) {
                        aMap.animateCamera(cameraUpdateZoomTo);
                        objCreateFailure = Unit.INSTANCE;
                    }
                } else {
                    AMap aMap2 = this.b;
                    if (aMap2 != null) {
                        aMap2.animateCamera(cameraUpdateZoomTo, j, null);
                        objCreateFailure = Unit.INSTANCE;
                    }
                }
            } else {
                AMap aMap3 = this.b;
                if (aMap3 != null) {
                    aMap3.moveCamera(cameraUpdateZoomTo);
                    objCreateFailure = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "sezo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setZoom_1");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void initWithGcj02(SimpleLatLng simpleLatLng, Float f, MapViewType type, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        LJFF(simpleLatLng, f);
        MapMobUtil mapMobUtil = MapMobUtil.INSTANCE;
        MapMobData.Companion companion = MapMobData.Companion;
        if (this.b != null) {
            z = true;
        } else {
            z = false;
        }
        mapMobUtil.mobMapCreated(companion.buildData(z, false, str));
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void init(SimpleLatLng simpleLatLng, Float f, MapViewType type, String str) {
        SimpleLatLng simpleLatLngLJ;
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        if (simpleLatLng != null) {
            simpleLatLngLJ = LJ(simpleLatLng);
        } else {
            simpleLatLngLJ = null;
        }
        LJFF(simpleLatLngLJ, f);
        MapMobUtil mapMobUtil = MapMobUtil.INSTANCE;
        MapMobData.Companion companion = MapMobData.Companion;
        if (this.b != null) {
            z = true;
        } else {
            z = false;
        }
        mapMobUtil.mobMapCreated(companion.buildData(z, false, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void moveCamera(double r6, double r8, float r10, boolean r11) {
        /*
            r5 = this;
            com.bytedane.aweme.map.api.data.SimpleLatLng r0 = new com.bytedane.aweme.map.api.data.SimpleLatLng     // Catch: java.lang.Throwable -> L31
            r0.<init>(r6, r8)     // Catch: java.lang.Throwable -> L31
            com.bytedane.aweme.map.api.data.SimpleLatLng r0 = LJ(r0)     // Catch: java.lang.Throwable -> L31
            com.amap.api.maps2d.model.LatLng r4 = new com.amap.api.maps2d.model.LatLng     // Catch: java.lang.Throwable -> L31
            double r2 = r0.lat     // Catch: java.lang.Throwable -> L31
            double r0 = r0.lng     // Catch: java.lang.Throwable -> L31
            r4.<init>(r2, r0)     // Catch: java.lang.Throwable -> L31
            com.amap.api.maps2d.CameraUpdate r1 = com.amap.api.maps2d.CameraUpdateFactory.newLatLngZoom(r4, r10)     // Catch: java.lang.Throwable -> L31
            if (r11 == 0) goto L25
            com.amap.api.maps2d.AMap r0 = r5.b     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L2f
            r0.animateCamera(r1)     // Catch: java.lang.Throwable -> L31
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L31
        L21:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L31
            goto L44
        L25:
            com.amap.api.maps2d.AMap r0 = r5.b     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L2f
            r0.moveCamera(r1)     // Catch: java.lang.Throwable -> L31
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L31
            goto L21
        L2f:
            r0 = 0
            goto L21
        L31:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.map.im.com10.gd"
            java.lang.String r2 = "movcam"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L44:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L55
            com.bytedane.aweme.map.api.mob.MapMobUtil r2 = com.bytedane.aweme.map.api.mob.MapMobUtil.INSTANCE
            java.lang.String r1 = r0.getMessage()
            java.lang.String r0 = "moveCamera_3"
            r2.mob2DFail(r1, r0)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.map.impl.compat.GDMap2DStrategyImpl.moveCamera(double, double, float, boolean):void");
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setCenterAndZoomGCJ02(double d, double d2, float f, boolean z) {
        Object objCreateFailure;
        try {
            SimpleLatLng simpleLatLng = new SimpleLatLng(d, d2);
            CameraUpdate cameraUpdateNewLatLngZoom = CameraUpdateFactory.newLatLngZoom(new LatLng(simpleLatLng.lat, simpleLatLng.lng), f);
            objCreateFailure = null;
            if (z) {
                AMap aMap = this.b;
                if (aMap != null) {
                    aMap.animateCamera(cameraUpdateNewLatLngZoom);
                    objCreateFailure = Unit.INSTANCE;
                }
            } else {
                AMap aMap2 = this.b;
                if (aMap2 != null) {
                    aMap2.moveCamera(cameraUpdateNewLatLngZoom);
                    objCreateFailure = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "seceandzogcj0", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setCenterAndZoomGCJ02");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void moveCamera(double d, double d2, long j, boolean z) {
        Object objCreateFailure;
        try {
            SimpleLatLng simpleLatLngLJ = LJ(new SimpleLatLng(d, d2));
            CameraUpdate cameraUpdateNewLatLng = CameraUpdateFactory.newLatLng(new LatLng(simpleLatLngLJ.lat, simpleLatLngLJ.lng));
            objCreateFailure = null;
            if (z) {
                if (j <= 0) {
                    AMap aMap = this.b;
                    if (aMap != null) {
                        aMap.animateCamera(cameraUpdateNewLatLng);
                        objCreateFailure = Unit.INSTANCE;
                    }
                } else {
                    AMap aMap2 = this.b;
                    if (aMap2 != null) {
                        aMap2.animateCamera(cameraUpdateNewLatLng, j, null);
                        objCreateFailure = Unit.INSTANCE;
                    }
                }
            } else {
                AMap aMap3 = this.b;
                if (aMap3 != null) {
                    aMap3.moveCamera(cameraUpdateNewLatLng);
                    objCreateFailure = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "movcam", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "moveCamera_2");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final IPolyline addPolyline(List<SimpleLatLng> latLngList, int i, int i2, boolean z, float f) {
        final Polyline polylineAddPolyline;
        Intrinsics.checkNotNullParameter(latLngList, "latLngList");
        PolylineOptions polylineOptions = new PolylineOptions();
        ArrayList arrayList = new ArrayList();
        for (SimpleLatLng simpleLatLng : latLngList) {
            arrayList.add(new LatLng(simpleLatLng.lat, simpleLatLng.lng));
        }
        polylineOptions.addAll(arrayList);
        polylineOptions.width(i);
        polylineOptions.color(i2);
        polylineOptions.setDottedLine(z);
        try {
            AMap aMap = this.b;
            if (aMap == null || (polylineAddPolyline = aMap.addPolyline(polylineOptions)) == null) {
                return null;
            }
            Intrinsics.checkNotNull(polylineAddPolyline);
            return new IPolyline(polylineAddPolyline) { // from class: X.1A1N
                public final Polyline LIZ;

                @Override // com.bytedane.aweme.map.api.IPolyline
                public final void remove() {
                    this.LIZ.remove();
                }

                {
                    Intrinsics.checkNotNullParameter(polylineAddPolyline, "polyline");
                    this.LIZ = polylineAddPolyline;
                }
            };
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "apol4", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "addPolyline");
            }
            return null;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final IMarker addMarker(Bitmap bitmap, double d, double d2, float f, MarkerClickListener markerClickListener) {
        Marker markerAddMarker;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            SimpleLatLng simpleLatLngLJ = LJ(new SimpleLatLng(d, d2));
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.icon(BitmapDescriptorFactory.fromBitmap(bitmap));
            markerOptions.position(new LatLng(simpleLatLngLJ.lat, simpleLatLngLJ.lng));
            markerOptions.zIndex(f);
            AMap aMap = this.b;
            if (aMap == null || (markerAddMarker = aMap.addMarker(markerOptions)) == null) {
                return null;
            }
            C1A1E c1a1e = new C1A1E(markerAddMarker);
            c1a1e.LIZLLL = new ALambdaS570S0200000_45(this, c1a1e, 1);
            c1a1e.LIZJ = markerClickListener;
            ((ArrayList) this.h).add(c1a1e);
            return c1a1e;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "amar5", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "addMarker_1");
            }
            return null;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final IMarker addMarker(View view, double d, double d2, float f, MarkerClickListener markerClickListener) {
        Marker markerAddMarker;
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            SimpleLatLng simpleLatLngLJ = LJ(new SimpleLatLng(d, d2));
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.icon(BitmapDescriptorFactory.fromView(view));
            markerOptions.position(new LatLng(simpleLatLngLJ.lat, simpleLatLngLJ.lng));
            markerOptions.zIndex(f);
            AMap aMap = this.b;
            if (aMap == null || (markerAddMarker = aMap.addMarker(markerOptions)) == null) {
                return null;
            }
            C1A1E c1a1e = new C1A1E(markerAddMarker);
            c1a1e.LIZLLL = new ALambdaS570S0200000_45(this, c1a1e, 2);
            c1a1e.LIZJ = markerClickListener;
            ((ArrayList) this.h).add(c1a1e);
            return c1a1e;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "amar5", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "addMarker_2");
            }
            return null;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final IMarker addMarker(View view, double d, double d2, float f, float f2, float f3) {
        Marker markerAddMarker;
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.zIndex(f);
            markerOptions.icon(BitmapDescriptorFactory.fromView(view));
            markerOptions.position(new LatLng(d, d2));
            markerOptions.anchor(f2, f3);
            AMap aMap = this.b;
            if (aMap == null || (markerAddMarker = aMap.addMarker(markerOptions)) == null) {
                return null;
            }
            Intrinsics.checkNotNull(markerAddMarker);
            C1A1E c1a1e = new C1A1E(markerAddMarker);
            c1a1e.LIZLLL = new ALambdaS570S0200000_45(this, c1a1e, 3);
            ((ArrayList) this.h).add(c1a1e);
            return c1a1e;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "amar5", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "addMarker_3");
            }
            return null;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setBound(List<SimpleLatLng> latlngs, int i, int i2, int i3, int i4, boolean z) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(latlngs, "latlngs");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "sebou3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (latlngs.isEmpty()) {
            return;
        }
        LatLngBounds.Builder builder = LatLngBounds.builder();
        for (SimpleLatLng simpleLatLng : latlngs) {
            builder.include(new LatLng(simpleLatLng.lat, simpleLatLng.lng));
        }
        CameraUpdate cameraUpdateNewLatLngBounds = CameraUpdateFactory.newLatLngBounds(builder.build(), i, i2, i3, i4);
        objCreateFailure = null;
        if (z) {
            AMap aMap = this.b;
            if (aMap != null) {
                aMap.animateCamera(cameraUpdateNewLatLngBounds);
                objCreateFailure = Unit.INSTANCE;
            }
        } else {
            AMap aMap2 = this.b;
            if (aMap2 != null) {
                aMap2.moveCamera(cameraUpdateNewLatLngBounds);
                objCreateFailure = Unit.INSTANCE;
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setBound");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void setLatLngBoundsRect(double d, double d2, double d3, double d4, int i, boolean z) {
        Object objCreateFailure;
        try {
            LatLngBounds.Builder builder = new LatLngBounds.Builder();
            builder.include(new LatLng(d, d3));
            builder.include(new LatLng(d2, d4));
            CameraUpdate cameraUpdateNewLatLngBounds = CameraUpdateFactory.newLatLngBounds(builder.build(), i);
            objCreateFailure = null;
            if (z) {
                AMap aMap = this.b;
                if (aMap != null) {
                    aMap.animateCamera(cameraUpdateNewLatLngBounds);
                    objCreateFailure = Unit.INSTANCE;
                }
            } else {
                AMap aMap2 = this.b;
                if (aMap2 != null) {
                    aMap2.moveCamera(cameraUpdateNewLatLngBounds);
                    objCreateFailure = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "selat1lnbourec16", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "setLatLngBoundsRect");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void moveCamera(List<SimpleLatLng> list, int i, int i2, int i3, int i4, boolean z) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(list, "list");
        LatLngBounds.Builder builder = LatLngBounds.builder();
        for (SimpleLatLng simpleLatLng : list) {
            builder.include(new LatLng(simpleLatLng.lat, simpleLatLng.lng));
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
        try {
            LatLngBounds latLngBoundsBuild = builder.build();
            Object objMinOrNull = CollectionsKt___CollectionsKt.minOrNull((Iterable<? extends Object>) listListOf);
            Intrinsics.checkNotNull(objMinOrNull);
            CameraUpdate cameraUpdateNewLatLngBounds = CameraUpdateFactory.newLatLngBounds(latLngBoundsBuild, ((Number) objMinOrNull).intValue());
            objCreateFailure = null;
            if (z) {
                AMap aMap = this.b;
                if (aMap != null) {
                    aMap.animateCamera(cameraUpdateNewLatLngBounds);
                    objCreateFailure = Unit.INSTANCE;
                }
            } else {
                AMap aMap2 = this.b;
                if (aMap2 != null) {
                    aMap2.moveCamera(cameraUpdateNewLatLngBounds);
                    objCreateFailure = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "movcam", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "moveCamera_4");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void moveCameraToBounds(double d, double d2, double d3, double d4, int i, int i2, int i3, int i4, int i5) {
        Object objCreateFailure;
        try {
            LatLngBounds.Builder builder = LatLngBounds.builder();
            builder.include(new LatLng(d, d2));
            builder.include(new LatLng(d3, d4));
            LatLngBounds latLngBoundsBuild = builder.build();
            AMap aMap = this.b;
            if (aMap != null) {
                aMap.moveCamera(CameraUpdateFactory.newLatLngBounds(latLngBoundsBuild, i5));
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "movcamtbou", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "moveCameraToBounds");
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final IMarker addMarker(Bitmap bitmap, double d, double d2, float f, float f2, boolean z, float f3, float f4, float f5) {
        Marker markerAddMarker;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.icon(BitmapDescriptorFactory.fromBitmap(bitmap));
            markerOptions.position(new LatLng(d, d2));
            markerOptions.draggable(z);
            markerOptions.zIndex(f3);
            markerOptions.anchor(f4, f5);
            AMap aMap = this.b;
            if (aMap == null || (markerAddMarker = aMap.addMarker(markerOptions)) == null) {
                return null;
            }
            Intrinsics.checkNotNull(markerAddMarker);
            C1A1E c1a1e = new C1A1E(markerAddMarker);
            c1a1e.setRotateAngle(f);
            ((ArrayList) this.h).add(c1a1e);
            return c1a1e;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.map.im.com10.gd", "amar5", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                MapMobUtil.INSTANCE.mob2DFail(thM1869exceptionOrNullimpl.getMessage(), "addMarker_4");
            }
            return null;
        }
    }

    @Override // com.bytedane.aweme.map.api.service.IMapStrategy
    public final void searchRoutes(SimpleLatLng from, SimpleLatLng dest, boolean z, boolean z2, boolean z3, boolean z4, final String cityCode, OnRoutePlannedListener onRoutePlannedListener, OnRouteMarkerReadyListener onRouteMarkerReadyListener) {
        Task taskCallInBackground;
        Task taskContinueWith;
        Task taskCallInBackground2;
        Task taskContinueWith2;
        Task taskCallInBackground3;
        Task taskContinueWith3;
        Task taskCallInBackground4;
        Task taskContinueWith4;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        this.z = new LatLonPoint(from.lat, from.lng);
        this.A = new LatLonPoint(dest.lat, dest.lng);
        final RouteSearch.FromAndTo fromAndTo = new RouteSearch.FromAndTo(this.z, this.A);
        final RouteSearch routeSearch = new RouteSearch(this.a);
        this.w = onRoutePlannedListener;
        ArrayList arrayList = new ArrayList();
        if (z && (taskCallInBackground4 = Task.callInBackground(new ACallableS138S0200000_45(fromAndTo, routeSearch, 1))) != null && (taskContinueWith4 = taskCallInBackground4.continueWith(new AContinuationS689S0100000_45(this, 1), Task.UI_THREAD_EXECUTOR)) != null) {
            arrayList.add(taskContinueWith4);
        }
        if (z2 && (taskCallInBackground3 = Task.callInBackground(new Callable() { // from class: X.19yy
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return routeSearch.calculateBusRoute(new RouteSearch.BusRouteQuery(fromAndTo, 0, cityCode, 0));
            }
        })) != null && (taskContinueWith3 = taskCallInBackground3.continueWith(new AContinuationS689S0100000_45(this, 2), Task.UI_THREAD_EXECUTOR)) != null) {
            arrayList.add(taskContinueWith3);
        }
        if (z3 && (taskCallInBackground2 = Task.callInBackground(new ACallableS138S0200000_45(fromAndTo, routeSearch, 2))) != null && (taskContinueWith2 = taskCallInBackground2.continueWith(new AContinuationS689S0100000_45(this, 3), Task.UI_THREAD_EXECUTOR)) != null) {
            arrayList.add(taskContinueWith2);
        }
        if (z4 && (taskCallInBackground = Task.callInBackground(new ACallableS138S0200000_45(fromAndTo, routeSearch, 0))) != null && (taskContinueWith = taskCallInBackground.continueWith(new AContinuationS689S0100000_45(this, 0), Task.UI_THREAD_EXECUTOR)) != null) {
            arrayList.add(taskContinueWith);
        }
        Task.whenAllResult(arrayList).continueWith(new AContinuationS687S0100000_42(this, 6));
    }
}
