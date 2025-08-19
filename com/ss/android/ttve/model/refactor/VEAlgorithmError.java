package com.ss.android.ttve.model.refactor;

import java.io.Serializable;

/* loaded from: classes53.dex */
public class VEAlgorithmError implements Serializable {
    public int[] algError;
    public int algErrorBit;
    public int befError;

    public VEAlgorithmError(int i, int[] iArr, int i2) {
        this.algErrorBit = i;
        this.algError = iArr;
        this.befError = i2;
    }
}
