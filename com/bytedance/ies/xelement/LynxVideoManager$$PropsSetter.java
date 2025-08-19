package com.bytedance.ies.xelement;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;

/* loaded from: classes48.dex */
public class LynxVideoManager$$PropsSetter extends UISimpleView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxVideoManager lynxVideoManager = (LynxVideoManager) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1664825047:
                if (str.equals("singleplayer")) {
                    lynxVideoManager.setSinglePlayer(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1596019157:
                if (str.equals("videowidth")) {
                    lynxVideoManager.setVideoWidth(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case -1531319052:
                if (str.equals("performanceLog")) {
                    lynxVideoManager.setPerformanceLog(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1489589134:
                if (str.equals("objectfit")) {
                    lynxVideoManager.setObjectFit(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -982450867:
                if (str.equals("poster")) {
                    lynxVideoManager.setPoster(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case -894681731:
                if (str.equals("__control")) {
                    lynxVideoManager.setControl(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -810883302:
                if (str.equals("volume")) {
                    lynxVideoManager.setVolume(stylesDiffMap.getFloat(str, 0.0f));
                    return;
                }
                break;
            case -318476791:
                if (str.equals("preload")) {
                    lynxVideoManager.setPreload(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    lynxVideoManager.setSrc(stylesDiffMap.getDynamic(str));
                    return;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    lynxVideoManager.setLoop(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 3493088:
                if (str.equals("rate")) {
                    lynxVideoManager.setRate(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 104264043:
                if (str.equals("muted")) {
                    lynxVideoManager.setMuted(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 139108611:
                if (str.equals("singleplayerscene")) {
                    lynxVideoManager.setSinglePlayerScene(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 269397981:
                if (str.equals("inittime")) {
                    lynxVideoManager.setInitTime(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 850708551:
                if (str.equals("log-extra")) {
                    lynxVideoManager.setLogExtra(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 894041755:
                if (str.equals("autolifecycle")) {
                    lynxVideoManager.setAutoLifecycle(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    lynxVideoManager.setAutoPlay(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1630018914:
                if (str.equals("videoheight")) {
                    lynxVideoManager.setVideoHeight(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 1933829272:
                if (str.equals("devicechangeaware")) {
                    lynxVideoManager.setDeviceChangeAware(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
