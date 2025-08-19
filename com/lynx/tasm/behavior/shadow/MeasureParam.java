package com.lynx.tasm.behavior.shadow;

/* loaded from: classes46.dex */
public class MeasureParam {
    public float mHeight;
    public MeasureMode mHeightMode;
    public float mWidth;
    public MeasureMode mWidthMode;

    public MeasureParam() {
        MeasureMode measureMode = MeasureMode.UNDEFINED;
        this.mWidthMode = measureMode;
        this.mHeightMode = measureMode;
    }

    public void updateConstraints(float f, MeasureMode measureMode, float f2, MeasureMode measureMode2) {
        this.mWidth = f;
        this.mWidthMode = measureMode;
        this.mHeight = f2;
        this.mHeightMode = measureMode2;
    }
}
