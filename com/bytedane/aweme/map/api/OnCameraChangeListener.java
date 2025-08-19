package com.bytedane.aweme.map.api;

import com.bytedane.aweme.map.api.data.SimpleLatLng;

/* loaded from: classes37.dex */
public interface OnCameraChangeListener {
    void onMove(SimpleLatLng simpleLatLng);

    void onMoveFinish(SimpleLatLng simpleLatLng);

    void onZoom(float f);

    void onZoomFinish(float f);
}
