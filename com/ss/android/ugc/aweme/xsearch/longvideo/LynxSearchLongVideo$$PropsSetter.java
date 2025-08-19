package com.ss.android.ugc.aweme.xsearch.longvideo;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI$$PropsSetter;

/* loaded from: classes15.dex */
public class LynxSearchLongVideo$$PropsSetter extends PreloadedLynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxSearchLongVideo lynxSearchLongVideo = (LynxSearchLongVideo) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1895909857:
                if (str.equals("showguide")) {
                    lynxSearchLongVideo.setGuide(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1771858378:
                if (str.equals("long-aweme")) {
                    lynxSearchLongVideo.setLongAweme(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -1489589134:
                if (str.equals("objectfit")) {
                    lynxSearchLongVideo.setObjectFit(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1344928661:
                if (str.equals("awemeindex")) {
                    lynxSearchLongVideo.setAwemeIndex(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -982450867:
                if (str.equals("poster")) {
                    lynxSearchLongVideo.setPoster(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -934531685:
                if (str.equals("repeat")) {
                    lynxSearchLongVideo.setRepeat(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 113759:
                if (str.equals("seq")) {
                    lynxSearchLongVideo.setSeq(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 104264043:
                if (str.equals("muted")) {
                    lynxSearchLongVideo.setMuted(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 607797809:
                if (str.equals("sessionid")) {
                    lynxSearchLongVideo.setSessionId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1355420059:
                if (str.equals("playbackRate")) {
                    lynxSearchLongVideo.setPlaybackRate(stylesDiffMap.getFloat(str, 0.0f));
                    return;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    lynxSearchLongVideo.setAutoPlay(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1635795881:
                if (str.equals("showprogressbar")) {
                    lynxSearchLongVideo.setProgressBar(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2019384140:
                if (str.equals("logextra")) {
                    lynxSearchLongVideo.setLogExtra(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
