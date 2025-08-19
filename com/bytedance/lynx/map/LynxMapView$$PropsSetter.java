package com.bytedance.lynx.map;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter;

/* loaded from: classes49.dex */
public class LynxMapView$$PropsSetter extends UISimpleView$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.lynx.tasm.behavior.ui.view.UISimpleView$$PropsSetter, com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) {
        LynxMapView lynxMapView = (LynxMapView) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1849556936:
                if (str.equals("collision_percent")) {
                    lynxMapView.collisionPercent(stylesDiffMap.getDouble(str, 0.0d));
                    return;
                }
                break;
            case -1829331082:
                if (str.equals("enable_collision")) {
                    lynxMapView.enableCollision(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1705603718:
                if (str.equals("enable_zoom_gestures")) {
                    lynxMapView.enableInitZoomGestures(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1555043537:
                if (str.equals("annotation")) {
                    lynxMapView.showAnnotation(stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    lynxMapView.setInitCenter(stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case -1249080334:
                if (str.equals("enable_rotate_gestures")) {
                    lynxMapView.enableInitRotateGestures(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1150747538:
                if (str.equals("enable_handle_gesture")) {
                    lynxMapView.setHandleGesture(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -999389744:
                if (str.equals("enable_tilt_gestures")) {
                    lynxMapView.enableInitTiltGestures(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -960769147:
                if (str.equals("user_location_annotation")) {
                    lynxMapView.setUserLocationAnnotation(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -944478312:
                if (str.equals("is_bind_selectannotation")) {
                    lynxMapView.isBindSelectAnnotation(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -580870954:
                if (str.equals("is_bind_viewdraw")) {
                    lynxMapView.setBindViewDraw(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -496402379:
                if (str.equals("centerAndZoom")) {
                    lynxMapView.setCenterAndZoom(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 3321844:
                if (str.equals("line")) {
                    lynxMapView.showLine(stylesDiffMap.getArray(str));
                    return;
                }
                break;
            case 3744723:
                if (str.equals("zoom")) {
                    lynxMapView.setInitZoom(stylesDiffMap.getFloat(str, 0.0f));
                    return;
                }
                break;
            case 93927806:
                if (str.equals("bound")) {
                    lynxMapView.setInitBound(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 197554645:
                if (str.equals("mapstyle")) {
                    lynxMapView.setMapStyle(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 244318912:
                if (str.equals("enable_scroll_gestures")) {
                    lynxMapView.enableInitScrollGestures(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1308145008:
                if (str.equals("is_bind_zoomchange")) {
                    lynxMapView.setBindZoomChange(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1363008100:
                if (str.equals("enable_all_gestures")) {
                    lynxMapView.enableInitAllGestures(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1971059331:
                if (str.equals("need_user_location_heading")) {
                    lynxMapView.setNeedUserLocationHeading(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
