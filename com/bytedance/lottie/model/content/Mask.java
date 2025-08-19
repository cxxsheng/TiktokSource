package com.bytedance.lottie.model.content;

import X.C2366771He4;
import X.C2366811He8;

/* loaded from: classes49.dex */
public final class Mask {
    public final MaskMode LIZ;
    public final C2366771He4 LIZIZ;
    public final C2366811He8 LIZJ;

    public enum MaskMode {
        MaskModeAdd,
        MaskModeSubtract,
        MaskModeIntersect
    }

    public Mask(MaskMode maskMode, C2366771He4 c2366771He4, C2366811He8 c2366811He8) {
        this.LIZ = maskMode;
        this.LIZIZ = c2366771He4;
        this.LIZJ = c2366811He8;
    }
}
