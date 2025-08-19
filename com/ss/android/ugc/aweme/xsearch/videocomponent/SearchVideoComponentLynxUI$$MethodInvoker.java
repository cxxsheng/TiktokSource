package com.ss.android.ugc.aweme.xsearch.videocomponent;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes32.dex */
public class SearchVideoComponentLynxUI$$MethodInvoker implements LynxUIMethodInvoker<SearchVideoComponentLynxUI> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(SearchVideoComponentLynxUI searchVideoComponentLynxUI, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -527962973:
                if (str.equals("innerText")) {
                    searchVideoComponentLynxUI.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    searchVideoComponentLynxUI.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case -21251332:
                if (str.equals("diggAnimate")) {
                    searchVideoComponentLynxUI.diggAnimate(readableMap);
                    return;
                }
                break;
            case 3443508:
                if (str.equals("play")) {
                    searchVideoComponentLynxUI.play();
                    return;
                }
                break;
            case 3526264:
                if (str.equals("seek")) {
                    searchVideoComponentLynxUI.seek(readableMap);
                    return;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    searchVideoComponentLynxUI.pause();
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    searchVideoComponentLynxUI.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    searchVideoComponentLynxUI.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    searchVideoComponentLynxUI.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    searchVideoComponentLynxUI.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    searchVideoComponentLynxUI.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
