package com.ss.android.ugc.aweme.search.vision.result.lynx;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;

/* loaded from: classes43.dex */
public class LynxPhotoSearchResult$$PropsSetter extends UISimpleView$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        Integer numValueOf;
        LynxPhotoSearchResult lynxPhotoSearchResult = (LynxPhotoSearchResult) lynxBaseUI;
        str.getClass();
        if (!str.equals("params")) {
            if (!str.equals("index")) {
                super.setProperty(lynxBaseUI, str, stylesDiffMap);
                return;
            }
            if (stylesDiffMap.isNull(str)) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(stylesDiffMap.getInt(str, 0));
            }
            lynxPhotoSearchResult.setIndex(numValueOf);
            return;
        }
        lynxPhotoSearchResult.setParam(stylesDiffMap.getMap(str));
    }
}
