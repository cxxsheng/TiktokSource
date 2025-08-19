package com.ss.android.ugc.aweme.xsearch.longvideo;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI$$PropsSetter;

/* loaded from: classes15.dex */
public class LynxSearchLongVideoV2$$PropsSetter extends PreloadedLynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxSearchLongVideoV2 lynxSearchLongVideoV2 = (LynxSearchLongVideoV2) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1489589134:
                if (str.equals("objectfit")) {
                    lynxSearchLongVideoV2.setObjectFit(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1344928661:
                if (str.equals("awemeindex")) {
                    lynxSearchLongVideoV2.setAwemeIndex(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -934531685:
                if (str.equals("repeat")) {
                    lynxSearchLongVideoV2.setRepeat(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 104264043:
                if (str.equals("muted")) {
                    lynxSearchLongVideoV2.setMuted(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 581647501:
                if (str.equals("isautoplay")) {
                    lynxSearchLongVideoV2.setIsAutoPlay(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 607797809:
                if (str.equals("sessionid")) {
                    lynxSearchLongVideoV2.setSessionId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 810277771:
                if (str.equals("startposition")) {
                    lynxSearchLongVideoV2.setStartPosition(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 1355420059:
                if (str.equals("playbackRate")) {
                    lynxSearchLongVideoV2.setPlaybackRate(stylesDiffMap.getFloat(str, 0.0f));
                    return;
                }
                break;
            case 2019384140:
                if (str.equals("logextra")) {
                    lynxSearchLongVideoV2.setLogExtra(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 2079481874:
                if (str.equals("btm_info")) {
                    lynxSearchLongVideoV2.setBtmInfo(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
