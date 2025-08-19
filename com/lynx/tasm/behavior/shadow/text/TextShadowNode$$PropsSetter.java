package com.lynx.tasm.behavior.shadow.text;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.ShadowNode;

/* loaded from: classes46.dex */
public class TextShadowNode$$PropsSetter extends BaseTextShadowNode$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode$$PropsSetter, com.lynx.tasm.behavior.shadow.ShadowNode$$PropsSetter, com.lynx.tasm.behavior.utils.ShadowNodeSetter
    public void setProperty(ShadowNode shadowNode, String str, StylesDiffMap stylesDiffMap) {
        TextShadowNode textShadowNode = (TextShadowNode) shadowNode;
        str.getClass();
        switch (str.hashCode()) {
            case -1801128308:
                if (str.equals("tail-color-convert")) {
                    textShadowNode.setEnableTailColorConvert(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1215680224:
                if (str.equals("line-height")) {
                    textShadowNode.setLineHeight(stylesDiffMap.getFloat(str, 1.0E21f));
                    return;
                }
                break;
            case -356469693:
                if (str.equals("-x-auto-font-size")) {
                    textShadowNode.setAutoFontSize(stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case 679001436:
                if (str.equals("enable-full-justify")) {
                    textShadowNode.setEnableFullJustify(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1381862785:
                if (str.equals("hyphens")) {
                    textShadowNode.setHyphen(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 1713623170:
                if (str.equals("text-single-line-vertical-align")) {
                    textShadowNode.setVerticalTextAlign(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 2010704238:
                if (str.equals("-x-auto-font-size-preset-sizes")) {
                    textShadowNode.setAutoFontSizePresetSizes(stylesDiffMap.getArray(str));
                    return;
                }
                break;
        }
        super.setProperty(shadowNode, str, stylesDiffMap);
    }
}
