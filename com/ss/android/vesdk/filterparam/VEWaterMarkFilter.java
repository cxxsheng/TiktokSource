package com.ss.android.vesdk.filterparam;

import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.VEWaterMarkPosition;

/* loaded from: classes19.dex */
public class VEWaterMarkFilter extends VEBaseFilterParam {
    public final VEWaterMarkPosition a = VEWaterMarkPosition.TL_BR;

    public VEWaterMarkFilter() {
        this.filterType = 5;
        this.filterName = "WaterMark";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public final TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setInt("Width", 0);
        bundle.setInt("Height", 0);
        bundle.setInt("xOffset", 0);
        bundle.setInt("yOffset", 0);
        bundle.setInt("Position", this.a.ordinal());
        bundle.setInt("Rotation", 0);
        return bundle;
    }
}
