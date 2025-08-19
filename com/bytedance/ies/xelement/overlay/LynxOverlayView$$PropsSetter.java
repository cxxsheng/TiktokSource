package com.bytedance.ies.xelement.overlay;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter;

/* loaded from: classes46.dex */
public class LynxOverlayView$$PropsSetter extends UIGroup$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        Boolean boolValueOf;
        LynxOverlayView lynxOverlayView = (LynxOverlayView) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1987814405:
                if (str.equals("always-show")) {
                    lynxOverlayView.setAlwaysShow(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1952821320:
                if (str.equals("overlay-id")) {
                    lynxOverlayView.setOverlayId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1389050563:
                if (str.equals("events-pass-through")) {
                    lynxOverlayView.setEventsPassThrough(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case -939362323:
                if (str.equals("cut-out-mode")) {
                    lynxOverlayView.setCutOutMode(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -865043584:
                if (str.equals("android-set-soft-input-mode")) {
                    lynxOverlayView.setAndroidSetSoftInputMode(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -243354428:
                if (str.equals("status-bar-translucent")) {
                    lynxOverlayView.setStatusBarTranslucent(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 272778088:
                if (str.equals("status-bar-translucent-style")) {
                    lynxOverlayView.setStatusBarTranslucentStyle(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 466743410:
                if (str.equals("visible")) {
                    lynxOverlayView.setVisible(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 1011660130:
                if (str.equals("compat-bounding-rect")) {
                    if (stylesDiffMap.isNull(str)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(stylesDiffMap.getBoolean(str, false));
                    }
                    lynxOverlayView.setShouldOffsetBoundingRect(boolValueOf);
                    return;
                }
                break;
            case 1330942754:
                if (str.equals("android-enable-accessibility")) {
                    lynxOverlayView.setEnableAccessibility(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1860950378:
                if (str.equals("full-screen")) {
                    lynxOverlayView.setFullScreen(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2013950716:
                if (str.equals("android-native-event-pass")) {
                    lynxOverlayView.setNativeEventPass(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
