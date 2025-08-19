package com.bytedane.aweme.map.api;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.bytedane.aweme.map.api.data.SimpleLatLng;

/* loaded from: classes41.dex */
public interface IMapHelper {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    IMarker addMarker(Bitmap bitmap, double d, double d2);

    void addOverlay(View view, SimpleLatLng simpleLatLng, Bitmap bitmap, OnMapInfoWindowClickListener onMapInfoWindowClickListener);

    void clear();

    void clearRouteOverlay();

    void enableRouteOverlay(boolean z);

    void getMapScreenShot(OnMapScreenShotListener onMapScreenShotListener);

    float getZoomBig();

    float getZoomSmall();

    void initRoutes(SimpleLatLng simpleLatLng, SimpleLatLng simpleLatLng2, RoutePlan routePlan, String str, OnRoutePlannedListener onRoutePlannedListener);

    void moveCameraTo(Bitmap bitmap, double d, double d2, float f, OnMarkerClickListener onMarkerClickListener);

    void moveCameraToBounds(double d, double d2, double d3, double d4);

    void moveCameraToBounds(double d, double d2, double d3, double d4, int i, int i2, int i3, int i4, int i5);

    void moveCameraToBounds(double d, double d2, double d3, double d4, int i, boolean z);

    void onCreate(Bundle bundle, OnMapReadyListener onMapReadyListener);

    void onDestroy();

    void onLowMemory();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onStart();

    void onStop();

    void removeMarker(IMarker iMarker);

    void setOnCameraChangeListener(OnCameraChangeListener onCameraChangeListener);

    void setOnMapClickListener(OnMapClickListener onMapClickListener);

    void setOnRouteDrawFinishListener(OnRouteDrawFinishListener onRouteDrawFinishListener);

    void switchRoute(RoutePlan routePlan, boolean z);
}
