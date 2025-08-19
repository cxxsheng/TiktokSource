package com.lynx.xelement.input;

import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.LayoutNode;
import com.lynx.tasm.behavior.shadow.MeasureMode;
import com.lynx.tasm.behavior.shadow.MeasureOutput;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class LynxUIBaseInputShadowNode extends TextShadowNode {
    public int a;

    @LynxProp(name = "line-spacing")
    public final void setLineSpacingStr(Dynamic lineSpacing) {
        float fDipToPx;
        Intrinsics.checkNotNullParameter(lineSpacing, "lineSpacing");
        if (lineSpacing.getType() == ReadableType.String) {
            fDipToPx = UnitUtils.toPxWithDisplayMetrics(lineSpacing.asString(), 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, getContext().getScreenMetrics());
        } else if (lineSpacing.getType() != ReadableType.Number && lineSpacing.getType() != ReadableType.Int) {
            fDipToPx = 0.0f;
        } else {
            fDipToPx = PixelUtils.dipToPx(lineSpacing.asDouble());
        }
        setLineSpacing(fDipToPx);
    }

    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode
    public final long measure(LayoutNode node, float f, MeasureMode widthMode, float f2, MeasureMode heightMode) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(widthMode, "widthMode");
        Intrinsics.checkNotNullParameter(heightMode, "heightMode");
        if (heightMode == MeasureMode.UNDEFINED) {
            f2 = this.a;
        } else if (heightMode == MeasureMode.AT_MOST) {
            f2 = Math.min(this.a, f2);
        }
        return MeasureOutput.make(f, f2);
    }
}
