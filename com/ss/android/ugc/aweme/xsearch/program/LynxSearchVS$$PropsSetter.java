package com.ss.android.ugc.aweme.xsearch.program;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;

/* loaded from: classes16.dex */
public class LynxSearchVS$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxSearchVS lynxSearchVS = (LynxSearchVS) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1489589134:
                if (str.equals("objectfit")) {
                    lynxSearchVS.setObjectFit(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1344928661:
                if (str.equals("awemeindex")) {
                    lynxSearchVS.setAwemeIndex(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -934531685:
                if (str.equals("repeat")) {
                    lynxSearchVS.setLoop(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 104264043:
                if (str.equals("muted")) {
                    lynxSearchVS.setMuted(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 607797809:
                if (str.equals("sessionid")) {
                    lynxSearchVS.setSessionId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 810277771:
                if (str.equals("startposition")) {
                    lynxSearchVS.setStartPosition(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    lynxSearchVS.setAutoPlay(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2019384140:
                if (str.equals("logextra")) {
                    lynxSearchVS.setLogExtra(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 2079481874:
                if (str.equals("btm_info")) {
                    lynxSearchVS.setBtmInfo(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
