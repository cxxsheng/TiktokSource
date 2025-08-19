package com.bytedance.ies.xelement.viewpager;

import com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager$$PropsSetter;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;

/* loaded from: classes46.dex */
public class LynxViewPager$$PropsSetter extends BaseLynxViewPager$$PropsSetter {
    @Override // com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) throws Throwable {
        LynxViewPager lynxViewPager = (LynxViewPager) lynxBaseUI;
        str.getClass();
        if (!str.equals("viewpager-dynamic")) {
            super.setProperty(lynxBaseUI, str, stylesDiffMap);
        } else {
            lynxViewPager.setViewPagerDynamic(stylesDiffMap.getBoolean(str, false));
        }
    }
}
