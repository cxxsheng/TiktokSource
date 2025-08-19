package com.bytedance.ies.xelement.viewpager.foldview;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;

/* loaded from: classes46.dex */
public class BaseLynxFoldView$$PropsSetter extends UISimpleView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        BaseLynxFoldView baseLynxFoldView = (BaseLynxFoldView) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1662739435:
                if (str.equals("compat-container-popup")) {
                    baseLynxFoldView.setCompatContainerPopup(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1221994365:
                if (str.equals("scroll-enable")) {
                    baseLynxFoldView.setScrollEnable(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case 1819831630:
                if (str.equals("granularity")) {
                    baseLynxFoldView.setGranularity(stylesDiffMap.getFloat(str, 0.01f));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
