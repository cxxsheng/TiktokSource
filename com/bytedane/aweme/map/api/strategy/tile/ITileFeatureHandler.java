package com.bytedane.aweme.map.api.strategy.tile;

import com.bytedane.aweme.map.api.data.SimpleLatLng;

/* loaded from: classes46.dex */
public interface ITileFeatureHandler<T> {
    T getData(SimpleLatLng simpleLatLng, SimpleLatLng simpleLatLng2, float f, int i, boolean z);

    void onDataClear();

    void onDataExpired(SimpleLatLng simpleLatLng, T t2);

    void onDataReady(SimpleLatLng simpleLatLng, float f, T t2, int i, boolean z);
}
