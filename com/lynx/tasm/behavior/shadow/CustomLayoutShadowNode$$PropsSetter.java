package com.lynx.tasm.behavior.shadow;

import com.lynx.tasm.behavior.StylesDiffMap;

/* loaded from: classes46.dex */
public class CustomLayoutShadowNode$$PropsSetter extends ShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void setProperty(ShadowNode shadowNode, String str, StylesDiffMap stylesDiffMap) {
        CustomLayoutShadowNode customLayoutShadowNode = (CustomLayoutShadowNode) shadowNode;
        str.getClass();
        if (!str.equals("custom-layout")) {
            super.setProperty(shadowNode, str, stylesDiffMap);
        } else {
            customLayoutShadowNode.setCustomLayout(stylesDiffMap.getBoolean(str, false));
        }
    }
}
