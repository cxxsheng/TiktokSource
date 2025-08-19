package com.bytedance.ies.xelement;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;

/* loaded from: classes46.dex */
public class LynxImpressionView$$PropsSetter extends UISimpleView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxImpressionView lynxImpressionView = (LynxImpressionView) lynxBaseUI;
        str.getClass();
        if (!str.equals("impression-percent")) {
            super.setProperty(lynxBaseUI, str, stylesDiffMap);
        } else {
            lynxImpressionView.impressionPercent(stylesDiffMap.getInt(str, 0));
        }
    }
}
