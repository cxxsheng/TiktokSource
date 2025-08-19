package com.lynx.tasm.behavior.ui.utils;

import androidx.core.view.ViewCompat;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;

/* loaded from: classes46.dex */
public class LynxBackground extends LynxDrawableManager<BackgroundDrawable> {
    public int mColor;

    public int getBackgroundColor() {
        return this.mColor;
    }

    @Override // com.lynx.tasm.behavior.ui.utils.LynxDrawableManager
    public BackgroundDrawable createLayerDrawable() {
        return new BackgroundDrawable(this.mContext, this.mFontSize);
    }

    public BorderRadius getBorderRadius() {
        T t2 = this.mLayerDrawable;
        if (t2 == 0) {
            return null;
        }
        return ((BackgroundDrawable) t2).getBorderRadius();
    }

    public UIShadowProxy.InsetDrawer getBoxShadowInsetDrawer() {
        T t2 = this.mLayerDrawable;
        if (t2 != 0) {
            return ((BackgroundDrawable) t2).getBoxShadowInsetDrawer();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.utils.LynxDrawableManager
    public BackgroundDrawable getDrawable() {
        return (BackgroundDrawable) super.getDrawable();
    }

    public LynxBackground(LynxContext lynxContext) {
        super(lynxContext);
    }

    public void setBoxShadowInsetDrawer(UIShadowProxy.InsetDrawer insetDrawer) {
        getOrCreateViewLayer().setBoxShadowInsetDrawer(insetDrawer);
    }

    public void setBackgroundColor(int i) {
        this.mColor = i;
        if (i == 0 && this.mLayerDrawable == 0) {
            return;
        }
        getOrCreateViewLayer().setColor(i);
    }

    public void setBorderRadiusCorner(int i, BorderRadius.Corner corner) {
        getOrCreateViewLayer().setBorderRadiusCorner(i, corner);
    }

    public void setBorderStyle(int i, int i2) {
        getOrCreateViewLayer().setBorderStyle(i, i2);
    }

    public void setBorderColorForSpacingIndex(int i, Integer num) {
        float fIntValue;
        float fIntValue2 = 1.0E21f;
        if (num == null) {
            fIntValue = 1.0E21f;
        } else {
            fIntValue = num.intValue() & ViewCompat.MEASURED_SIZE_MASK;
            fIntValue2 = num.intValue() >>> 24;
        }
        setBorderColor(i, fIntValue, fIntValue2);
    }

    public boolean setBorderRadius(int i, ReadableArray readableArray) {
        boolean z;
        boolean z2;
        int i2 = 0;
        if (readableArray != null && readableArray.size() > 0) {
            if (i == 0) {
                if (readableArray.size() == 16) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                LLog.DCHECK(z2);
                do {
                    int i3 = i2 + 1;
                    setBorderRadiusCorner(i3, BorderRadius.Corner.toCorner(readableArray, i2 * 4));
                    i2 = i3;
                } while (i2 < 4);
            } else {
                if (readableArray.size() == 4) {
                    z = true;
                } else {
                    z = false;
                }
                LLog.DCHECK(z);
                setBorderRadiusCorner(i, BorderRadius.Corner.toCorner(readableArray, 0));
            }
            return true;
        }
        if (i == 0) {
            int i4 = 0;
            do {
                i4++;
                setBorderRadiusCorner(i4, new BorderRadius.Corner());
            } while (i4 < 4);
        } else {
            setBorderRadiusCorner(i, new BorderRadius.Corner());
        }
        return false;
    }

    public void setBorderColor(int i, float f, float f2) {
        getOrCreateViewLayer().setBorderColor(i, f, f2);
    }
}
