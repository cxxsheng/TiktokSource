package com.ss.android.vesdk.algorithm;

import com.ss.android.ttve.nativePort.TEBundle;

/* loaded from: classes30.dex */
public final class VEFastCVAlgoParams extends VEBaseAlgorithmParam {
    public int LIZ;

    public VEFastCVAlgoParams() {
        super(20, "FastCV", false);
        this.LIZ = -1;
    }

    @Override // com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public final TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setInt("FastCVFlag", this.LIZ);
        return bundle;
    }
}
