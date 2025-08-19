package com.tt.miniapp.video.feature.supplier;

import com.tt.miniapp.video.feature.FeatureContext;

/* loaded from: classes30.dex */
public interface IFeatureSupplier<T> {
    T get(FeatureContext featureContext);

    String getKey();
}
