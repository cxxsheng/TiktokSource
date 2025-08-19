package com.bytedance.ies.xelement.input;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes46.dex */
public class LynxInputViewLegacy$$MethodInvoker implements LynxUIMethodInvoker<LynxInputViewLegacy> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(LynxInputViewLegacy lynxInputViewLegacy, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -1904435132:
                if (str.equals("controlKeyBoard")) {
                    lynxInputViewLegacy.controlKeyBoard(readableMap, callback);
                    return;
                }
                break;
            case -1725570346:
                if (str.equals("getSelection")) {
                    lynxInputViewLegacy.getSelection(callback);
                    return;
                }
                break;
            case -1148585618:
                if (str.equals("addText")) {
                    lynxInputViewLegacy.addText(readableMap, callback);
                    return;
                }
                break;
            case -906021636:
                if (str.equals("select")) {
                    lynxInputViewLegacy.select(callback);
                    return;
                }
                break;
            case -527962973:
                if (str.equals("innerText")) {
                    lynxInputViewLegacy.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    lynxInputViewLegacy.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case 3027047:
                if (str.equals("blur")) {
                    lynxInputViewLegacy.blur(callback);
                    return;
                }
                break;
            case 97604824:
                if (str.equals("focus")) {
                    lynxInputViewLegacy.focus(callback);
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    lynxInputViewLegacy.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    lynxInputViewLegacy.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 923542547:
                if (str.equals("setSelectionRange")) {
                    lynxInputViewLegacy.setSelectionRange(readableMap, callback);
                    return;
                }
                break;
            case 1194478112:
                if (str.equals("setInputFilter")) {
                    lynxInputViewLegacy.setInputFilter(readableMap);
                    return;
                }
                break;
            case 1212545271:
                if (str.equals("sendDelEvent")) {
                    lynxInputViewLegacy.sendDelEvent(readableMap, callback);
                    return;
                }
                break;
            case 1406685743:
                if (str.equals("setValue")) {
                    lynxInputViewLegacy.setValue(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    lynxInputViewLegacy.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    lynxInputViewLegacy.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    lynxInputViewLegacy.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
