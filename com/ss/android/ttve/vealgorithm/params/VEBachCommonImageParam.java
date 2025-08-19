package com.ss.android.ttve.vealgorithm.params;

import android.graphics.Bitmap;

/* loaded from: classes11.dex */
public class VEBachCommonImageParam extends VEAlgorithmParam {
    public Bitmap[] bitmaps;
    public int mattingOutType;
    public String outDir;
    public String path;
    public float reframeRatio;
    public int algorithmType = VEBachCommonImageType.VEBachAlgorithmTypeNone;
    public String configPath = "";

    public VEBachCommonImageParam() {
        this.type = VEAlgorithmType.VEAlgorithmTypeBachCommonImage;
    }
}
