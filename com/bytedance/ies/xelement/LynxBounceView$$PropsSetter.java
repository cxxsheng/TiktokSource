package com.bytedance.ies.xelement;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;

/* loaded from: classes46.dex */
public class LynxBounceView$$PropsSetter extends UISimpleView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxBounceView lynxBounceView = (LynxBounceView) lynxBaseUI;
        str.getClass();
        if (!str.equals("direction")) {
            super.setProperty(lynxBaseUI, str, stylesDiffMap);
        } else {
            lynxBounceView.setDirection(stylesDiffMap.getDynamic(str));
        }
    }
}
