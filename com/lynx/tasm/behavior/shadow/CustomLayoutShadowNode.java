package com.lynx.tasm.behavior.shadow;

import com.lynx.tasm.behavior.LynxProp;

/* loaded from: classes46.dex */
public class CustomLayoutShadowNode extends ShadowNode {
    public boolean mCustomLayout;

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public boolean supportInlineView() {
        return true;
    }

    @LynxProp(name = "custom-layout")
    public void setCustomLayout(boolean z) {
        this.mCustomLayout = z;
    }

    public void alignNativeNode(AlignContext alignContext, AlignParam alignParam) {
        this.layoutNodeManager.alignNativeNode(getSignature(), alignParam.getTopOffset(), alignParam.getLeftOffset());
    }

    public MeasureResult measureNativeNode(MeasureContext measureContext, MeasureParam measureParam) {
        long jMeasureNativeNode = this.layoutNodeManager.measureNativeNode(getSignature(), measureParam.mWidth, measureParam.mWidthMode.intValue(), measureParam.mHeight, measureParam.mHeightMode.intValue(), measureContext.mFinalMeasure);
        return new MeasureResult(MeasureOutput.getWidth(jMeasureNativeNode), MeasureOutput.getHeight(jMeasureNativeNode));
    }
}
