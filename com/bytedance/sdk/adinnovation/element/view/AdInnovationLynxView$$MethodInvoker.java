package com.bytedance.sdk.adinnovation.element.view;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes46.dex */
public class AdInnovationLynxView$$MethodInvoker implements LynxUIMethodInvoker<AdInnovationLynxView> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(AdInnovationLynxView adInnovationLynxView, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -1877495834:
                if (str.equals("viewPositionChanged")) {
                    adInnovationLynxView.viewPositionChanged(readableMap, callback);
                    return;
                }
                break;
            case -1411068523:
                if (str.equals("appear")) {
                    adInnovationLynxView.appear();
                    return;
                }
                break;
            case -1407966331:
                if (str.equals("setupInnovationAd")) {
                    adInnovationLynxView.setupInnovationAd(readableMap, callback);
                    return;
                }
                break;
            case -1217487446:
                if (str.equals("hidden")) {
                    adInnovationLynxView.hidden(readableMap, callback);
                    return;
                }
                break;
            case -1093854269:
                if (str.equals("disAppear")) {
                    adInnovationLynxView.disAppear();
                    return;
                }
                break;
            case -978065226:
                if (str.equals("downloadResource")) {
                    adInnovationLynxView.downloadResource(readableMap, callback);
                    return;
                }
                break;
            case -527962973:
                if (str.equals("innerText")) {
                    adInnovationLynxView.innerText(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    adInnovationLynxView.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case 100751470:
                if (str.equals("loadInnovationAd")) {
                    adInnovationLynxView.loadInnovationAd();
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    adInnovationLynxView.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    adInnovationLynxView.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 863949755:
                if (str.equals("registerSafeAreaList")) {
                    adInnovationLynxView.registerSafeAreaList(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    adInnovationLynxView.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1557370132:
                if (str.equals("destory")) {
                    adInnovationLynxView.destory();
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    adInnovationLynxView.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    adInnovationLynxView.scrollIntoView(readableMap);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
