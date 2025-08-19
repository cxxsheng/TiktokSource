package com.lynx.tasm.ui.image;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;

/* loaded from: classes32.dex */
public class UIFilterImage$$PropsSetter extends UIImage$$PropsSetter {
    @Override // com.lynx.tasm.ui.image.UIImage$$PropsSetter, com.lynx.tasm.behavior.ui.image.AbsUIImage$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        UIFilterImage uIFilterImage = (UIFilterImage) lynxBaseUI;
        str.getClass();
        if (!str.equals("drop-shadow")) {
            super.setProperty(lynxBaseUI, str, stylesDiffMap);
        } else {
            uIFilterImage.setDropShadow(stylesDiffMap.getString(str));
        }
    }
}
