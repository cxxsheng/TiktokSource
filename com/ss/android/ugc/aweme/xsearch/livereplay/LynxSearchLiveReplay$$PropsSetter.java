package com.ss.android.ugc.aweme.xsearch.livereplay;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI$$PropsSetter;

/* loaded from: classes16.dex */
public class LynxSearchLiveReplay$$PropsSetter extends PreloadedLynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxSearchLiveReplay lynxSearchLiveReplay = (LynxSearchLiveReplay) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1489589134:
                if (str.equals("objectfit")) {
                    lynxSearchLiveReplay.setObjectFit(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1344928661:
                if (str.equals("awemeindex")) {
                    lynxSearchLiveReplay.setAwemeIndex(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -934531685:
                if (str.equals("repeat")) {
                    lynxSearchLiveReplay.setRepeat(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -8575780:
                if (str.equals("iszoomingenabled")) {
                    lynxSearchLiveReplay.setZoomingEnable(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 607797809:
                if (str.equals("sessionid")) {
                    lynxSearchLiveReplay.setSessionId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 810277771:
                if (str.equals("startposition")) {
                    lynxSearchLiveReplay.setStartPosition(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 2019384140:
                if (str.equals("logextra")) {
                    lynxSearchLiveReplay.setLogExtra(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 2079481874:
                if (str.equals("btm_info")) {
                    lynxSearchLiveReplay.setBtmInfo(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
