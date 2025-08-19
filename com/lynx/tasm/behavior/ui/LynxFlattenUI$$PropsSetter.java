package com.lynx.tasm.behavior.ui;

import com.lynx.tasm.behavior.StylesDiffMap;

/* loaded from: classes32.dex */
public class LynxFlattenUI$$PropsSetter extends LynxBaseUI$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxFlattenUI lynxFlattenUI = (LynxFlattenUI) lynxBaseUI;
        str.getClass();
        if (!str.equals("opacity")) {
            if (!str.equals("transform")) {
                super.setProperty(lynxBaseUI, str, stylesDiffMap);
                return;
            } else {
                lynxFlattenUI.setTransform(stylesDiffMap.getArray(str));
                return;
            }
        }
        lynxFlattenUI.setAlpha(stylesDiffMap.getFloat(str, 1.0f));
    }
}
