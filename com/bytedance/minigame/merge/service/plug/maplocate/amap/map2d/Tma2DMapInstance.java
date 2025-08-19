package com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d;

import android.app.Activity;
import android.graphics.Color;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.CameraUpdateFactory;
import com.amap.api.maps2d.LocationSource;
import com.amap.api.maps2d.MapView;
import com.amap.api.maps2d.UiSettings;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.Circle;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.maps2d.model.Polyline;
import com.amap.api.maps2d.model.PolylineOptions;
import com.amap.api.maps2d.model.VisibleRegion;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.geocoder.GeocodeQuery;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.amap.api.services.geocoder.RegeocodeQuery;
import com.amap.api.services.geocoder.RegeocodeResult;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DrivePath;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.WalkRouteResult;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.byted.mgl.merge.service.model.BdpCameraPosition;
import com.byted.mgl.merge.service.model.BdpCircleOptions;
import com.byted.mgl.merge.service.model.BdpLatLng;
import com.byted.mgl.merge.service.model.BdpLocatePointStyle;
import com.byted.mgl.merge.service.model.BdpMap;
import com.byted.mgl.merge.service.model.BdpMarkerOptions;
import com.byted.mgl.merge.service.model.BdpPolylineOptions;
import com.byted.mgl.merge.service.model.BdpVisibleRegion;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.overlay.DrivingRouteOverlay;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes41.dex */
public class Tma2DMapInstance implements BdpMap, LocationSource, AMapLocationListener, GeocodeSearch.OnGeocodeSearchListener, RouteSearch.OnRouteSearchListener {
    public AMap mAMap;
    public Activity mActivity;
    public DriveRouteResult mDriveRouteResult;
    public DrivingRouteOverlay mDrivingRouteOverlay;
    public GeocodeSearch mGeocodeSearch;
    public long mLastOnCameraChangeFinishTime;
    public LocationSource.OnLocationChangedListener mListener;
    public MapView mMapView;
    public MyLocationStyle mMyLocationStyle;
    public BdpMap.OnCameraChangeListener mOnCameraChangeListener;
    public BdpMap.OnInfoWindowClickListener mOnInfoWindowClickListener;
    public BdpMap.OnMapClickListener mOnMapClickListener;
    public BdpMap.OnMarkerClickListener mOnMarkerClickListener;
    public RouteSearch mRouteSearch;
    public BdpMap.GeocoderSearchedListener onGeocoderSearcheListener;
    public BdpMap.OnLocateChangeListener onLocationChangeListener;
    public BdpMap.RegeocodeSearchedListener onRegeocodeSearchListener;
    public BdpMap.SearchRouteCompleteListener searchRouteCompleteListener;
    public final List<Circle> mCircles = new ArrayList();
    public final Map<Marker, BdpMarkerOptions> mMarkers = new HashMap();
    public final List<Polyline> mPolylines = new ArrayList();
    public AMapLocationClient mLocationClient = null;
    public AMapLocationClientOption mLocationOption = null;
    public boolean hasGrantLocatePermission = true;
    public final AMap.OnCameraChangeListener mAMapOnCameraChangeListener = new AMap.OnCameraChangeListener() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.Tma2DMapInstance.1
        @Override // com.amap.api.maps2d.AMap.OnCameraChangeListener
        public void onCameraChange(CameraPosition cameraPosition) {
            BdpMap.OnCameraChangeListener onCameraChangeListener = Tma2DMapInstance.this.mOnCameraChangeListener;
            if (onCameraChangeListener != null) {
                BdpCameraPosition.Builder builder = BdpCameraPosition.Builder.builder();
                builder.bearing(cameraPosition.bearing);
                builder.tilt(cameraPosition.tilt);
                builder.zoom(cameraPosition.zoom);
                LatLng latLng = cameraPosition.target;
                builder.latLng(new BdpLatLng(latLng.latitude, latLng.longitude));
                onCameraChangeListener.onCameraChange(builder.build());
            }
        }

