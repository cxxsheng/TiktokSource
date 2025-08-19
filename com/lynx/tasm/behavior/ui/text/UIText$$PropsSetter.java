package com.lynx.tasm.behavior.ui.text;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter;

/* loaded from: classes46.dex */
public class UIText$$PropsSetter extends UIGroup$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        UIText uIText = (UIText) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1157887457:
                if (str.equals("selection-handle-color")) {
                    uIText.setSelectionHandleColor(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case -1145258555:
                if (str.equals("selection-handle-size")) {
                    uIText.setSelectionHandleSize(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 263767276:
                if (str.equals("text-selection")) {
                    uIText.setEnableTextSelection(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 298809032:
                if (str.equals("custom-text-selection")) {
                    uIText.setCustomTextSelection(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 315007413:
                if (str.equals("accessibility-label")) {
                    uIText.setAccessibilityLabel(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 543207321:
                if (str.equals("custom-context-menu")) {
                    uIText.setCustomContextMenu(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1137695781:
                if (str.equals("selection-background-color")) {
                    uIText.setSelectionBackgroundColor(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
