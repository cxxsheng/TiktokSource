package com.bytedance.ies.xelement.webview.api;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;

/* loaded from: classes43.dex */
public class LynxWebView$$PropsSetter extends UISimpleView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxWebView lynxWebView = (LynxWebView) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -995427962:
                if (str.equals("params")) {
                    lynxWebView.setParams(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 114148:
                if (str.equals("src")) {
                    lynxWebView.setSrc(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1504731529:
                if (str.equals("enable-debug")) {
                    lynxWebView.setDebug(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1969817742:
                if (str.equals("webview-type")) {
                    lynxWebView.setWebViewType(stylesDiffMap.getString(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
