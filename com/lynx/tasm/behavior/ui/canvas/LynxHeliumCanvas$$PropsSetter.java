package com.lynx.tasm.behavior.ui.canvas;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes16.dex */
public class LynxHeliumCanvas$$PropsSetter extends LynxUI$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxHeliumCanvas lynxHeliumCanvas = (LynxHeliumCanvas) lynxBaseUI;
        str.getClass();
        if (!str.equals("consume-android-events")) {
            super.setProperty(lynxBaseUI, str, stylesDiffMap);
        } else {
            lynxHeliumCanvas.setConsumeAllEvents(stylesDiffMap.getBoolean(str, false));
        }
    }
}
