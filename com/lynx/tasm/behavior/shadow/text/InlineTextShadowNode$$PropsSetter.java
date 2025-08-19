package com.lynx.tasm.behavior.shadow.text;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.ShadowNode;

/* loaded from: classes46.dex */
public class InlineTextShadowNode$$PropsSetter extends BaseTextShadowNode$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void setProperty(ShadowNode shadowNode, String str, StylesDiffMap stylesDiffMap) {
        InlineTextShadowNode inlineTextShadowNode = (InlineTextShadowNode) shadowNode;
        str.getClass();
        switch (str.hashCode()) {
            case -1820411228:
                if (str.equals("border-bottom-right-radius")) {
                    inlineTextShadowNode.setBorderRadius(3, stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case -1559879186:
                if (str.equals("vertical-align")) {
                    inlineTextShadowNode.setVerticalAlign(stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case -1032412580:
                if (str.equals("border-top-right-radius")) {
                    inlineTextShadowNode.setBorderRadius(2, stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case -20727064:
                if (str.equals("background-position")) {
                    inlineTextShadowNode.setBackgroundPosition(stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case 605322756:
                if (str.equals("background-color")) {
                    inlineTextShadowNode.setBackgroundColor(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 609634231:
                if (str.equals("border-bottom-left-radius")) {
                    inlineTextShadowNode.setBorderRadius(4, stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case 610793468:
                if (str.equals("background-image")) {
                    inlineTextShadowNode.setBackgroundImage(stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case 881039699:
                if (str.equals("border-radius")) {
                    inlineTextShadowNode.setBorderRadius(0, stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case 1266923840:
                if (str.equals("background-size")) {
                    inlineTextShadowNode.setBackgroundSize(stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case 1466337535:
                if (str.equals("border-top-left-radius")) {
                    inlineTextShadowNode.setBorderRadius(1, stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case 2005447450:
                if (str.equals("background-repeat")) {
                    inlineTextShadowNode.setBackgroundRepeat(stylesDiffMap.getArray(str));
                    return;
                }
                break;
        }
        super.setProperty(shadowNode, str, stylesDiffMap);
    }
}
