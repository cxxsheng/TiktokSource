package com.ss.android.vesdk.lens;

import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.algorithm.IVEAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;

/* loaded from: classes30.dex */
public class VEBaseRecorderLensParams extends VEBaseAlgorithmParam {
    public int algorithmFlag;
    public boolean enable;
    public Object resultCallback;

    @Override // com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam, com.ss.android.vesdk.algorithm.IVEAlgorithmParam
    public IVEAlgorithmParam.Usage getUsage() {
        return IVEAlgorithmParam.Usage.LENS;
    }

    public VEBaseRecorderLensParams() {
        super(24, "LensAlgorithm", false);
        this.enable = true;
    }

    @Override // com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setInt("Usage", getUsage().ordinal());
        bundle.setInt("Flag", this.algorithmFlag);
        bundle.setBool("Enable", this.enable);
        bundle.setBool("EnableResult", true);
        return bundle;
    }
}
