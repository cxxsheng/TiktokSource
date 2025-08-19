package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask;

import X.C21346618Yz;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AwemeSplashBottomLayerManager {
    public final AwemeSplashMask LIZ;
    public View LIZIZ;
    public final Lazy LIZJ;
    public View LIZLLL;
    public C21346618Yz LJ;

    public AwemeSplashBottomLayerManager(AwemeSplashMask root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ = root;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 14));
    }

    public static void LIZ(View view, String str) {
        ConstraintLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
            layoutParams = (ConstraintLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.setMargins(0, 0, (int) UIUtils.dip2Px(view.getContext(), 20.0f), (int) UIUtils.dip2Px(view.getContext(), 36.0f));
            layoutParams.rightToRight = 0;
            layoutParams.bottomToBottom = 0;
            layoutParams.topToTop = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bjb);
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
            textView.setTextSize(14.0f);
            textView.setTextColor(-1);
            int iDip2Px = (int) UIUtils.dip2Px(view.getContext(), 12.0f);
            int iDip2Px2 = (int) UIUtils.dip2Px(view.getContext(), 6.0f);
            textView.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(view.getContext(), 18.0f));
            textView.setBackground(gradientDrawable);
            if (str != null && str.length() != 0) {
                textView.setText(str);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bja);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            layoutParams3.width = -2;
            layoutParams3.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams3);
        }
    }
}
