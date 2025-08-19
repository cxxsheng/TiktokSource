package com.ss.android.ugc.aweme.lynx;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes28.dex */
public class LynxLongVideoPlayer$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxLongVideoPlayer lynxLongVideoPlayer = (LynxLongVideoPlayer) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1489589134:
                if (str.equals("objectfit")) {
                    lynxLongVideoPlayer.setObjectFit(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1341204798:
                if (str.equals("awememodel")) {
                    lynxLongVideoPlayer.bindData(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -934531685:
                if (str.equals("repeat")) {
                    lynxLongVideoPlayer.setRepeat(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 104264043:
                if (str.equals("muted")) {
                    lynxLongVideoPlayer.setMuted(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 581647501:
                if (str.equals("isautoplay")) {
                    lynxLongVideoPlayer.setIsAutoPlay(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 810277771:
                if (str.equals("startposition")) {
                    lynxLongVideoPlayer.setStartPosition(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 2019384140:
                if (str.equals("logextra")) {
                    lynxLongVideoPlayer.setLogExtra(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
