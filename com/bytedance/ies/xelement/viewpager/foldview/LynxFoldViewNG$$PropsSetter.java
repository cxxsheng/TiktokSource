package com.bytedance.ies.xelement.viewpager.foldview;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;

/* loaded from: classes46.dex */
public class LynxFoldViewNG$$PropsSetter extends BaseLynxFoldView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.bytedance.ies.xelement.viewpager.foldview.BaseLynxFoldView$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxFoldViewNG lynxFoldViewNG = (LynxFoldViewNG) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -2081198901:
                if (str.equals("android-enable-touch-stop-fling")) {
                    lynxFoldViewNG.setEnableTouchStopFling(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case -1056707280:
                if (str.equals("toolbar-interaction-enable")) {
                    lynxFoldViewNG.setToolbarInteractionEnable(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case -295277545:
                if (str.equals("header-over-slot")) {
                    lynxFoldViewNG.setUnifiedHeaderOverSlot(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -183516802:
                if (str.equals("header-scrollview-enable")) {
                    lynxFoldViewNG.setHeaderScrollViewEnable(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 898500533:
                if (str.equals("android-header-over-slot")) {
                    lynxFoldViewNG.setAndroidHeaderOverSlot(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1619605242:
                if (str.equals("tab-movable-enable")) {
                    lynxFoldViewNG.setTabMovableEnable(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case 1719615942:
                if (str.equals("android-header-tap-slop")) {
                    lynxFoldViewNG.setAndroidHeaderTapSlop(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 2038700809:
                if (str.equals("android-nested-scroll-as-child")) {
                    lynxFoldViewNG.setNestedScrollAsChild(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
