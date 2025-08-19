package com.ss.android.ugc.aweme.xsearch.longvideo;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes32.dex */
public class LynxSearchEntMixVideoForLynx$$MethodInvoker implements LynxUIMethodInvoker<LynxSearchEntMixVideoForLynx> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(LynxSearchEntMixVideoForLynx lynxSearchEntMixVideoForLynx, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -527962973:
                if (str.equals("innerText")) {
                    lynxSearchEntMixVideoForLynx.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    lynxSearchEntMixVideoForLynx.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case 3443508:
                if (str.equals("play")) {
                    lynxSearchEntMixVideoForLynx.play();
                    return;
                }
                break;
            case 3526264:
                if (str.equals("seek")) {
                    lynxSearchEntMixVideoForLynx.seek(readableMap);
                    return;
                }
                break;
            case 3540994:
                if (str.equals("stop")) {
                    lynxSearchEntMixVideoForLynx.stop();
                    return;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    lynxSearchEntMixVideoForLynx.pause();
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    lynxSearchEntMixVideoForLynx.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    lynxSearchEntMixVideoForLynx.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    lynxSearchEntMixVideoForLynx.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    lynxSearchEntMixVideoForLynx.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    lynxSearchEntMixVideoForLynx.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
