package com.journeyapps.barcodescanner;

import X.C1775270wBm;
import com.google.zxing.Result;

/* loaded from: classes30.dex */
public class BarcodeResult {
    public final Result LIZ;
    public final C1775270wBm LIZIZ;

    public String getText() {
        return this.LIZ.getText();
    }

    public final String toString() {
        return this.LIZ.getText();
    }

    public BarcodeResult(Result result, C1775270wBm c1775270wBm) {
        this.LIZ = result;
        this.LIZIZ = c1775270wBm;
    }
}
