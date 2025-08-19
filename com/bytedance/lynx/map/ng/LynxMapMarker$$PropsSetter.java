package com.bytedance.lynx.map.ng;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UIView$$PropsSetter;

/* loaded from: classes46.dex */
public class LynxMapMarker$$PropsSetter extends UIView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.view.UIView$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxMapMarker lynxMapMarker = (LynxMapMarker) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -2002209467:
                if (str.equals("android-enable-customized-view")) {
                    lynxMapMarker.setUseCustomizedView(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1764865924:
                if (str.equals("user-marker")) {
                    lynxMapMarker.setUserMarker(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1555043537:
                if (str.equals("annotation")) {
                    lynxMapMarker.setAnnotation(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
