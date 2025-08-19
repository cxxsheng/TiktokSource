package com.bytedane.aweme.map.api.service;

import com.bytedane.aweme.map.api.data.SimpleLatLng;

/* loaded from: classes41.dex */
public interface CameraChangeListener {

    /* loaded from: classes38.dex */
    public static final class DefaultImpls {
        public static boolean getWithGcj02(CameraChangeListener cameraChangeListener) {
            return false;
        }
    }

    boolean getWithGcj02();

    void onMove(SimpleLatLng simpleLatLng);

    void onMoveFinish(SimpleLatLng simpleLatLng);

    void onZoom(float f);

    void onZoomFinish(float f);
}
