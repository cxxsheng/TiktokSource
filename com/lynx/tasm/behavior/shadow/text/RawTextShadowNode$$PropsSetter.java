package com.lynx.tasm.behavior.shadow.text;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter;

/* loaded from: classes46.dex */
public class RawTextShadowNode$$PropsSetter extends ShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void setProperty(ShadowNode shadowNode, String str, StylesDiffMap stylesDiffMap) {
        RawTextShadowNode rawTextShadowNode = (RawTextShadowNode) shadowNode;
        str.getClass();
        if (!str.equals("pseudo")) {
            if (!str.equals("text")) {
                super.setProperty(shadowNode, str, stylesDiffMap);
                return;
            } else {
                rawTextShadowNode.setText(stylesDiffMap.getDynamic(str));
                return;
            }
        }
        rawTextShadowNode.setPsuedo(stylesDiffMap.getBoolean(str, false));
    }
}
