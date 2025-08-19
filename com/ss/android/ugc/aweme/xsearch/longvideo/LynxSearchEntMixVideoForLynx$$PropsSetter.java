package com.ss.android.ugc.aweme.xsearch.longvideo;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI$$PropsSetter;

/* loaded from: classes16.dex */
public class LynxSearchEntMixVideoForLynx$$PropsSetter extends PreloadedLynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxSearchEntMixVideoForLynx lynxSearchEntMixVideoForLynx = (LynxSearchEntMixVideoForLynx) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1544438277:
                if (str.equals("episode")) {
                    lynxSearchEntMixVideoForLynx.setEpisodeModel(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1341577676:
                if (str.equals("start-position")) {
                    lynxSearchEntMixVideoForLynx.startPosition(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case -1114054308:
                if (str.equals("room-data")) {
                    lynxSearchEntMixVideoForLynx.setRoomModel(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -982450867:
                if (str.equals("poster")) {
                    lynxSearchEntMixVideoForLynx.poster(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -934531685:
                if (str.equals("repeat")) {
                    lynxSearchEntMixVideoForLynx.repeat(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -616396588:
                if (str.equals("loop-range")) {
                    lynxSearchEntMixVideoForLynx.setLoopRange(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -461461853:
                if (str.equals("aweme-model")) {
                    lynxSearchEntMixVideoForLynx.setAwemeModel(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 3363353:
                if (str.equals("mute")) {
                    lynxSearchEntMixVideoForLynx.mute(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 109641799:
                if (str.equals("speed")) {
                    lynxSearchEntMixVideoForLynx.speed(stylesDiffMap.getFloat(str, 0.0f));
                    return;
                }
                break;
            case 607797809:
                if (str.equals("sessionid")) {
                    lynxSearchEntMixVideoForLynx.setSessionId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 850708551:
                if (str.equals("log-extra")) {
                    lynxSearchEntMixVideoForLynx.logExtra(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 1065675907:
                if (str.equals("object-fit")) {
                    lynxSearchEntMixVideoForLynx.objectFit(stylesDiffMap.getString(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
