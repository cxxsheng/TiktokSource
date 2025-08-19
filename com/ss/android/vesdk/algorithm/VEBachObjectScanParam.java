package com.ss.android.vesdk.algorithm;

import com.ss.android.ttve.nativePort.TEBundle;

/* loaded from: classes30.dex */
public final class VEBachObjectScanParam extends VEBachAlgorithmParam {
    public int LJI;
    public final int LJII;
    public int LJIIIIZZ;
    public final int LJIIIZ;

    public VEBachObjectScanParam() {
        this(0);
    }

    @Override // com.ss.android.vesdk.algorithm.VEBachAlgorithmParam, com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public final TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setInt("ScanType", this.LJI);
        bundle.setInt("ObjectDetectIntervalTimeMs", this.LJII);
        bundle.setInt("MaxTrackNum", this.LJIIIIZZ);
        bundle.setInt("MaxObjectNum", this.LJIIIZ);
        return bundle;
    }

    public VEBachObjectScanParam(int i) {
        super(12, "ObjectScan");
        this.LJI = 2;
        this.LJII = 1000;
        this.LJIIIIZZ = 3;
        this.LJIIIZ = 3;
    }
}
