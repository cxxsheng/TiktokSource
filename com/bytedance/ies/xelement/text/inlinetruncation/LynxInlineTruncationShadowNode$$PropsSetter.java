package com.bytedance.ies.xelement.text.inlinetruncation;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode$$PropsSetter;

/* loaded from: classes46.dex */
public class LynxInlineTruncationShadowNode$$PropsSetter extends TextShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public final void setProperty(ShadowNode shadowNode, String str, StylesDiffMap stylesDiffMap) {
        LynxInlineTruncationShadowNode lynxInlineTruncationShadowNode = (LynxInlineTruncationShadowNode) shadowNode;
        str.getClass();
        if (!str.equals("stick")) {
            super.setProperty(shadowNode, str, stylesDiffMap);
        } else {
            lynxInlineTruncationShadowNode.setStick(stylesDiffMap.getBoolean(str, false));
        }
    }
}
