package com.bytedance.map.api.model;

import android.graphics.Bitmap;
import java.util.List;

/* loaded from: classes49.dex */
public interface IPolyline {
    String getId();

    void remove();

    void setAlpha(float f);

    void setColor(int i);

    void setCustomTexture(Bitmap bitmap);

    void setDottedLine(boolean z);

    void setPoints(List<BDLatLng> list);

    void setWidth(float f);

    void setZIndex(float f);
}
