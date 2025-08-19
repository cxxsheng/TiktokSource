package com.bytedance.ies.xelement.viewpager.viewpager;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;

/* loaded from: classes46.dex */
public class LynxViewPagerNG$$PropsSetter extends BaseLynxViewPager$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) throws Throwable {
        LynxViewPagerNG lynxViewPagerNG = (LynxViewPagerNG) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -2087292118:
                if (str.equals("android-force-can-scroll")) {
                    lynxViewPagerNG.setForceCanScroll(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1926922070:
                if (str.equals("initial-select-index")) {
                    lynxViewPagerNG.setInitialSelect(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case -1705023195:
                if (str.equals("page-change-animation")) {
                    lynxViewPagerNG.setPageChangeAnimation(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1504749759:
                if (str.equals("android-always-overscroll")) {
                    lynxViewPagerNG.setAndroidAlwaysOverscroll(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -169901481:
                if (str.equals("enable-scroll")) {
                    lynxViewPagerNG.setEnableScroll(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 504748326:
                if (str.equals("single-page-touch")) {
                    lynxViewPagerNG.setSinglePageTouch(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2126196810:
                if (str.equals("android-distinguish-swipe-tap")) {
                    lynxViewPagerNG.setDistinguishSwipeTap(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
