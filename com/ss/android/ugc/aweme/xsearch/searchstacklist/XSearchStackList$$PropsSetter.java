package com.ss.android.ugc.aweme.xsearch.searchstacklist;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.xsearch.base.list.SearchBaseList$$PropsSetter;

/* loaded from: classes46.dex */
public class XSearchStackList$$PropsSetter extends SearchBaseList$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.xsearch.base.list.SearchBaseList$$PropsSetter, com.lynx.tasm.behavior.ui.list.UIList$$PropsSetter, com.lynx.tasm.behavior.ui.list.AbsLynxList$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) throws NumberFormatException {
        XSearchStackList xSearchStackList = (XSearchStackList) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1383205240:
                if (str.equals("bounce")) {
                    xSearchStackList.bounceFromLynx(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1092586258:
                if (str.equals("noviceguidance")) {
                    xSearchStackList.noviceGuidanceFromLynx(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 607797809:
                if (str.equals("sessionid")) {
                    xSearchStackList.setSessionId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1088129037:
                if (str.equals("horizontalstyle")) {
                    xSearchStackList.horizontalStyleFromLynx(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
