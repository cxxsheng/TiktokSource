package com.lynx.tasm.behavior.shadow;

/* loaded from: classes46.dex */
public class MeasureResult {
    public float[] measureResult;

    public float getBaselineResult() {
        return this.measureResult[2];
    }

    public float getHeightResult() {
        return this.measureResult[1];
    }

    public float getWidthResult() {
        return this.measureResult[0];
    }

    public MeasureResult(float f, float f2) {
        this.measureResult = new float[]{f, f2, 0.0f};
    }

    public MeasureResult(float f, float f2, float f3) {
        this.measureResult = new float[]{f, f2, f3};
    }
}