        @Override // com.amap.api.maps2d.AMap.OnCameraChangeListener
        public void onCameraChangeFinish(CameraPosition cameraPosition) {
            Tma2DMapInstance.this.mLastOnCameraChangeFinishTime = System.currentTimeMillis();
            BdpMap.OnCameraChangeListener onCameraChangeListener = Tma2DMapInstance.this.mOnCameraChangeListener;
            if (onCameraChangeListener != null) {
                BdpCameraPosition.Builder builder = BdpCameraPosition.Builder.builder();
                builder.bearing(cameraPosition.bearing);
                builder.tilt(cameraPosition.tilt);
                builder.zoom(cameraPosition.zoom);
                LatLng latLng = cameraPosition.target;
                builder.latLng(new BdpLatLng(latLng.latitude, latLng.longitude));
                onCameraChangeListener.onCameraChangeFinish(builder.build());
            }
        }
    };

    public static void com_bytedance_minigame_merge_service_plug_maplocate_amap_map2d_Tma2DMapInstance_1079140639_com_amap_api_maps2d_MapView_onDestroy(MapView mapView) {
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
        extraInfo.setHashTokenValue(1079140639);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200105, "com/amap/api/maps2d/MapView", "onDestroy", mapView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        mapView.onDestroy();
    }

    public static void com_bytedance_minigame_merge_service_plug_maplocate_amap_map2d_Tma2DMapInstance_213648955_com_amap_api_location_AMapLocationClient_startLocation(AMapLocationClient aMapLocationClient) {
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
        extraInfo.setHashTokenValue(213648955);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200100, "com/amap/api/location/AMapLocationClient", "startLocation", aMapLocationClient, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        aMapLocationClient.startLocation();
    }

    public static void com_bytedance_minigame_merge_service_plug_maplocate_amap_map2d_Tma2DMapInstance_357219528_com_amap_api_maps2d_MapView_onCreate(MapView mapView, Bundle bundle) {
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
        extraInfo.setHashTokenValue(357219528);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(200104, "com/amap/api/maps2d/MapView", "onCreate", mapView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        mapView.onCreate(bundle);
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public boolean isMyLocationShowing() {
        return this.mMyLocationStyle.isMyLocationShowing();
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public boolean isRouteOverlayShowing() {
        if (this.mDrivingRouteOverlay != null) {
            return true;
        }
        return false;
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void onPause() {
        this.mMapView.onPause();
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void onResume() {
        this.mMapView.onResume();
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void stopLocation() {
        AMapLocationClient aMapLocationClient = this.mLocationClient;
        if (aMapLocationClient != null) {
            aMapLocationClient.stopLocation();
        }
    }

    @Override // com.amap.api.maps2d.LocationSource
    public void deactivate() {
        this.mListener = null;
        AMapLocationClient aMapLocationClient = this.mLocationClient;
        if (aMapLocationClient != null) {
            aMapLocationClient.stopLocation();
            this.mLocationClient.onDestroy();
        }
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public double getRotate() {
        return this.mAMap.getCameraPosition().bearing;
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public double getSkew() {
        return this.mAMap.getCameraPosition().tilt;
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void removeRouteOverlay() {
        this.mDrivingRouteOverlay.removeFromMap();
        this.mDriveRouteResult = null;
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public BdpLatLng getCenterLocation() {
        LatLng latLng = this.mAMap.getCameraPosition().target;
        return new BdpLatLng(latLng.latitude, latLng.longitude);
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public double getScale() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this.mAMap.getCameraPosition().zoom);
        return Double.parseDouble(StringBuilderCache.release(sb));
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void onDestroy() {
        AMapLocationClient aMapLocationClient = this.mLocationClient;
        if (aMapLocationClient != null) {
            aMapLocationClient.stopLocation();
            this.mLocationClient.onDestroy();
            this.mLocationClient = null;
        }
        MapView mapView = this.mMapView;
        if (mapView != null) {
            com_bytedance_minigame_merge_service_plug_maplocate_amap_map2d_Tma2DMapInstance_1079140639_com_amap_api_maps2d_MapView_onDestroy(mapView);
        }
        this.mActivity = null;
    }

    private MyLocationStyle newMyLocationStyle() {
        MyLocationStyle myLocationStyle = new MyLocationStyle();
        myLocationStyle.interval(1000L);
        myLocationStyle.myLocationIcon(BitmapDescriptorFactory.fromResource(R.drawable.__res_0x7f080718));
        myLocationStyle.myLocationType(6);
        myLocationStyle.strokeColor(Color.argb(0, 0, 0, 0));
        myLocationStyle.strokeWidth(1.0f);
        myLocationStyle.radiusFillColor(Color.argb(10, 42, 144, 215));
        myLocationStyle.showMyLocation(true);
        return myLocationStyle;
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void cleanCircles() {
        if (this.mCircles.size() > 0) {
            Iterator<Circle> it = this.mCircles.iterator();
            while (it.hasNext()) {
                it.next().remove();
            }
            this.mCircles.clear();
        }
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void cleanMarkers() {
        if (this.mMarkers.size() > 0) {
            Iterator<Marker> it = this.mMarkers.keySet().iterator();
            while (it.hasNext()) {
                it.next().remove();
            }
            this.mMarkers.clear();
        }
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void cleanPolyLines() {
        if (this.mPolylines.size() > 0) {
            Iterator<Polyline> it = this.mPolylines.iterator();
            while (it.hasNext()) {
                it.next().remove();
            }
            this.mPolylines.clear();
        }
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public BdpVisibleRegion getRegion() {
        VisibleRegion visibleRegion = this.mAMap.getProjection().getVisibleRegion();
        BdpVisibleRegion.Builder builder = BdpVisibleRegion.Builder.builder();
        LatLng latLng = visibleRegion.farLeft;
        builder.leftTop(new BdpLatLng(latLng.latitude, latLng.longitude));
        LatLng latLng2 = visibleRegion.farRight;
        builder.rightTop(new BdpLatLng(latLng2.latitude, latLng2.longitude));
        LatLng latLng3 = visibleRegion.nearRight;
        builder.rightBottom(new BdpLatLng(latLng3.latitude, latLng3.longitude));
        LatLng latLng4 = visibleRegion.nearLeft;
        builder.leftBottom(new BdpLatLng(latLng4.latitude, latLng4.longitude));
        return builder.build();
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void startLocation() {
        try {
            AMapLocationClient aMapLocationClient = this.mLocationClient;
            if (aMapLocationClient == null) {
                AMapLocationClient aMapLocationClient2 = new AMapLocationClient(this.mActivity.getApplicationContext());
                this.mLocationClient = aMapLocationClient2;
                aMapLocationClient2.setLocationListener(this);
                AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
                this.mLocationOption = aMapLocationClientOption;
                aMapLocationClientOption.setSensorEnable(true);
                this.mLocationOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
                this.mLocationOption.setNeedAddress(true);
                this.mLocationOption.setOnceLocation(false);
                this.mLocationOption.setWifiActiveScan(true);
                this.mLocationOption.setMockEnable(false);
                this.mLocationOption.setInterval(1000L);
                this.mLocationClient.setLocationOption(this.mLocationOption);
                com_bytedance_minigame_merge_service_plug_maplocate_amap_map2d_Tma2DMapInstance_213648955_com_amap_api_location_AMapLocationClient_startLocation(this.mLocationClient);
                return;
            }
            com_bytedance_minigame_merge_service_plug_maplocate_amap_map2d_Tma2DMapInstance_213648955_com_amap_api_location_AMapLocationClient_startLocation(aMapLocationClient);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.se.plu1.map1.am.map2.tma1", "stloc1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("TmaMapInstance", "startLocation error: ", e.getMessage());
        }
    }

    private void initMap() {
        if (this.mAMap == null) {
            this.mAMap = this.mMapView.getMap();
            final InfoWindowController infoWindowController = new InfoWindowController(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication());
            this.mAMap.setInfoWindowAdapter(infoWindowController);
            this.mAMap.setOnMarkerClickListener(new AMap.OnMarkerClickListener() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.Tma2DMapInstance.3
                @Override // com.amap.api.maps2d.AMap.OnMarkerClickListener
                public boolean onMarkerClick(Marker marker) {
                    Tma2DMapInstance tma2DMapInstance = Tma2DMapInstance.this;
                    BdpMap.OnMarkerClickListener onMarkerClickListener = tma2DMapInstance.mOnMarkerClickListener;
                    if (onMarkerClickListener != null) {
                        onMarkerClickListener.onMarkerClick(tma2DMapInstance.mMarkers.get(marker));
                    }
                    return infoWindowController.onMarkerClick(marker);
                }
            });
            this.mAMap.setOnMapClickListener(new AMap.OnMapClickListener() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.Tma2DMapInstance.4
                @Override // com.amap.api.maps2d.AMap.OnMapClickListener
                public void onMapClick(LatLng latLng) {
                    BdpMap.OnMapClickListener onMapClickListener = Tma2DMapInstance.this.mOnMapClickListener;
                    if (onMapClickListener != null) {
                        onMapClickListener.onMapClick(new BdpLatLng(latLng.latitude, latLng.longitude));
                    }
                    infoWindowController.onMapClick(latLng);
                }
            });
            this.mAMap.setOnInfoWindowClickListener(new AMap.OnInfoWindowClickListener() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.Tma2DMapInstance.5
                @Override // com.amap.api.maps2d.AMap.OnInfoWindowClickListener
                public void onInfoWindowClick(Marker marker) {
                    Tma2DMapInstance tma2DMapInstance = Tma2DMapInstance.this;
                    BdpMap.OnInfoWindowClickListener onInfoWindowClickListener = tma2DMapInstance.mOnInfoWindowClickListener;
                    if (onInfoWindowClickListener != null) {
                        onInfoWindowClickListener.onInfoWindowClick(tma2DMapInstance.mMarkers.get(marker));
                    }
                }
            });
            this.mAMap.setOnCameraChangeListener(this.mAMapOnCameraChangeListener);
            this.mAMap.setLocationSource(this);
            this.mAMap.setMyLocationEnabled(true);
            AMap aMap = this.mAMap;
            MyLocationStyle myLocationStyleNewMyLocationStyle = newMyLocationStyle();
            this.mMyLocationStyle = myLocationStyleNewMyLocationStyle;
            aMap.setMyLocationStyle(myLocationStyleNewMyLocationStyle);
            UiSettings uiSettings = this.mAMap.getUiSettings();
            uiSettings.setMyLocationButtonEnabled(false);
            uiSettings.setZoomControlsEnabled(false);
            uiSettings.setScaleControlsEnabled(true);
        }
        try {
            RouteSearch routeSearch = new RouteSearch(this.mActivity);
            this.mRouteSearch = routeSearch;
            routeSearch.setRouteSearchListener(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.se.plu1.map1.am.map2.tma1", "inma", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void setHasGrantLocatingPermission(boolean z) {
        this.hasGrantLocatePermission = z;
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void setOnCameraChangeListener(BdpMap.OnCameraChangeListener onCameraChangeListener) {
        this.mOnCameraChangeListener = onCameraChangeListener;
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void setOnInfoWindowClickListener(BdpMap.OnInfoWindowClickListener onInfoWindowClickListener) {
        this.mOnInfoWindowClickListener = onInfoWindowClickListener;
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void setOnLocationChangedListener(BdpMap.OnLocateChangeListener onLocateChangeListener) {
        this.onLocationChangeListener = onLocateChangeListener;
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void setOnMapClickListener(BdpMap.OnMapClickListener onMapClickListener) {
        this.mOnMapClickListener = onMapClickListener;
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void setOnMarkerClickListener(BdpMap.OnMarkerClickListener onMarkerClickListener) {
        this.mOnMarkerClickListener = onMarkerClickListener;
    }

    @Override // com.amap.api.maps2d.LocationSource
    public void activate(LocationSource.OnLocationChangedListener onLocationChangedListener) {
        this.mListener = onLocationChangedListener;
        startLocation();
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void onActivityCreated(Bundle bundle) {
        com_bytedance_minigame_merge_service_plug_maplocate_amap_map2d_Tma2DMapInstance_357219528_com_amap_api_maps2d_MapView_onCreate(this.mMapView, bundle);
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void onSaveInstanceState(Bundle bundle) {
        this.mMapView.onSaveInstanceState(bundle);
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void showLocateBluePoint(Location location) {
        this.mListener.onLocationChanged(location);
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public View createMapView(Activity activity) {
        this.mMapView = new MapView(activity);
        this.mActivity = activity;
        initMap();
        return this.mMapView;
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void setScale(double d) {
        this.mAMap.moveCamera(CameraUpdateFactory.zoomTo((float) d));
    }

    private void updateMyLocation(AMapLocation aMapLocation) {
        if (this.mMyLocationStyle.isMyLocationShowing() && this.hasGrantLocatePermission) {
            this.mListener.onLocationChanged(aMapLocation);
            this.mAMap.setMyLocationRotateAngle(aMapLocation.getBearing() - 180.0f);
        }
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void addCircle(BdpCircleOptions bdpCircleOptions) {
        List<Circle> list = this.mCircles;
        AMap aMap = this.mAMap;
        CircleOptions circleOptions = new CircleOptions();
        BdpLatLng bdpLatLng = bdpCircleOptions.center;
        circleOptions.center(new LatLng(bdpLatLng.latitude, bdpLatLng.longitude));
        circleOptions.radius(bdpCircleOptions.radius);
        circleOptions.fillColor(bdpCircleOptions.fillColor);
        circleOptions.strokeWidth((float) bdpCircleOptions.strokeWidth);
        circleOptions.strokeColor(bdpCircleOptions.strokeColor);
        list.add(aMap.addCircle(circleOptions));
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void addMarker(BdpMarkerOptions bdpMarkerOptions) {
        AMap aMap = this.mAMap;
        MarkerOptions markerOptions = new MarkerOptions();
        BdpLatLng bdpLatLng = bdpMarkerOptions.position;
        markerOptions.position(new LatLng(bdpLatLng.latitude, bdpLatLng.longitude));
        markerOptions.icon(BitmapDescriptorFactory.fromBitmap(bdpMarkerOptions.icon));
        markerOptions.title(bdpMarkerOptions.title);
        Marker markerAddMarker = aMap.addMarker(markerOptions);
        this.mMarkers.put(markerAddMarker, bdpMarkerOptions);
        markerAddMarker.hideInfoWindow();
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void includePoints(List<BdpLatLng> list) {
        if (list == null) {
            return;
        }
        LatLngBounds.Builder builder = LatLngBounds.builder();
        for (int i = 0; i < list.size(); i++) {
            BdpLatLng bdpLatLng = list.get(i);
            builder.include(new LatLng(bdpLatLng.latitude, bdpLatLng.longitude));
        }
        this.mAMap.animateCamera(CameraUpdateFactory.newLatLngBounds(builder.build(), 0));
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void moveCameraToLatLng(BdpLatLng bdpLatLng) {
        LatLng latLng = new LatLng(bdpLatLng.latitude, bdpLatLng.longitude);
        CameraPosition cameraPosition = this.mAMap.getCameraPosition();
        if (cameraPosition != null) {
            this.mAMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, cameraPosition.zoom));
            TimonTransmit.android_view_View_postDelayed(this.mMapView, new Runnable() { // from class: com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.Tma2DMapInstance.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    CameraPosition cameraPosition2;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Tma2DMapInstance tma2DMapInstance = Tma2DMapInstance.this;
                    if (jCurrentTimeMillis - tma2DMapInstance.mLastOnCameraChangeFinishTime >= 300 && (cameraPosition2 = tma2DMapInstance.mAMap.getCameraPosition()) != null) {
                        Tma2DMapInstance.this.mAMapOnCameraChangeListener.onCameraChange(cameraPosition2);
                        Tma2DMapInstance.this.mAMapOnCameraChangeListener.onCameraChangeFinish(cameraPosition2);
                    }
                }
            }, 300L);
        }
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void setMyLocatePointStyle(BdpLocatePointStyle bdpLocatePointStyle) {
        MyLocationStyle myLocationStyleNewMyLocationStyle = newMyLocationStyle();
        myLocationStyleNewMyLocationStyle.showMyLocation(bdpLocatePointStyle.showMyLocation);
        myLocationStyleNewMyLocationStyle.myLocationIcon(BitmapDescriptorFactory.fromBitmap(bdpLocatePointStyle.locationIcon));
        myLocationStyleNewMyLocationStyle.radiusFillColor(bdpLocatePointStyle.radiusFillColor);
        myLocationStyleNewMyLocationStyle.strokeColor(bdpLocatePointStyle.strokeColor);
        myLocationStyleNewMyLocationStyle.strokeWidth(bdpLocatePointStyle.strokeWidth);
        AMap aMap = this.mAMap;
        this.mMyLocationStyle = myLocationStyleNewMyLocationStyle;
        aMap.setMyLocationStyle(myLocationStyleNewMyLocationStyle);
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void addPolyline(BdpPolylineOptions bdpPolylineOptions) {
        List<BdpLatLng> list = bdpPolylineOptions.points;
        ArrayList arrayList = new ArrayList();
        for (BdpLatLng bdpLatLng : list) {
            arrayList.add(new LatLng(bdpLatLng.latitude, bdpLatLng.longitude));
        }
        List<Polyline> list2 = this.mPolylines;
        AMap aMap = this.mAMap;
        PolylineOptions polylineOptions = new PolylineOptions();
        polylineOptions.addAll(arrayList);
        polylineOptions.color(bdpPolylineOptions.color);
        polylineOptions.width((float) bdpPolylineOptions.width);
        polylineOptions.setDottedLine(bdpPolylineOptions.dottedLine);
        list2.add(aMap.addPolyline(polylineOptions));
    }

    @Override // com.amap.api.location.AMapLocationListener
    public void onLocationChanged(AMapLocation aMapLocation) {
        Object[] objArr = {aMapLocation};
        if (!(HeliosOptimize.shouldSkip(101329, this, objArr) | HeliosOptimize.shouldSkip(101329, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/amap/api/location/AMapLocation;)V");
            extraInfo.setHashTokenValue(1855255812);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(101329, "com/bytedance/minigame/merge/service/plug/maplocate/amap/map2d/Tma2DMapInstance", "onLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        AppBrandLogger.d("TmaMapInstance", "onLocationChanged ");
        if (this.mListener != null && aMapLocation != null && aMapLocation.getErrorCode() == 0) {
            AppBrandLogger.i("TmaMapInstance", "onLocationChanged ", aMapLocation.getAddress(), " ", aMapLocation.getAoiName());
            AppBrandLogger.i("TmaMapInstance", "onLocationChanged", "bearing", Float.valueOf(aMapLocation.getBearing()));
            BdpMap.OnLocateChangeListener onLocateChangeListener = this.onLocationChangeListener;
            if (onLocateChangeListener != null) {
                onLocateChangeListener.onLocationChanged(aMapLocation, aMapLocation.getAddress());
            }
        }
    }

    @Override // com.amap.api.services.route.RouteSearch.OnRouteSearchListener
    public void onBusRouteSearched(BusRouteResult busRouteResult, int i) {
        AppBrandLogger.d("TmaMapInstance", "onBusRouteSearched ", Integer.valueOf(i));
    }

    @Override // com.amap.api.services.route.RouteSearch.OnRouteSearchListener
    public void onRideRouteSearched(RideRouteResult rideRouteResult, int i) {
        AppBrandLogger.d("TmaMapInstance", "onRideRouteSearched ", Integer.valueOf(i));
    }

    @Override // com.amap.api.services.route.RouteSearch.OnRouteSearchListener
    public void onWalkRouteSearched(WalkRouteResult walkRouteResult, int i) {
        AppBrandLogger.d("TmaMapInstance", "onWalkRouteSearched ", Integer.valueOf(i));
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void queryAddressNameByLatLng(BdpLatLng bdpLatLng, BdpMap.RegeocodeSearchedListener regeocodeSearchedListener) {
        this.onRegeocodeSearchListener = regeocodeSearchedListener;
        try {
            GeocodeSearch geocodeSearch = new GeocodeSearch(this.mActivity);
            this.mGeocodeSearch = geocodeSearch;
            geocodeSearch.setOnGeocodeSearchListener(this);
            this.mGeocodeSearch.getFromLocationAsyn(new RegeocodeQuery(new LatLonPoint(bdpLatLng.latitude, bdpLatLng.longitude), 200.0f, "autonavi"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.se.plu1.map1.am.map2.tma1", "qaddnablat1ln", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void queryLatLngByAddressName(String str, BdpMap.GeocoderSearchedListener geocoderSearchedListener) {
        this.onGeocoderSearcheListener = geocoderSearchedListener;
        try {
            GeocodeSearch geocodeSearch = new GeocodeSearch(this.mActivity);
            this.mGeocodeSearch = geocodeSearch;
            geocodeSearch.setOnGeocodeSearchListener(this);
            this.mGeocodeSearch.getFromLocationNameAsyn(new GeocodeQuery(str, ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.se.plu1.map1.am.map2.tma1", "qlat1lnbaddna", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    @Override // com.amap.api.services.route.RouteSearch.OnRouteSearchListener
    public void onDriveRouteSearched(DriveRouteResult driveRouteResult, int i) {
        AppBrandLogger.d("TmaMapInstance", "onDriveRouteSearched ", Integer.valueOf(i));
        if (driveRouteResult != null && driveRouteResult.getPaths() != null && driveRouteResult.getPaths().size() > 0) {
            this.mDriveRouteResult = driveRouteResult;
            DrivePath drivePath = driveRouteResult.getPaths().get(0);
            if (drivePath == null) {
                return;
            }
            DrivingRouteOverlay drivingRouteOverlay = new DrivingRouteOverlay(this.mActivity, this.mAMap, drivePath, this.mDriveRouteResult.getStartPos(), this.mDriveRouteResult.getTargetPos(), null);
            this.mDrivingRouteOverlay = drivingRouteOverlay;
            drivingRouteOverlay.setNodeIconVisibility(false);
            this.mDrivingRouteOverlay.setIsColorfulline(false);
            this.mDrivingRouteOverlay.removeFromMap();
            this.mDrivingRouteOverlay.addToMap();
            this.mDrivingRouteOverlay.zoomToSpan();
            BdpMap.SearchRouteCompleteListener searchRouteCompleteListener = this.searchRouteCompleteListener;
            if (searchRouteCompleteListener != null) {
                searchRouteCompleteListener.onSearchRouteComplete();
                this.searchRouteCompleteListener = null;
            }
        }
    }

    @Override // com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener
    public void onGeocodeSearched(GeocodeResult geocodeResult, int i) {
        AppBrandLogger.d("TmaMapInstance", "onGeocodeSearched ", Integer.valueOf(i));
        if (geocodeResult != null && geocodeResult.getGeocodeAddressList() != null && geocodeResult.getGeocodeAddressList().size() > 0) {
            double latitude = geocodeResult.getGeocodeAddressList().get(0).getLatLonPoint().getLatitude();
            double longitude = geocodeResult.getGeocodeAddressList().get(0).getLatLonPoint().getLongitude();
            BdpMap.GeocoderSearchedListener geocoderSearchedListener = this.onGeocoderSearcheListener;
            if (geocoderSearchedListener != null) {
                geocoderSearchedListener.onGeocoderSearchedListener(true, new BdpLatLng(latitude, longitude));
            }
        } else {
            this.onGeocoderSearcheListener.onGeocoderSearchedListener(false, new BdpLatLng(0.0d, 0.0d));
        }
        this.onGeocoderSearcheListener = null;
    }

    @Override // com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener
    public void onRegeocodeSearched(RegeocodeResult regeocodeResult, int i) {
        AppBrandLogger.d("TmaMapInstance", "onRegeocodeSearched ", Integer.valueOf(i));
        if (regeocodeResult != null && regeocodeResult.getRegeocodeAddress() != null) {
            BdpMap.RegeocodeSearchedListener regeocodeSearchedListener = this.onRegeocodeSearchListener;
            if (regeocodeSearchedListener != null) {
                regeocodeSearchedListener.onRegeocodeSearchedListener(true, regeocodeResult.getRegeocodeAddress().getFormatAddress(), regeocodeResult.getRegeocodeAddress().getStreetNumber().getStreet());
            }
        } else {
            this.onRegeocodeSearchListener.onRegeocodeSearchedListener(false, "", "");
        }
        this.onRegeocodeSearchListener = null;
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap
    public void searchRouteAndShowOverlay(BdpLatLng bdpLatLng, BdpLatLng bdpLatLng2, BdpMap.SearchRouteCompleteListener searchRouteCompleteListener) {
        this.searchRouteCompleteListener = searchRouteCompleteListener;
        this.mRouteSearch.calculateDriveRouteAsyn(new RouteSearch.DriveRouteQuery(new RouteSearch.FromAndTo(new LatLonPoint(bdpLatLng.latitude, bdpLatLng.longitude), new LatLonPoint(bdpLatLng2.latitude, bdpLatLng2.longitude)), 0, null, null, ""));
    }
}
