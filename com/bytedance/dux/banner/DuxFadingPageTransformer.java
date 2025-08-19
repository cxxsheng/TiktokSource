package com.bytedance.dux.banner;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS35S0100001_51;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class DuxFadingPageTransformer implements ViewPager.PageTransformer, ViewPager2.PageTransformer {
    public final int LIZ = R.color.Transparent;

    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public final void transformPage(View view, float f) {
        Intrinsics.checkNotNullParameter(view, "view");
        ALambdaS576S0200000_51 aLambdaS576S0200000_51 = new ALambdaS576S0200000_51(view, this, 41);
        AFLambdaS349S0000000_51.get$arr$(61);
        aLambdaS576S0200000_51.invoke();
        if (f < -1.0f) {
            ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(view, 163);
            new ALambdaS882S0100000_51(view, 164);
            aLambdaS882S0100000_51.invoke();
        } else {
            if (f <= 1.0f) {
                float fMax = Math.max(0.5f, 1 - Math.abs(f));
                ALambdaS35S0100001_51 aLambdaS35S0100001_51 = new ALambdaS35S0100001_51(view, fMax, 0);
                new ALambdaS35S0100001_51(view, fMax, 1);
                aLambdaS35S0100001_51.invoke();
                return;
            }
            ALambdaS882S0100000_51 aLambdaS882S0100000_512 = new ALambdaS882S0100000_51(view, 165);
            new ALambdaS882S0100000_51(view, 166);
            aLambdaS882S0100000_512.invoke();
        }
    }
}
