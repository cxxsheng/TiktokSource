package com.ss.android.ugc.aweme.xsearch.video;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes32.dex */
public class LynxSearchVideo$$MethodInvoker implements LynxUIMethodInvoker<LynxSearchVideo> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(LynxSearchVideo lynxSearchVideo, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -527962973:
                if (str.equals("innerText")) {
                    lynxSearchVideo.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    lynxSearchVideo.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case -21251332:
                if (str.equals("diggAnimate")) {
                    lynxSearchVideo.diggAnimate(readableMap);
                    return;
                }
                break;
            case 3443508:
                if (str.equals("play")) {
                    lynxSearchVideo.play();
                    return;
                }
                break;
            case 3526264:
                if (str.equals("seek")) {
                    lynxSearchVideo.seek(readableMap);
                    return;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    lynxSearchVideo.pause();
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    lynxSearchVideo.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    lynxSearchVideo.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    lynxSearchVideo.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    lynxSearchVideo.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    lynxSearchVideo.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
