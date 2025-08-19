package com.bytedance.ies.xelement.overlay.ng;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter;

/* loaded from: classes46.dex */
public class LynxOverlayViewNG$$PropsSetter extends UIGroup$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        LynxOverlayViewNG lynxOverlayViewNG = (LynxOverlayViewNG) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1987814405:
                if (str.equals("always-show")) {
                    lynxOverlayViewNG.setAlwaysShow(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1648946227:
                if (str.equals("android-lazy-init-context")) {
                    lynxOverlayViewNG.setLazyInitContext(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1389050563:
                if (str.equals("events-pass-through")) {
                    lynxOverlayViewNG.setEventsPassThrough(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case -992853731:
                if (str.equals("ignore-focus")) {
                    lynxOverlayViewNG.setIgnoreFocus(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case -939362323:
                if (str.equals("cut-out-mode")) {
                    lynxOverlayViewNG.setCutOutMode(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -865043584:
                if (str.equals("android-set-soft-input-mode")) {
                    lynxOverlayViewNG.setAndroidSetSoftInputMode(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -402853108:
                if (str.equals("android-full-screen")) {
                    lynxOverlayViewNG.setFullScreen(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -243354428:
                if (str.equals("status-bar-translucent")) {
                    lynxOverlayViewNG.setStatusBarTranslucent(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 102865796:
                if (str.equals("level")) {
                    lynxOverlayViewNG.setLevel(stylesDiffMap.getInt(str, 1));
                    return;
                }
                break;
            case 272778088:
                if (str.equals("status-bar-translucent-style")) {
                    lynxOverlayViewNG.setStatusBarTranslucentStyle(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 466743410:
                if (str.equals("visible")) {
                    lynxOverlayViewNG.setVisible(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 509801442:
                if (str.equals("nest-scroll")) {
                    lynxOverlayViewNG.setNestScroll(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1290012751:
                if (str.equals("android-container-popup-tag")) {
                    lynxOverlayViewNG.setContainerPopupTag(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 2013950716:
                if (str.equals("android-native-event-pass")) {
                    lynxOverlayViewNG.setNativeEventPass(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
