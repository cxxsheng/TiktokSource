package com.lynx.tasm.behavior.ui.utils;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.lynx.tasm.base.LLog;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class ViewHelper {
    public static void setBackground(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static boolean viewIsParentOfAnotherView(View view, View view2) {
        if (view == null || view2 == null || !(view instanceof ViewGroup)) {
            return false;
        }
        while (view2.getParent() != null) {
            if (view2.getParent() == view) {
                return true;
            }
            if (!(view2.getParent() instanceof View)) {
                break;
            }
            view2 = (View) view2.getParent();
        }
        return false;
    }

    public static PointF convertPointFromViewToAnother(View view, View view2, PointF pointF) {
        if (view != null && view2 != null) {
            if (view == view2) {
                return pointF;
            }
            if (viewIsParentOfAnotherView(view, view2)) {
                return convertPointFromAncestorToDescendant(view, view2, pointF);
            }
            if (viewIsParentOfAnotherView(view2, view)) {
                return convertPointFromDescendantToAncestor(view, view2, pointF);
            }
            return convertPointFromAncestorToDescendant(view2.getRootView(), view2, convertPointFromDescendantToAncestor(view, view.getRootView(), pointF));
        }
        LLog.e("ViewHelper", "convertPointFromAncestorToDescendant failed since view or another is null");
        return pointF;
    }

    public static RectF convertRectFromViewToAnother(View view, View view2, RectF rectF) {
        if (view != null && view2 != null) {
            if (view == view2) {
                return rectF;
            }
            if (viewIsParentOfAnotherView(view, view2)) {
                return convertRectFromAncestorToDescendant(view, view2, rectF);
            }
            if (viewIsParentOfAnotherView(view2, view)) {
                return convertRectFromDescendantToAncestor(view, view2, rectF);
            }
            return convertRectFromAncestorToDescendant(view2.getRootView(), view2, convertRectFromDescendantToAncestor(view, view.getRootView(), rectF));
        }
        LLog.e("ViewHelper", "convertRectFromViewToAnother failed since view or another is null");
        return rectF;
    }

    public static PointF convertPointFromAncestorToDescendant(View view, View view2, PointF pointF) {
        if (view != null && view2 != null) {
            if (view == view2) {
                return pointF;
            }
            float[] fArr = {pointF.x, pointF.y};
            ArrayList arrayList = new ArrayList();
            while (view2 != view) {
                arrayList.add(view2);
                view2 = (View) view2.getParent();
                if (view2 == null) {
                    break;
                }
            }
            Matrix matrix = new Matrix();
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view3 = (View) arrayList.get(size);
                fArr[0] = fArr[0] + view.getScrollX();
                fArr[1] = fArr[1] + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
                fArr[0] = fArr[0] - view3.getLeft();
                fArr[1] = fArr[1] - view3.getTop();
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view3).isIdentity()) {
                    matrix.reset();
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view3).invert(matrix)) {
                        float[] fArr2 = {fArr[0], fArr[1]};
                        matrix.mapPoints(fArr2);
                        fArr[0] = fArr2[0];
                        fArr[1] = fArr2[1];
                    } else {
                        fArr[0] = Float.MAX_VALUE;
                        fArr[1] = Float.MAX_VALUE;
                    }
                }
                size--;
                view = view3;
            }
            return new PointF(fArr[0], fArr[1]);
        }
        LLog.e("ViewHelper", "convertPointFromAncestorToDescendant failed since ancestor or descendant is null");
        return pointF;
    }

    public static PointF convertPointFromDescendantToAncestor(View view, View view2, PointF pointF) {
        if (view2 != null && view != null) {
            if (view2 == view) {
                return pointF;
            }
            float[] fArr = {pointF.x, pointF.y};
            if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view).isIdentity()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view).mapPoints(fArr);
            }
            while (true) {
                if (view == view2) {
                    break;
                }
                View view3 = (View) view.getParent();
                if (view3 == null) {
                    LLog.e("ViewHelper", "convertPointFromDescendantToAncestor failed, parent is null.");
                    break;
                }
                fArr[0] = fArr[0] + view.getLeft();
                fArr[1] = fArr[1] + view.getTop();
                fArr[0] = fArr[0] - view3.getScrollX();
                fArr[1] = fArr[1] - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view3);
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view3).isIdentity()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view3).mapPoints(fArr);
                }
                view = view3;
            }
            return new PointF(fArr[0], fArr[1]);
        }
        LLog.e("ViewHelper", "convertPointFromAncestorToDescendant failed since view or another is null");
        return pointF;
    }

    public static RectF convertRectFromAncestorToDescendant(View view, View view2, RectF rectF) {
        if (view != null && view2 != null) {
            if (view == view2) {
                return rectF;
            }
            PointF pointF = new PointF(rectF.left, rectF.top);
            PointF pointF2 = new PointF(rectF.right, rectF.top);
            PointF pointF3 = new PointF(rectF.left, rectF.bottom);
            PointF pointF4 = new PointF(rectF.right, rectF.bottom);
            PointF pointFConvertPointFromAncestorToDescendant = convertPointFromAncestorToDescendant(view, view2, pointF);
            PointF pointFConvertPointFromAncestorToDescendant2 = convertPointFromAncestorToDescendant(view, view2, pointF2);
            PointF pointFConvertPointFromAncestorToDescendant3 = convertPointFromAncestorToDescendant(view, view2, pointF3);
            PointF pointFConvertPointFromAncestorToDescendant4 = convertPointFromAncestorToDescendant(view, view2, pointF4);
            RectF rectF2 = new RectF();
            rectF2.left = Math.min(Math.min(pointFConvertPointFromAncestorToDescendant.x, pointFConvertPointFromAncestorToDescendant2.x), Math.min(pointFConvertPointFromAncestorToDescendant3.x, pointFConvertPointFromAncestorToDescendant4.x));
            rectF2.top = Math.min(Math.min(pointFConvertPointFromAncestorToDescendant.y, pointFConvertPointFromAncestorToDescendant2.y), Math.min(pointFConvertPointFromAncestorToDescendant3.y, pointFConvertPointFromAncestorToDescendant4.y));
            rectF2.right = Math.max(Math.max(pointFConvertPointFromAncestorToDescendant.x, pointFConvertPointFromAncestorToDescendant2.x), Math.max(pointFConvertPointFromAncestorToDescendant3.x, pointFConvertPointFromAncestorToDescendant4.x));
            rectF2.bottom = Math.max(Math.max(pointFConvertPointFromAncestorToDescendant.y, pointFConvertPointFromAncestorToDescendant2.y), Math.max(pointFConvertPointFromAncestorToDescendant3.y, pointFConvertPointFromAncestorToDescendant4.y));
            return rectF2;
        }
        LLog.e("ViewHelper", "convertPointFromAncestorToDescendant failed since ancestor or descendant is null");
        return rectF;
    }

    public static RectF convertRectFromDescendantToAncestor(View view, View view2, RectF rectF) {
        if (view2 != null && view != null) {
            if (view2 == view) {
                return rectF;
            }
            PointF pointF = new PointF(rectF.left, rectF.top);
            PointF pointF2 = new PointF(rectF.right, rectF.top);
            PointF pointF3 = new PointF(rectF.left, rectF.bottom);
            PointF pointF4 = new PointF(rectF.right, rectF.bottom);
            PointF pointFConvertPointFromDescendantToAncestor = convertPointFromDescendantToAncestor(view, view2, pointF);
            PointF pointFConvertPointFromDescendantToAncestor2 = convertPointFromDescendantToAncestor(view, view2, pointF2);
            PointF pointFConvertPointFromDescendantToAncestor3 = convertPointFromDescendantToAncestor(view, view2, pointF3);
            PointF pointFConvertPointFromDescendantToAncestor4 = convertPointFromDescendantToAncestor(view, view2, pointF4);
            RectF rectF2 = new RectF();
            rectF2.left = Math.min(Math.min(pointFConvertPointFromDescendantToAncestor.x, pointFConvertPointFromDescendantToAncestor2.x), Math.min(pointFConvertPointFromDescendantToAncestor3.x, pointFConvertPointFromDescendantToAncestor4.x));
            rectF2.top = Math.min(Math.min(pointFConvertPointFromDescendantToAncestor.y, pointFConvertPointFromDescendantToAncestor2.y), Math.min(pointFConvertPointFromDescendantToAncestor3.y, pointFConvertPointFromDescendantToAncestor4.y));
            rectF2.right = Math.max(Math.max(pointFConvertPointFromDescendantToAncestor.x, pointFConvertPointFromDescendantToAncestor2.x), Math.max(pointFConvertPointFromDescendantToAncestor3.x, pointFConvertPointFromDescendantToAncestor4.x));
            rectF2.bottom = Math.max(Math.max(pointFConvertPointFromDescendantToAncestor.y, pointFConvertPointFromDescendantToAncestor2.y), Math.max(pointFConvertPointFromDescendantToAncestor3.y, pointFConvertPointFromDescendantToAncestor4.y));
            return rectF2;
        }
        LLog.e("ViewHelper", "convertPointFromAncestorToDescendant failed since ancestor or descendant is null");
        return rectF;
    }
}
