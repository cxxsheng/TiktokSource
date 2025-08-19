package com.ss.android.ugc.aweme.xsearch.searchlist.infinite;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes46.dex */
public class XSearchInfiniteList$$MethodInvoker implements LynxUIMethodInvoker<XSearchInfiniteList> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(XSearchInfiniteList xSearchInfiniteList, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -980170895:
                if (str.equals("scrollToPosition")) {
                    xSearchInfiniteList.scrollToPosition(readableMap, callback);
                    return;
                }
                break;
            case -527962973:
                if (str.equals("innerText")) {
                    xSearchInfiniteList.innerText(readableMap, callback);
                    return;
                }
                break;
            case -402165756:
                if (str.equals("scrollBy")) {
                    xSearchInfiniteList.scrollBy(readableMap, callback);
                    return;
                }
                break;
            case -398364324:
                if (str.equals("autoScroll")) {
                    xSearchInfiniteList.autoScroll(readableMap, callback);
                    return;
                }
                break;
            case -367295114:
                if (str.equals("resignactive")) {
                    xSearchInfiniteList.resignactive();
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    xSearchInfiniteList.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case -284097454:
                if (str.equals("initCache")) {
                    xSearchInfiniteList.initCache();
                    return;
                }
                break;
            case -231782127:
                if (str.equals("getScrollInfo")) {
                    xSearchInfiniteList.getScrollInfo(callback);
                    return;
                }
                break;
            case -142621742:
                if (str.equals("removeStickyView")) {
                    xSearchInfiniteList.removeStickyView();
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    xSearchInfiniteList.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    xSearchInfiniteList.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 926134157:
                if (str.equals("becomeactive")) {
                    xSearchInfiniteList.becomeactive();
                    return;
                }
                break;
            case 1363070069:
                if (str.equals("getVisibleCells")) {
                    xSearchInfiniteList.getVisibleCells(callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    xSearchInfiniteList.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    xSearchInfiniteList.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    xSearchInfiniteList.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
            case 1943287754:
                if (str.equals("scrolltoindex")) {
                    xSearchInfiniteList.scrolltoindex(readableMap);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
