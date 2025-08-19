package com.lynx.tasm.behavior.ui.swiper;

import android.view.View;
import androidx.core.math.MathUtils;
import com.lynx.tasm.behavior.ui.swiper.ViewPager;

/* loaded from: classes46.dex */
public class ModeCoverFlowTransformer implements ViewPager.PageTransformer {
    @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.PageTransformer
    public void reset(View view) {
        if (view != null) {
            view.setRotationX(0.0f);
            view.setRotationY(0.0f);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.swiper.ViewPager.PageTransformer
    public void transformPage(ViewPager viewPager, View view, boolean z, int i) {
        float f;
        if (viewPager != null && view != null) {
            int childExpectSize = viewPager.getChildExpectSize();
            if (childExpectSize != 0) {
                f = i / childExpectSize;
            } else {
                f = 0.0f;
            }
            float fClamp = MathUtils.clamp(f * 9.0f, -9.0f, 9.0f);
            view.setCameraDistance(1280.0f);
            if (z) {
                view.setRotationX(fClamp);
            } else {
                view.setRotationY(-fClamp);
            }
        }
    }
}
