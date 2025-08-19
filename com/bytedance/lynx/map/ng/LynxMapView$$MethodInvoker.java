package com.bytedance.lynx.map.ng;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.utils.LynxUIMethodInvoker;

/* loaded from: classes49.dex */
public class LynxMapView$$MethodInvoker implements LynxUIMethodInvoker<LynxMapView> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.utils.LynxUIMethodInvoker
    public void invoke(LynxMapView lynxMapView, String str, ReadableMap readableMap, Callback callback) {
        str.getClass();
        switch (str.hashCode()) {
            case -2101427557:
                if (str.equals("updateAnnotations")) {
                    lynxMapView.updateAnnotations(readableMap, callback);
                    return;
                }
                break;
            case -1344993529:
                if (str.equals("getPolygonPoints")) {
                    lynxMapView.getPolygonPoints(readableMap, callback);
                    return;
                }
                break;
            case -1227886261:
                if (str.equals("selectAnnotation")) {
                    lynxMapView.selectAnnotation(readableMap, callback);
                    return;
                }
                break;
            case -1073110391:
                if (str.equals("endPolygonEdit")) {
                    lynxMapView.endPolygonEdit(readableMap, callback);
                    return;
                }
                break;
            case -992733175:
                if (str.equals("latLngToPx")) {
                    lynxMapView.latLngToPx(readableMap, callback);
                    return;
                }
                break;
            case -713000806:
                if (str.equals("updateCircles")) {
                    lynxMapView.updateCircles(readableMap, callback);
                    return;
                }
                break;
            case -591316042:
                if (str.equals("updateLines")) {
                    lynxMapView.updateLines(readableMap, callback);
                    return;
                }
                break;
            case -527962973:
                if (str.equals("innerText")) {
                    lynxMapView.innerText(readableMap, callback);
                    return;
                }
                break;
            case -447172068:
                if (str.equals("setScrollGesturesEnable")) {
                    lynxMapView.setScrollGesturesEnable(readableMap, callback);
                    return;
                }
                break;
            case -357431021:
                if (str.equals("boundingClientRect")) {
                    lynxMapView.boundingClientRect(readableMap, callback);
                    return;
                }
                break;
            case -196434654:
                if (str.equals("setZoomGesturesEnable")) {
                    lynxMapView.setZoomGesturesEnable(readableMap, callback);
                    return;
                }
                break;
            case -74937271:
                if (str.equals("getZoom")) {
                    lynxMapView.getZoom(callback);
                    return;
                }
                break;
            case 117384023:
                if (str.equals("setCenter")) {
                    lynxMapView.setCenter(readableMap, callback);
                    return;
                }
                break;
            case 194959693:
                if (str.equals("takeScreenshot")) {
                    lynxMapView.takeScreenshot(readableMap, callback);
                    return;
                }
                break;
            case 291402627:
                if (str.equals("getBoundWithPadding")) {
                    lynxMapView.getBoundWithPadding(readableMap, callback);
                    return;
                }
                break;
            case 332001099:
                if (str.equals("getCenter")) {
                    lynxMapView.getCenter(callback);
                    return;
                }
                break;
            case 647572392:
                if (str.equals("startMarkerAnimation")) {
                    lynxMapView.startMarkerAnimation(readableMap, callback);
                    return;
                }
                break;
            case 692239790:
                if (str.equals("fetchAccessibilityTargets")) {
                    lynxMapView.fetchAccessibilityTargets(readableMap, callback);
                    return;
                }
                break;
            case 849322739:
                if (str.equals("setCenterAndZoom")) {
                    lynxMapView.setCenterAndZoom(readableMap, callback);
                    return;
                }
                break;
            case 1109563931:
                if (str.equals("lnglatToPoint")) {
                    lynxMapView.lnglatToPoint(readableMap, callback);
                    return;
                }
                break;
            case 1160671884:
                if (str.equals("setTiltGesturesEnable")) {
                    lynxMapView.setTiltGesturesEnable(readableMap, callback);
                    return;
                }
                break;
            case 1388640828:
                if (str.equals("setBound")) {
                    lynxMapView.setBound(readableMap, callback);
                    return;
                }
                break;
            case 1389419468:
                if (str.equals("deselectAnnotation")) {
                    lynxMapView.deselectAnnotation(readableMap, callback);
                    return;
                }
                break;
            case 1419773105:
                if (str.equals("requestUIInfo")) {
                    lynxMapView.requestUIInfo(readableMap, callback);
                    return;
                }
                break;
            case 1431967330:
                if (str.equals("updatePolygons")) {
                    lynxMapView.updatePolygons(readableMap, callback);
                    return;
                }
                break;
            case 1495013418:
                if (str.equals("setRotateGesturesEnable")) {
                    lynxMapView.setRotateGesturesEnable(readableMap, callback);
                    return;
                }
                break;
            case 1663855148:
                if (str.equals("setAllGesturesEnable")) {
                    lynxMapView.setAllGesturesEnable(readableMap, callback);
                    return;
                }
                break;
            case 1848904985:
                if (str.equals("requestAccessibilityFocus")) {
                    lynxMapView.requestAccessibilityFocus(readableMap, callback);
                    return;
                }
                break;
            case 1908871954:
                if (str.equals("scrollIntoView")) {
                    lynxMapView.scrollIntoView(readableMap, callback);
                    return;
                }
                break;
            case 1949753288:
                if (str.equals("getBound")) {
                    lynxMapView.getBound(callback);
                    return;
                }
                break;
            case 1985172309:
                if (str.equals("setZoom")) {
                    lynxMapView.setZoom(readableMap, callback);
                    return;
                }
                break;
            case 2041298082:
                if (str.equals("startPolygonEdit")) {
                    lynxMapView.startPolygonEdit(readableMap, callback);
                    return;
                }
                break;
        }
        callback.invoke(3);
    }
}
