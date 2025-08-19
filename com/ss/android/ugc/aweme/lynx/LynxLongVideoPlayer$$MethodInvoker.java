package com.ss.android.ugc.aweme.lynx;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes32.dex */
public class LynxLongVideoPlayer$$MethodInvoker implements LynxUIMethodInvoker<LynxLongVideoPlayer> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(LynxLongVideoPlayer lynxLongVideoPlayer, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -527962973:
                if (str.equals("innerText")) {
                    lynxLongVideoPlayer.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    lynxLongVideoPlayer.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case 3363353:
                if (str.equals("mute")) {
                    lynxLongVideoPlayer.mute(readableMap);
                    return;
                }
                break;
            case 3443508:
                if (str.equals("play")) {
                    lynxLongVideoPlayer.play();
                    return;
                }
                break;
            case 3526264:
                if (str.equals("seek")) {
                    lynxLongVideoPlayer.seek(readableMap);
                    return;
                }
                break;
            case 3540994:
                if (str.equals("stop")) {
                    lynxLongVideoPlayer.stop();
                    return;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    lynxLongVideoPlayer.pause();
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    lynxLongVideoPlayer.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    lynxLongVideoPlayer.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    lynxLongVideoPlayer.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    lynxLongVideoPlayer.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    lynxLongVideoPlayer.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
