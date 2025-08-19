package com.bytedance.commerce.base.view;

import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;

/* loaded from: classes36.dex */
public class MarginLayoutParamsEnv implements ILayoutParamsEnv {
    public final ViewGroup.LayoutParams target;

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public ViewGroup.LayoutParams getTarget() {
        return this.target;
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public int getHeight() {
        return getTarget().height;
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public int getWidth() {
        return getTarget().width;
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public int getMarginBottom() {
        ViewGroup.LayoutParams target = getTarget();
        if (!(target instanceof ViewGroup.MarginLayoutParams)) {
            target = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) target;
        if (marginLayoutParams != null) {
            return marginLayoutParams.bottomMargin;
        }
        return 0;
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public int getMarginEnd() {
        ViewGroup.LayoutParams target = getTarget();
        if (!(target instanceof ViewGroup.MarginLayoutParams)) {
            target = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) target;
        if (marginLayoutParams != null) {
            return MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams);
        }
        return 0;
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public int getMarginLeft() {
        ViewGroup.LayoutParams target = getTarget();
        if (!(target instanceof ViewGroup.MarginLayoutParams)) {
            target = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) target;
        if (marginLayoutParams != null) {
            return marginLayoutParams.leftMargin;
        }
        return 0;
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public int getMarginRight() {
        ViewGroup.LayoutParams target = getTarget();
        if (!(target instanceof ViewGroup.MarginLayoutParams)) {
            target = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) target;
        if (marginLayoutParams != null) {
            return marginLayoutParams.rightMargin;
        }
        return 0;
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public int getMarginStart() {
        ViewGroup.LayoutParams target = getTarget();
        if (!(target instanceof ViewGroup.MarginLayoutParams)) {
            target = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) target;
        if (marginLayoutParams != null) {
            return MarginLayoutParamsCompat.getMarginStart(marginLayoutParams);
        }
        return 0;
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public int getMarginTop() {
        ViewGroup.LayoutParams target = getTarget();
        if (!(target instanceof ViewGroup.MarginLayoutParams)) {
            target = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) target;
        if (marginLayoutParams != null) {
            return marginLayoutParams.topMargin;
        }
        return 0;
    }

    public MarginLayoutParamsEnv(ViewGroup.LayoutParams layoutParams) {
        this.target = layoutParams;
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public void setHeight(int i) {
        getTarget().height = i;
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public void setWidth(int i) {
        getTarget().width = i;
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public void setMarginBottom(int i) {
        ViewGroup.LayoutParams target = getTarget();
        if (!(target instanceof ViewGroup.MarginLayoutParams)) {
            target = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) target;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = i;
        }
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public void setMarginLeft(int i) {
        ViewGroup.LayoutParams target = getTarget();
        if (!(target instanceof ViewGroup.MarginLayoutParams)) {
            target = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) target;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = i;
        }
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public void setMarginRight(int i) {
        ViewGroup.LayoutParams target = getTarget();
        if (!(target instanceof ViewGroup.MarginLayoutParams)) {
            target = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) target;
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = i;
        }
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public void setMarginTop(int i) {
        ViewGroup.LayoutParams target = getTarget();
        if (!(target instanceof ViewGroup.MarginLayoutParams)) {
            target = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) target;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = i;
        }
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public void setMarginEnd(int i) {
        ViewGroup.LayoutParams target = getTarget();
        if (!(target instanceof ViewGroup.MarginLayoutParams)) {
            target = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) target;
        if (marginLayoutParams != null) {
            MarginLayoutParamsCompat.setMarginEnd(marginLayoutParams, i);
        }
    }

    @Override // com.bytedance.commerce.base.view.ILayoutParamsEnv
    public void setMarginStart(int i) {
        ViewGroup.LayoutParams target = getTarget();
        if (!(target instanceof ViewGroup.MarginLayoutParams)) {
            target = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) target;
        if (marginLayoutParams != null) {
            MarginLayoutParamsCompat.setMarginStart(marginLayoutParams, i);
        }
    }
}
