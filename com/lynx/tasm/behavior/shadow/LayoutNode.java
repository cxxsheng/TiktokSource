package com.lynx.tasm.behavior.shadow;

import com.lynx.tasm.behavior.LayoutNodeManager;

/* loaded from: classes46.dex */
public class LayoutNode {
    public LayoutNodeManager layoutNodeManager;
    public long mBaseline;
    public CustomMeasureFunc mCustomMeasureFunc;
    public boolean mHasCustomMeasureFuncSet;
    public boolean mHasMeasureFucSet;
    public boolean mIsDirty;
    public MeasureFunc mMeasureFunc;
    public int mSignature;
    public Style mStyle;

    public void destroy() {
        this.layoutNodeManager = null;
    }

    public void onLayoutBefore() {
    }

    public void resetIsDirty() {
        this.mIsDirty = false;
    }

    public final int getSignature() {
        return this.mSignature;
    }

    public Style getStyle() {
        return this.mStyle;
    }

    public int getFlexDirection() {
        return this.layoutNodeManager.getFlexDirection(this.mSignature);
    }

    public float getHeight() {
        return this.layoutNodeManager.getHeight(this.mSignature);
    }

    public int[] getMargins() {
        return this.layoutNodeManager.getMargin(this.mSignature);
    }

    public int[] getPadding() {
        return this.layoutNodeManager.getPadding(this.mSignature);
    }

    public float getWidth() {
        return this.layoutNodeManager.getWidth(this.mSignature);
    }

    public void markDirty() {
        if (!this.mIsDirty) {
            this.mIsDirty = true;
            this.layoutNodeManager.markDirty(this.mSignature);
        }
    }

    public void align() {
        if (this.mCustomMeasureFunc != null) {
            this.mCustomMeasureFunc.align(new AlignParam(), new AlignContext());
        }
    }

    public boolean isDirty() {
        boolean z = this.mIsDirty;
        if (z) {
            return z;
        }
        if (this.layoutNodeManager.isDirty(this.mSignature)) {
            this.mIsDirty = true;
        }
        return this.mIsDirty;
    }

    public void setLayoutNodeManager(LayoutNodeManager layoutNodeManager) {
        this.layoutNodeManager = layoutNodeManager;
    }

    public void setSignature(int i) {
        this.mSignature = i;
    }

    public void setCustomMeasureFunc(CustomMeasureFunc customMeasureFunc) {
        this.mCustomMeasureFunc = customMeasureFunc;
        LayoutNodeManager layoutNodeManager = this.layoutNodeManager;
        if (layoutNodeManager != null) {
            this.mHasCustomMeasureFuncSet = true;
            layoutNodeManager.setMeasureFunc(this.mSignature, this);
        }
    }

    public void setMeasureFunc(MeasureFunc measureFunc) {
        this.mMeasureFunc = measureFunc;
        LayoutNodeManager layoutNodeManager = this.layoutNodeManager;
        if (layoutNodeManager != null) {
            this.mHasMeasureFucSet = true;
            layoutNodeManager.setMeasureFunc(this.mSignature, this);
        }
    }

    public void attachNativePtr(long j) {
        CustomMeasureFunc customMeasureFunc;
        MeasureFunc measureFunc;
        this.mStyle = new Style(this);
        if (!this.mHasMeasureFucSet && (measureFunc = this.mMeasureFunc) != null) {
            setMeasureFunc(measureFunc);
        } else {
            if (this.mHasCustomMeasureFuncSet || (customMeasureFunc = this.mCustomMeasureFunc) == null) {
                return;
            }
            setCustomMeasureFunc(customMeasureFunc);
        }
    }

    public void onLayout(int i, int i2, int i3, int i4) {
        this.mIsDirty = false;
    }

    public float[] measure(float f, int i, float f2, int i2, boolean z) {
        float[] fArr = new float[3];
        MeasureFunc measureFunc = this.mMeasureFunc;
        if (measureFunc != null) {
            long jMeasure = measureFunc.measure(this, f, MeasureMode.fromInt(i), f2, MeasureMode.fromInt(i2));
            fArr[0] = MeasureOutput.getWidth(jMeasure);
            fArr[1] = MeasureOutput.getHeight(jMeasure);
            fArr[2] = this.mBaseline;
        } else if (this.mCustomMeasureFunc != null) {
            MeasureContext measureContext = new MeasureContext(z);
            MeasureParam measureParam = new MeasureParam();
            measureParam.updateConstraints(f, MeasureMode.fromInt(i), f2, MeasureMode.fromInt(i2));
            MeasureResult measureResultMeasure = this.mCustomMeasureFunc.measure(measureParam, measureContext);
            fArr[0] = measureResultMeasure.getWidthResult();
            fArr[1] = measureResultMeasure.getHeightResult();
            fArr[2] = measureResultMeasure.getBaselineResult();
            return fArr;
        }
        return fArr;
    }
}
