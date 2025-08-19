package com.bytedance.android.lola;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes32.dex */
public class LolaCanvas$$MethodInvoker implements LynxUIMethodInvoker<LolaCanvas> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(LolaCanvas lolaCanvas, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -1813545045:
                if (str.equals("measureText")) {
                    lolaCanvas.measureText(readableMap, callback);
                    return;
                }
                break;
            case -1411068134:
                if (str.equals("append")) {
                    lolaCanvas.append(readableMap);
                    return;
                }
                break;
            case -527962973:
                if (str.equals("innerText")) {
                    lolaCanvas.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    lolaCanvas.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case 97532676:
                if (str.equals("flush")) {
                    lolaCanvas.flush(readableMap);
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    lolaCanvas.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    lolaCanvas.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    lolaCanvas.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    lolaCanvas.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    lolaCanvas.scrollIntoView(readableMap);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
