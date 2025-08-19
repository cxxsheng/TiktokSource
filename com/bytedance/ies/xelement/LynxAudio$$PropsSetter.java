package com.bytedance.ies.xelement;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;

/* loaded from: classes48.dex */
public class LynxAudio$$PropsSetter extends UISimpleView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxAudio lynxAudio = (LynxAudio) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1669980826:
                if (str.equals("nativecontrol")) {
                    lynxAudio.setSupportNativeControl(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    lynxAudio.setSrc(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 3322014:
                if (str.equals("list")) {
                    lynxAudio.setList(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    lynxAudio.setLoop(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1197813673:
                if (str.equals("nativeplugins")) {
                    lynxAudio.setNativePlugins(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    lynxAudio.isAutoPlay(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1629011506:
                if (str.equals("focusable")) {
                    lynxAudio.setSupportFocusable(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2095859131:
                if (str.equals("playerType")) {
                    lynxAudio.setPlayerType(stylesDiffMap.getString(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
