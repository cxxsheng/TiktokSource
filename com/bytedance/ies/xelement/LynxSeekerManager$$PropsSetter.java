package com.bytedance.ies.xelement;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes15.dex */
public class LynxSeekerManager$$PropsSetter extends LynxUI$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxSeekerManager lynxSeekerManager = (LynxSeekerManager) lynxBaseUI;
        str.getClass();
        if (!str.equals("duration")) {
            if (!str.equals("currentDuration")) {
                super.setProperty(lynxBaseUI, str, stylesDiffMap);
                return;
            } else {
                lynxSeekerManager.setProgress(stylesDiffMap.getInt(str, 0));
                return;
            }
        }
        lynxSeekerManager.setDuration(stylesDiffMap.getInt(str, 0));
    }
}
