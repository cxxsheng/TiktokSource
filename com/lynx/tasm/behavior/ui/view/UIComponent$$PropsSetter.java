package com.lynx.tasm.behavior.ui.view;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;

/* loaded from: classes46.dex */
public class UIComponent$$PropsSetter extends UIView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UIView$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        UIComponent uIComponent = (UIComponent) lynxBaseUI;
        str.getClass();
        if (!str.equals("z-index")) {
            if (!str.equals("item-key")) {
                super.setProperty(lynxBaseUI, str, stylesDiffMap);
                return;
            } else {
                uIComponent.setItemKey(stylesDiffMap.getString(str));
                return;
            }
        }
        uIComponent.setZIndex(stylesDiffMap.getInt(str, 0));
    }
}
