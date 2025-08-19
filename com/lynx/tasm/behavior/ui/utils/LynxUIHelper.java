package com.lynx.tasm.behavior.ui.utils;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import com.GlobalProxyLancet;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIParent;

/* loaded from: classes46.dex */
public class LynxUIHelper {
    public static RectF convertRectFromUIToRootUI(LynxBaseUI lynxBaseUI, RectF rectF) {
        LynxContext lynxContext = lynxBaseUI.getLynxContext();
        if (lynxContext == null) {
            LLog.e("LynxUIHelper", "convertRectFromUIToRootUI failed since context is null");
            return rectF;
        }
        UIBody uIBody = lynxContext.getUIBody();
        if (uIBody == null) {
            LLog.e("LynxUIHelper", "convertRectFromUIToRootUI failed since rootUI is null");
            return rectF;
        }
        return convertRectFromUIToAnotherUI(lynxBaseUI, uIBody, rectF);
    }

    public static int px2dip(Context context, float f) {
        if (context != null && context.getResources() != null && context.getResources().getDisplayMetrics() != null) {
            return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5d);
        }
        return (int) f;
    }

    public static PointF convertPointFromUIToScreen(LynxBaseUI lynxBaseUI, PointF pointF) {
        View view;
        if (lynxBaseUI == null) {
            LLog.e("LynxUIHelper", "convertPointFromUIToScreen failed since ui is null");
            return pointF;
        }
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        if (lynxBaseUI.isFlatten()) {
            pointF2.x += lynxBaseUI.getLeft();
            pointF2.y += lynxBaseUI.getTop();
            if (lynxBaseUI.getDrawParent() == null) {
                LLog.e("LynxUIHelper", "mDrawParent of flattenUI is null, which causes the value convertPointFromUIToScreen returns is not the correct coordinates relative to the screen!");
                return pointF;
            }
            view = ((LynxUI) lynxBaseUI.getDrawParent()).getView();
            pointF2.x -= view.getScrollX();
            pointF2.y -= GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
        } else {
            view = ((LynxUI) lynxBaseUI).getView();
        }
        return ViewHelper.convertPointFromDescendantToAncestor(view, view.getRootView(), pointF2);
    }

    public static RectF convertRectFromUIToScreen(LynxBaseUI lynxBaseUI, RectF rectF) {
        View view;
        if (lynxBaseUI == null) {
            LLog.e("LynxUIHelper", "convertRectFromUIToScreen failed since ancestor or descendant is null");
            return rectF;
        }
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        if (lynxBaseUI.isFlatten()) {
            rectF2.left += lynxBaseUI.getLeft();
            rectF2.top += lynxBaseUI.getTop();
            if (lynxBaseUI.getDrawParent() == null) {
                LLog.e("LynxUIHelper", "mDrawParent of flattenUI is null, which causes the value convertRectFromUIToScreen returns is not the correct coordinates relative to the screen!");
                return rectF;
            }
            view = ((LynxUI) lynxBaseUI.getDrawParent()).getView();
            rectF2.left -= view.getScrollX();
            rectF2.top -= GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            rectF2.right = rectF2.left + rectF.width();
            rectF2.bottom = rectF2.top + rectF.height();
        } else {
            view = ((LynxUI) lynxBaseUI).getView();
        }
        return ViewHelper.convertRectFromDescendantToAncestor(view, view.getRootView(), rectF2);
    }

    public static RectF getRelativePositionInfo(LynxBaseUI lynxBaseUI, ReadableMap readableMap) {
        String string;
        if (readableMap != null && readableMap.getBoolean("androidEnableTransformProps", false)) {
            if (readableMap.hasKey("relativeTo") && readableMap.getString("relativeTo") != null) {
                string = readableMap.getString("relativeTo");
            } else {
                string = null;
            }
            LynxBaseUI relativeUI = getRelativeUI(lynxBaseUI, string);
            if ("screen".equals(string)) {
                return convertRectFromUIToScreen(lynxBaseUI, new RectF(0.0f, 0.0f, lynxBaseUI.getWidth(), lynxBaseUI.getHeight()));
            }
            if (relativeUI != null) {
                return convertRectFromUIToAnotherUI(lynxBaseUI, relativeUI, new RectF(0.0f, 0.0f, lynxBaseUI.getWidth(), lynxBaseUI.getHeight()));
            }
            return convertRectFromUIToRootUI(lynxBaseUI, new RectF(0.0f, 0.0f, lynxBaseUI.getWidth(), lynxBaseUI.getHeight()));
        }
        return new RectF(lynxBaseUI.getBoundingClientRect());
    }

    public static LynxBaseUI getRelativeUI(LynxBaseUI lynxBaseUI, String str) {
        if (lynxBaseUI != null && str != null) {
            UIParent parent = lynxBaseUI.getParent();
            while (true) {
                LynxBaseUI lynxBaseUI2 = (LynxBaseUI) parent;
                if (lynxBaseUI2 instanceof LynxBaseUI) {
                    if (str.equals(lynxBaseUI2.getIdSelector())) {
                        return lynxBaseUI2;
                    }
                    parent = lynxBaseUI2.getParent();
                } else {
                    if (lynxBaseUI.getLynxContext() == null) {
                        LLog.e("LynxUIHelper", "getRelativeUI failed since context is null");
                        return null;
                    }
                    if (lynxBaseUI.getLynxContext().getLynxUIOwner() == null) {
                        LLog.e("LynxUIHelper", "getRelativeUI failed since uiowner is null");
                        return null;
                    }
                    return lynxBaseUI.getLynxContext().getLynxUIOwner().findLynxUIByIdSelector(str);
                }
            }
        } else {
            LLog.e("LynxUIHelper", "getRelativeUI failed since ui or relativeID is null");
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
    public static PointF convertPointFromUIToRootUI(LynxBaseUI lynxBaseUI, PointF pointF) {
        View view;
        if (lynxBaseUI == null) {
            LLog.e("LynxUIHelper", "convertPointFromUIToRootUI failed since descendant ui is null");
            return pointF;
        }
        LynxContext lynxContext = lynxBaseUI.getLynxContext();
        if (lynxContext == null) {
            LLog.e("LynxUIHelper", "convertPointFromUIToRootUI failed since context is null");
            return pointF;
        }
        UIBody uIBody = lynxContext.getUIBody();
        if (uIBody == null) {
            LLog.e("LynxUIHelper", "convertPointFromUIToRootUI failed since root ui is null");
            return pointF;
        }
        if (lynxBaseUI == uIBody) {
            return pointF;
        }
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        if (lynxBaseUI.isFlatten()) {
            pointF2.x += lynxBaseUI.getLeft();
            pointF2.y += lynxBaseUI.getTop();
            if (lynxBaseUI.getDrawParent() == null) {
                LLog.e("LynxUIHelper", "mDrawParent of flattenUI is null, which causes the value convertPointFromUIToRootUI returns is not the correct coordinates relative to the root ui!");
                return pointF;
            }
            view = ((LynxUI) lynxBaseUI.getDrawParent()).getView();
            pointF2.x -= view.getScrollX();
            pointF2.y -= GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
        } else {
            view = ((LynxUI) lynxBaseUI).getView();
        }
        return ViewHelper.convertPointFromViewToAnother(view, uIBody.getView(), pointF2);
    }

    public static RectF convertRectFromUIToAnotherUI(LynxBaseUI lynxBaseUI, LynxBaseUI lynxBaseUI2, RectF rectF) {
        View view;
        View view2;
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        if (lynxBaseUI == null) {
            LLog.e("LynxUIHelper", "convertRectFromUIToRootUI failed since descendant is null");
            return rectF;
        }
        if (lynxBaseUI2 == null) {
            LLog.e("LynxUIHelper", "convertRectFromUIToRootUI failed since another ui is null");
            return rectF;
        }
        if (lynxBaseUI == lynxBaseUI2) {
            return rectF;
        }
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        if (lynxBaseUI.isFlatten()) {
            rectF2.left += lynxBaseUI.getLeft();
            rectF2.top += lynxBaseUI.getTop();
            if (lynxBaseUI.getDrawParent() == null) {
                LLog.e("LynxUIHelper", "mDrawParent of flattenUI is null, which causes the value convertRectFromUIToAnotherUI returns is not the correct coordinates relative to the another ui!");
                return rectF;
            }
            view = ((LynxUI) lynxBaseUI.getDrawParent()).getView();
            rectF2.left -= view.getScrollX();
            rectF2.top -= GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            rectF2.right = rectF2.left + rectF.width();
            rectF2.bottom = rectF2.top + rectF.height();
        } else {
            view = ((LynxUI) lynxBaseUI).getView();
        }
        float scrollX = 0.0f;
        if (lynxBaseUI2.isFlatten()) {
            float left = lynxBaseUI2.getLeft() + 0.0f;
            float top = lynxBaseUI2.getTop() + 0.0f;
            if (lynxBaseUI2.getDrawParent() == null) {
                LLog.e("LynxUIHelper", "mDrawParent of flattenUI is null, which causes the value convertRectFromUIToAnotherUI returns is not the correct coordinates relative to the another ui!");
                return rectF;
            }
            view2 = ((LynxUI) lynxBaseUI2.getDrawParent()).getView();
            scrollX = left - view2.getScrollX();
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = top - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view2);
        } else {
            view2 = ((LynxUI) lynxBaseUI2).getView();
            fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0.0f;
        }
        RectF rectFConvertRectFromViewToAnother = ViewHelper.convertRectFromViewToAnother(view, view2, rectF2);
        rectFConvertRectFromViewToAnother.offset(-scrollX, -fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
        return rectFConvertRectFromViewToAnother;
    }
}
