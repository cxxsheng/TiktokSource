package com.ss.android.ttve.vealgorithm.params;

import java.util.ArrayList;

/* loaded from: classes19.dex */
public class VESmartCutResult extends VEAlgorithmResult {
    public ArrayList<VESmartCutResult_> resultList;

    /* loaded from: classes32.dex */
    public static class VESmartCutResult_ {
        public long beginTimeMs;
        public long endTimeMs;
        public String path;
        public long realDurationMs;
        public float rotateAngle;
        public int zoomEffect;
    }

    public VESmartCutResult() {
        this.type = VEAlgorithmType.VEAlgorithmTypeSmartCut;
    }

    /* loaded from: classes45.dex */
    public enum VESmartCutPhotoEffect {
        VESmartCutPhotoEffectZoomNone(0),
        VESmartCutPhotoEffectZoomIn(1),
        VESmartCutPhotoEffectZoomOut(2);

        public int value;

        VESmartCutPhotoEffect(int i) {
            this.value = i;
        }
    }
}
