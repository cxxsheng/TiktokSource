package com.lynx.tasm.behavior.shadow;

import com.lynx.tasm.behavior.StylesDiffMap;

/* loaded from: classes46.dex */
public class NativeLayoutNodeRef$$PropsSetter extends ShadowNode$$PropsSetter {
    @Override // com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void setProperty(ShadowNode shadowNode, String str, StylesDiffMap stylesDiffMap) {
        NativeLayoutNodeRef nativeLayoutNodeRef = (NativeLayoutNodeRef) shadowNode;
        str.getClass();
        if (!str.equals("vertical-align")) {
            if (!str.equals("idSelector")) {
                super.setProperty(shadowNode, str, stylesDiffMap);
                return;
            } else {
                nativeLayoutNodeRef.setIdSelector(stylesDiffMap.getString(str));
                return;
            }
        }
        nativeLayoutNodeRef.setVerticalAlign(stylesDiffMap.getArray(str));
    }
}
