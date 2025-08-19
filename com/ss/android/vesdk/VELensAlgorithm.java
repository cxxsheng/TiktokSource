package com.ss.android.vesdk;

import X.InterfaceC1759900vmz;
import com.ss.android.ttve.lensAlgorithm.VEBaseLensAlgorithmConfig;
import com.ss.android.ttve.lensAlgorithm.VEBaseLensResults;
import com.ss.android.ttve.nativePort.TELensAlgorithm;

/* loaded from: classes30.dex */
public class VELensAlgorithm {
    public TELensAlgorithm mLensHandle = new TELensAlgorithm();

    public int destroy() {
        return this.mLensHandle.LIZ();
    }

    public int init() {
        return this.mLensHandle.LIZJ();
    }

    public VEBaseLensResults getAlgorithmResults(VEBaseLensAlgorithmConfig vEBaseLensAlgorithmConfig, InterfaceC1759900vmz interfaceC1759900vmz) {
        VELensCallBacks vELensCallBacks = new VELensCallBacks();
        vELensCallBacks.setmLensStateListener(interfaceC1759900vmz);
        return this.mLensHandle.LIZIZ(vEBaseLensAlgorithmConfig, vELensCallBacks);
    }
}
