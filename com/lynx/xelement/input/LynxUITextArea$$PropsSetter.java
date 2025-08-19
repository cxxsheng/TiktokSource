package com.lynx.xelement.input;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;

/* loaded from: classes46.dex */
public class LynxUITextArea$$PropsSetter extends LynxUIBaseInput$$PropsSetter {
    @Override // com.lynx.xelement.input.LynxUIBaseInput$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxUITextArea lynxUITextArea = (LynxUITextArea) lynxBaseUI;
        str.getClass();
        if (!str.equals("maxlines")) {
            super.setProperty(lynxBaseUI, str, stylesDiffMap);
        } else {
            lynxUITextArea.setMaxLines(stylesDiffMap.getInt(str, 0));
        }
    }
}
