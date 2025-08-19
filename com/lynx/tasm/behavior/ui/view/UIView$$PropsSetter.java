package com.lynx.tasm.behavior.ui.view;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;

/* loaded from: classes46.dex */
public class UIView$$PropsSetter extends UISimpleView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        UIView uIView = (UIView) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1389119727:
                if (str.equals("impression_id")) {
                    uIView.setImpressionId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -505576881:
                if (str.equals("copyable")) {
                    uIView.copyable(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -400775539:
                if (str.equals("blur-sampling")) {
                    uIView.setBlurSampling(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
