package com.bytedance.ies.xelement.audiott;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;

/* loaded from: classes48.dex */
public class LynxAudioTTView$$PropsSetter extends UISimpleView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxAudioTTView lynxAudioTTView = (LynxAudioTTView) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1426991399:
                if (str.equals("enableasync")) {
                    lynxAudioTTView.setEnableAsync(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    lynxAudioTTView.setSrc(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    lynxAudioTTView.setLoop(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 570418373:
                if (str.equals("interval")) {
                    lynxAudioTTView.setUpdateInterval(stylesDiffMap.getInt(str, 0));
                    return;
                }
                break;
            case 795307910:
                if (str.equals("headers")) {
                    lynxAudioTTView.setHeaders(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    lynxAudioTTView.isAutoPlay(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2096002969:
                if (str.equals("pause-on-hide")) {
                    lynxAudioTTView.setPauseOnHide(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 2096812443:
                if (str.equals("playertype")) {
                    lynxAudioTTView.setPlayerType(stylesDiffMap.getString(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
