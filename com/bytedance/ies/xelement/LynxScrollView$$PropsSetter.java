package com.bytedance.ies.xelement;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll$$PropsSetter;

/* loaded from: classes46.dex */
public class LynxScrollView$$PropsSetter extends AbsLynxUIScroll$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.scroll.AbsLynxUIScroll$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxScrollView lynxScrollView = (LynxScrollView) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1826701651:
                if (str.equals("scroll-to-id")) {
                    lynxScrollView.scrollToId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1383205240:
                if (str.equals("bounce")) {
                    lynxScrollView.setBounces(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1138034670:
                if (str.equals("enable-load-more")) {
                    lynxScrollView.enableLoadMore(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
            case 363559068:
                if (str.equals("layout-direction")) {
                    lynxScrollView.setLayoutDirection(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 561570840:
                if (str.equals("overflow-text")) {
                    lynxScrollView.overflowText(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1292219859:
                if (str.equals("enable-custom-hittest")) {
                    lynxScrollView.setEnableCustomHittest(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1412362981:
                if (str.equals("android-unified-notify-item-changed")) {
                    lynxScrollView.setUnifiedNotifyItemChanged(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1448017537:
                if (str.equals("page-enable")) {
                    lynxScrollView.setPageEnable(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
