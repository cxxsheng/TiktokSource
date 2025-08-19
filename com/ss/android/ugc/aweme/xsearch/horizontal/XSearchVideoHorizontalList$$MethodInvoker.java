package com.ss.android.ugc.aweme.xsearch.horizontal;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes32.dex */
public class XSearchVideoHorizontalList$$MethodInvoker implements LynxUIMethodInvoker<XSearchVideoHorizontalList> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(XSearchVideoHorizontalList xSearchVideoHorizontalList, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -527962973:
                if (str.equals("innerText")) {
                    xSearchVideoHorizontalList.innerText(readableMap, callback);
                    return;
                }
                break;
            case -367295114:
                if (str.equals("resignactive")) {
                    xSearchVideoHorizontalList.resignactive();
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    xSearchVideoHorizontalList.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    xSearchVideoHorizontalList.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    xSearchVideoHorizontalList.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 926134157:
                if (str.equals("becomeactive")) {
                    xSearchVideoHorizontalList.becomeactive();
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    xSearchVideoHorizontalList.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    xSearchVideoHorizontalList.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    xSearchVideoHorizontalList.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
