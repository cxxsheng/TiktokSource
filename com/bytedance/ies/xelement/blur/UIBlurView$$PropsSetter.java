package com.bytedance.ies.xelement.blur;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UIView$$PropsSetter;

/* loaded from: classes46.dex */
public class UIBlurView$$PropsSetter extends UIView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UIView$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        UIBlurView uIBlurView = (UIBlurView) lynxBaseUI;
        str.getClass();
        if (!str.equals("enable-auto-blur")) {
            if (!str.equals("blur-radius")) {
                super.setProperty(lynxBaseUI, str, stylesDiffMap);
                return;
            } else {
                uIBlurView.setBlurRadius(stylesDiffMap.getString(str));
                return;
            }
        }
        uIBlurView.setEnableAutoBlur(stylesDiffMap.getBoolean(str, true));
    }
}
