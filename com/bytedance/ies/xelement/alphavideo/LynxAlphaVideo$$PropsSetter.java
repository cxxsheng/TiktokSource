package com.bytedance.ies.xelement.alphavideo;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;

/* loaded from: classes48.dex */
public class LynxAlphaVideo$$PropsSetter extends UISimpleView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxAlphaVideo lynxAlphaVideo = (LynxAlphaVideo) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -2133601602:
                if (str.equals("keep-last-frame")) {
                    lynxAlphaVideo.setKeepLastFrame(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -982450867:
                if (str.equals("poster")) {
                    lynxAlphaVideo.setPoster(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -317044449:
                if (str.equals("frame-hold")) {
                    lynxAlphaVideo.setFrameHold(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    lynxAlphaVideo.setSrc(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    lynxAlphaVideo.setLoop(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 838895478:
                if (str.equals("last-frame")) {
                    lynxAlphaVideo.setLastFrame(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1026299997:
                if (str.equals("android-ignore-attach-status")) {
                    lynxAlphaVideo.setAndroidIgnoreAttachStatus(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    lynxAlphaVideo.setAutoPlay(stylesDiffMap.getBoolean(str, true));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
