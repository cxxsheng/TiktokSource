package com.bytedance.ies.xelement.text.inlinetext;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.InlineTextShadowNode$$PropsSetter;

/* loaded from: classes46.dex */
public class LynxInlineTextShadowNode$$PropsSetter extends InlineTextShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.text.InlineTextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public final void setProperty(ShadowNode shadowNode, String str, StylesDiffMap stylesDiffMap) {
        LynxInlineTextShadowNode lynxInlineTextShadowNode = (LynxInlineTextShadowNode) shadowNode;
        str.getClass();
        if (!str.equals("no-trim")) {
            super.setProperty(shadowNode, str, stylesDiffMap);
        } else {
            lynxInlineTextShadowNode.setNoTrim(stylesDiffMap.getBoolean(str, true));
        }
    }
}
