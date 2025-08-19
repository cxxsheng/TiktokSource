package com.ss.android.ugc.aweme.xsearch.stacklist;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;

/* loaded from: classes15.dex */
public class LynxSearchStack$$PropsSetter extends UISimpleView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxSearchStack lynxSearchStack = (LynxSearchStack) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1383205240:
                if (str.equals("bounce")) {
                    lynxSearchStack.bounceFromLynx(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1092586258:
                if (str.equals("noviceguidance")) {
                    lynxSearchStack.noviceGuidanceFromLynx(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 607797809:
                if (str.equals("sessionid")) {
                    lynxSearchStack.setSessionId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1088129037:
                if (str.equals("horizontalstyle")) {
                    lynxSearchStack.horizontalStyleFromLynx(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 1789770568:
                if (str.equals("datalist")) {
                    lynxSearchStack.bind(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 2019384140:
                if (str.equals("logextra")) {
                    lynxSearchStack.logExtraFromLynx(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
