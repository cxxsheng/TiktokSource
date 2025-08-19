package com.ss.android.ugc.aweme.xsearch.searchlist;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.xsearch.base.list.SearchBaseList$$PropsSetter;

/* loaded from: classes46.dex */
public class XSearchList$$PropsSetter extends SearchBaseList$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.xsearch.base.list.SearchBaseList$$PropsSetter, com.lynx.tasm.behavior.ui.list.UIList$$PropsSetter, com.lynx.tasm.behavior.ui.list.AbsLynxList$$PropsSetter, com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) throws NumberFormatException {
        XSearchList xSearchList = (XSearchList) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1974030095:
                if (str.equals("android-scroll-left-fix")) {
                    xSearchList.setScrollLeftFix(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1383205240:
                if (str.equals("bounce")) {
                    xSearchList.bounceFromLynx(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1296109713:
                if (str.equals("anchortype")) {
                    xSearchList.anchorTypeFromLynx(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -684378151:
                if (str.equals("android-init-scroll-index-fix")) {
                    xSearchList.setInitScrollIndexFix(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -617682830:
                if (str.equals("android-inner-anchor-fix")) {
                    xSearchList.setInnerAnchorFix(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -291454661:
                if (str.equals("card-list")) {
                    xSearchList.cardListFromLynx(stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case -243422045:
                if (str.equals("anchormargin")) {
                    xSearchList.anchorMarginFromLynx(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 251563517:
                if (str.equals("android-invalidate-item-decorations")) {
                    xSearchList.setInvalidateItemDecorations(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 307450835:
                if (str.equals("no-scroll-when-find-fail")) {
                    xSearchList.setNoScrollWhenFindFail(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 607797809:
                if (str.equals("sessionid")) {
                    xSearchList.setSessionId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 986634541:
                if (str.equals("android-anchor-ignore-item-space")) {
                    xSearchList.setAnchorIgnoreItemSpace(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1088129037:
                if (str.equals("horizontalstyle")) {
                    xSearchList.horizontalStyleFromLynx(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 2044353683:
                if (str.equals("activearea")) {
                    xSearchList.activeAreaFromLynx(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
