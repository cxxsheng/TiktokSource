package com.ss.android.vesdk.algorithm;

import android.graphics.Bitmap;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.VESize;

/* loaded from: classes30.dex */
public class VEBachAlgorithmParam extends VEBaseAlgorithmParam {
    public String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public VESize LJ;
    public boolean LJFF;
    public String algorithmConfig;
    public Bitmap bitmap;

    public VEBachAlgorithmParam() {
        this(8, "Bach");
    }

    @Override // com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setString("algorithmConfig", this.algorithmConfig);
        bundle.setBool("isScanAsync", this.LIZLLL);
        VESize vESize = this.LJ;
        if (vESize != null) {
            bundle.setInt("ScanWidth", vESize.width);
            bundle.setInt("ScanHeight", this.LJ.height);
        }
        return bundle;
    }

    public VEBachAlgorithmParam(int i, String str) {
        super(i, str, false);
        this.LIZLLL = true;
    }
}
