package com.lynx.tasm.behavior.ui.swiper;

import android.view.View;
import androidx.core.math.MathUtils;
import com.lynx.tasm.behavior.ui.swiper.ViewPager;

/* loaded from: classes46.dex */
public class ModeCarryTransformer implements ViewPager.PageTransformer {
    public float mNormTranslationFactor;
    public float mMinScaleX = 0.8f;
    public float mMaxScaleX = 1.0f;
    public float mMinScaleY = 0.8f;
    public float mMaxScaleY = 1.0f;

    public void setMaxScaleX(float f) {
        this.mMaxScaleX = f;
    }

    public void setMaxScaleY(float f) {
        this.mMaxScaleY = f;
    }

    public void setMinScaleX(float f) {
        this.mMinScaleX = f;
    }

    public void setMinScaleY(float f) {
        this.mMinScaleY = f;
    }

    public void setNormTranslationFactor(float f) {
        this.mNormTranslationFactor = f;
    }

    @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.PageTransformer
    public void reset(View view) {
        if (view != null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.PageTransformer
    public void transformPage(ViewPager viewPager, View view, boolean z, int i) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        if (viewPager != null && view != null && this.mMaxScaleX >= this.mMinScaleX && this.mMaxScaleY >= this.mMinScaleY && viewPager.getChildExpectSize() > 0) {
            float fAbs = Math.abs(i);
            int childExpectSize = viewPager.getChildExpectSize();
            float f6 = this.mMaxScaleX;
            float f7 = this.mMinScaleX;
            float f8 = childExpectSize;
            float f9 = this.mMaxScaleY;
            float f10 = f9 - (((f9 - this.mMinScaleY) * fAbs) / f8);
            float fClamp = MathUtils.clamp(f6 - (((f6 - f7) * fAbs) / f8), f7, f6);
            float fClamp2 = MathUtils.clamp(f10, this.mMinScaleY, this.mMaxScaleY);
            view.setScaleX(fClamp);
            view.setScaleY(fClamp2);
            float f11 = this.mNormTranslationFactor;
            if (f11 > 0.0f) {
                if (z) {
                    f = f11 * f8;
                    f2 = 2.0f - this.mMaxScaleY;
                    f3 = this.mMinScaleY;
                } else {
                    f = f11 * f8;
                    f2 = 2.0f - this.mMaxScaleX;
                    f3 = this.mMinScaleX;
                }
                float f12 = (f * (f2 - f3)) / 2.0f;
                float fMin = Math.min(fAbs, f8);
                float f13 = f8 / 2.0f;
                float fAbs2 = 1.0f - (Math.abs(fMin - f13) / f13);
                if (i > 0) {
                    if (fMin >= f13) {
                        f4 = (-f12) + (fAbs2 * 0.5f * f12);
                    } else {
                        f5 = fAbs2 * (-0.5f);
                        f4 = f5 * f12;
                    }
                } else if (fMin <= f13) {
                    f5 = fAbs2 * 0.5f;
                    f4 = f5 * f12;
                } else {
                    f4 = f12 - ((fAbs2 * 0.5f) * f12);
                }
                if (z) {
                    view.setTranslationY(f4);
                } else {
                    view.setTranslationX(f4);
                }
            }
        }
    }
}
