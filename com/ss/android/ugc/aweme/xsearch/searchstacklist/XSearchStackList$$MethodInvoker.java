package com.ss.android.ugc.aweme.xsearch.searchstacklist;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes46.dex */
public class XSearchStackList$$MethodInvoker implements LynxUIMethodInvoker<XSearchStackList> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(XSearchStackList xSearchStackList, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -980170895:
                if (str.equals("scrollToPosition")) {
                    xSearchStackList.scrollToPosition(readableMap, callback);
                    return;
                }
                break;
            case -527962973:
                if (str.equals("innerText")) {
                    xSearchStackList.innerText(readableMap, callback);
                    return;
                }
                break;
            case -402165756:
                if (str.equals("scrollBy")) {
                    xSearchStackList.scrollBy(readableMap, callback);
                    return;
                }
                break;
            case -398364324:
                if (str.equals("autoScroll")) {
                    xSearchStackList.autoScroll(readableMap, callback);
                    return;
                }
                break;
            case -367295114:
                if (str.equals("resignactive")) {
                    xSearchStackList.resignactive();
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    xSearchStackList.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case -284097454:
                if (str.equals("initCache")) {
                    xSearchStackList.initCache();
                    return;
                }
                break;
            case -231782127:
                if (str.equals("getScrollInfo")) {
                    xSearchStackList.getScrollInfo(callback);
                    return;
                }
                break;
            case -142621742:
                if (str.equals("removeStickyView")) {
                    xSearchStackList.removeStickyView();
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    xSearchStackList.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    xSearchStackList.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 926134157:
                if (str.equals("becomeactive")) {
                    xSearchStackList.becomeactive();
                    return;
                }
                break;
            case 1363070069:
                if (str.equals("getVisibleCells")) {
                    xSearchStackList.getVisibleCells(callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    xSearchStackList.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    xSearchStackList.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    xSearchStackList.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
            case 1943287754:
                if (str.equals("scrolltoindex")) {
                    xSearchStackList.scrolltoindex(readableMap);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
