package com.bytedance.xelement.markdown;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter;

/* loaded from: classes46.dex */
public class MarkdownUI$$PropsSetter extends UIGroup$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        MarkdownUI markdownUI = (MarkdownUI) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1157887457:
                if (str.equals("selection-handle-color")) {
                    markdownUI.setSelectionHandleColor(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case -1145258555:
                if (str.equals("selection-handle-size")) {
                    markdownUI.setSelectionHandleSize(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case -412316625:
                if (str.equals("markdown-effect")) {
                    markdownUI.setMarkdownEffect(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 263767276:
                if (str.equals("text-selection")) {
                    markdownUI.setEnableTextSelection(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1137695781:
                if (str.equals("selection-background-color")) {
                    markdownUI.setSelectionBackgroundColor(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
