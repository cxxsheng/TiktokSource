package com.bytedance.ies.xelement.viewpager.childitem;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter;

/* loaded from: classes46.dex */
public class LynxFoldHeader$$PropsSetter extends UIGroup$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxFoldHeader lynxFoldHeader = (LynxFoldHeader) lynxBaseUI;
        str.getClass();
        if (!str.equals("android-consume-gesture")) {
            super.setProperty(lynxBaseUI, str, stylesDiffMap);
        } else {
            lynxFoldHeader.setHandleGesture(stylesDiffMap.getBoolean(str, false));
        }
    }
}
