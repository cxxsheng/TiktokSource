package com.bytedance.map.api.model;

import java.util.List;

/* loaded from: classes49.dex */
public interface IPolygon {
    String getId();

    List<BDLatLng> getPoints();

    void remove();

    void setFillColor(int i);

    void setLineWidth(float f);

    void setStrokeColor(int i);

    void updatePoints(List<BDLatLng> list);
}
