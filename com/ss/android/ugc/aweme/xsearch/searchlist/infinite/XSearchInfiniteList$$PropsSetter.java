package com.ss.android.ugc.aweme.xsearch.searchlist.infinite;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList;
import com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList$$PropsSetter;

/* loaded from: classes46.dex */
public class XSearchInfiniteList$$PropsSetter extends XSearchList$$PropsSetter {
    @Override // com.ss.android.ugc.aweme.xsearch.searchlist.XSearchList$$PropsSetter, com.ss.android.ugc.aweme.xsearch.base.list.SearchBaseList$$PropsSetter, com.lynx.tasm.behavior.ui.list.UIList$$PropsSetter, com.lynx.tasm.behavior.ui.list.AbsLynxList$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) throws NumberFormatException {
        XSearchList xSearchList = (XSearchList) lynxBaseUI;
        str.getClass();
        if (!str.equals("horizontalstyle")) {
            super.setProperty(lynxBaseUI, str, stylesDiffMap);
        } else {
            xSearchList.horizontalStyleFromLynx(stylesDiffMap.getMap(str));
        }
    }
}
