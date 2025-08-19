package com.bytedance.ies.xelement.input;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;

/* loaded from: classes46.dex */
public class LynxInputView$$PropsSetter extends LynxBaseInputView$$PropsSetter {
    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) throws NoSuchMethodException, SecurityException {
        LynxInputView lynxInputView = (LynxInputView) lynxBaseUI;
        str.getClass();
        if (!str.equals("password")) {
            super.setProperty(lynxBaseUI, str, stylesDiffMap);
        } else {
            lynxInputView.setIsPassword(stylesDiffMap.getBoolean(str, false));
        }
    }
}
