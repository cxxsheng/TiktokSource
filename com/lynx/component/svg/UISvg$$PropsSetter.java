package com.lynx.component.svg;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes32.dex */
public class UISvg$$PropsSetter extends LynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        UISvg uISvg = (UISvg) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1556226078:
                if (str.equals("enable-serval-svg")) {
                    uISvg.setEnableServalSvg(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    uISvg.setSource(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 951530617:
                if (str.equals(MiPushMessage.KEY_CONTENT)) {
                    uISvg.setContent(stylesDiffMap.getString(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
