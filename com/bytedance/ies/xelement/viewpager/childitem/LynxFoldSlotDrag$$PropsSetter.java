package com.bytedance.ies.xelement.viewpager.childitem;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll$$PropsSetter;

/* loaded from: classes46.dex */
public class LynxFoldSlotDrag$$PropsSetter extends AbsLynxUIScroll$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxFoldSlotDrag lynxFoldSlotDrag = (LynxFoldSlotDrag) lynxBaseUI;
        str.getClass();
        if (!str.equals("enable-drag")) {
            super.setProperty(lynxBaseUI, str, stylesDiffMap);
        } else {
            lynxFoldSlotDrag.setEnableDrag(stylesDiffMap.getBoolean(str, true));
        }
    }
}
