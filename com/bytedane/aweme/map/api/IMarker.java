package com.bytedane.aweme.map.api;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import com.bytedane.aweme.map.api.data.SimpleLatLng;
import com.bytedane.aweme.map.api.service.MarkerClickListener;

/* loaded from: classes38.dex */
public interface IMarker {
    void addClickListener(MarkerClickListener markerClickListener);

    void destroy();

    Object getData();

    double getLat();

    double getLng();

    MarkerClickListener getMarkerClickListener();

    boolean getVisible();

    Rect getVisibleRect();

    float getZIndex();

    void setAlpha(float f);

    void setAnchor(float f, float f2);

    void setClickable(boolean z);

    void setData(Object obj);

    void setMarkerClickListener(MarkerClickListener markerClickListener);

    void setPosition(SimpleLatLng simpleLatLng);

    void setRotateAngle(float f);

    void setVisible(boolean z);

    void setVisible(boolean z, boolean z2);

    void setZIndex(float f);

    void startAnimation(Object obj);

    void updateMarkerIcon(Bitmap bitmap);

    void updateMarkerIcon(View view);
}
