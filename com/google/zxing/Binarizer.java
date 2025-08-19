package com.google.zxing;

import X.C1779130wI0;
import com.google.zxing.common.BitMatrix;

/* loaded from: classes30.dex */
public abstract class Binarizer {
    public final LuminanceSource LIZ;

    public abstract BitMatrix LIZ();

    public abstract C1779130wI0 LIZIZ(int i, C1779130wI0 c1779130wI0);

    public Binarizer(LuminanceSource luminanceSource) {
        this.LIZ = luminanceSource;
    }
}
