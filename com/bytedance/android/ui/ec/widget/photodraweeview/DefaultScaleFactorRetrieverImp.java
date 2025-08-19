package com.bytedance.android.ui.ec.widget.photodraweeview;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class DefaultScaleFactorRetrieverImp implements ScaleFactorRetriever {
    public final ZoomableControllerImp zc;

    public DefaultScaleFactorRetrieverImp(ZoomableControllerImp zc) {
        Intrinsics.checkNotNullParameter(zc, "zc");
        this.zc = zc;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ScaleFactorRetriever
    public float nextFactor(float f) {
        float maxScaleFactor = this.zc.getMaxScaleFactor();
        float minScaleFactor = this.zc.getMinScaleFactor();
        if (f >= (maxScaleFactor + minScaleFactor) / 2) {
            return minScaleFactor;
        }
        return maxScaleFactor;
    }
}
