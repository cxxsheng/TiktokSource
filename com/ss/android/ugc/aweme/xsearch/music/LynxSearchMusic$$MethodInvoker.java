package com.ss.android.ugc.aweme.xsearch.music;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes46.dex */
public class LynxSearchMusic$$MethodInvoker implements LynxUIMethodInvoker<LynxSearchMusic> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(LynxSearchMusic lynxSearchMusic, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -643112076:
                if (str.equals("loadmorecomplete")) {
                    lynxSearchMusic.loadmorecomplete(readableMap);
                    return;
                }
                break;
            case -527962973:
                if (str.equals("innerText")) {
                    lynxSearchMusic.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    lynxSearchMusic.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case -88390720:
                if (str.equals("changecollectionstatus")) {
                    lynxSearchMusic.changecollectionstatus(readableMap);
                    return;
                }
                break;
            case 3443508:
                if (str.equals("play")) {
                    lynxSearchMusic.play(readableMap);
                    return;
                }
                break;
            case 3526264:
                if (str.equals("seek")) {
                    lynxSearchMusic.seek(readableMap);
                    return;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    lynxSearchMusic.pause();
                    return;
                }
                break;
            case 119410436:
                if (str.equals("opensearchmusicdetail")) {
                    lynxSearchMusic.opensearchmusicdetail(readableMap);
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    lynxSearchMusic.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 504555610:
                if (str.equals("loadlyrics")) {
                    lynxSearchMusic.loadlyrics(readableMap);
                    return;
                }
                break;
            case 511966533:
                if (str.equals("changebackgroundcolor")) {
                    lynxSearchMusic.changebackgroundcolor(readableMap);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    lynxSearchMusic.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    lynxSearchMusic.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    lynxSearchMusic.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    lynxSearchMusic.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
