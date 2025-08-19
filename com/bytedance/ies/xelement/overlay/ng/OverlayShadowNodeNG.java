package com.bytedance.ies.xelement.overlay.ng;

import android.util.DisplayMetrics;
import com.lynx.tasm.behavior.shadow.AlignContext;
import com.lynx.tasm.behavior.shadow.AlignParam;
import com.lynx.tasm.behavior.shadow.CustomMeasureFunc;
import com.lynx.tasm.behavior.shadow.MeasureContext;
import com.lynx.tasm.behavior.shadow.MeasureMode;
import com.lynx.tasm.behavior.shadow.MeasureParam;
import com.lynx.tasm.behavior.shadow.MeasureResult;
import com.lynx.tasm.behavior.shadow.NativeLayoutNodeRef;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.utils.DisplayMetricsHolder;

/* loaded from: classes46.dex */
public final class OverlayShadowNodeNG extends ShadowNode implements CustomMeasureFunc {
    public OverlayShadowNodeNG() {
        setCustomMeasureFunc(this);
    }

    @Override // com.lynx.tasm.behavior.shadow.CustomMeasureFunc
    public final void align(AlignParam alignParam, AlignContext alignContext) {
        if (getChildCount() > 0) {
            ShadowNode childAt = getChildAt(0);
            if (childAt instanceof NativeLayoutNodeRef) {
                ((NativeLayoutNodeRef) childAt).alignNativeNode(alignContext, new AlignParam());
            }
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.CustomMeasureFunc
    public final MeasureResult measure(MeasureParam measureParam, MeasureContext measureContext) {
        if (getChildCount() > 0) {
            ShadowNode childAt = getChildAt(0);
            if (childAt instanceof NativeLayoutNodeRef) {
                DisplayMetrics realScreenDisplayMetrics = DisplayMetricsHolder.getRealScreenDisplayMetrics(this.mContext);
                MeasureParam measureParam2 = new MeasureParam();
                measureParam2.mHeight = realScreenDisplayMetrics.heightPixels;
                measureParam2.mWidth = realScreenDisplayMetrics.widthPixels;
                MeasureMode measureMode = MeasureMode.EXACTLY;
                measureParam2.mWidthMode = measureMode;
                measureParam2.mHeightMode = measureMode;
                ((NativeLayoutNodeRef) childAt).measureNativeNode(measureContext, measureParam2);
                return new MeasureResult(0.0f, 0.0f);
            }
        }
        return new MeasureResult(0.0f, 0.0f);
    }
}
