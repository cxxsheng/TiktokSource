package com.ss.android.ugc.aweme.search.visualsearch.ui;

import X.C1190450gyW;
import Y.ATListenerS632S0100000_26;
import Y.AUListenerS201S0100000_16;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisionCircleSearchPageGuideConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class VisualCircleSearchPageGuideView {
    public static final Lazy<Keva> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(957));
    public final ConstraintLayout LIZ;
    public LottieAnimationView LIZIZ;
    public TextView LIZJ;
    public final FrameLayout LIZLLL;

    public final void LIZ() {
        FrameLayout frameLayout = this.LIZLLL;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            LottieAnimationView lottieAnimationView = this.LIZIZ;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, this.LIZLLL);
        }
    }

    public VisualCircleSearchPageGuideView(Fragment fragment, ConstraintLayout rootView) throws Throwable {
        FrameLayout frameLayout;
        LottieAnimationView lottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        Context context = fragment.getContext();
        if (context != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragment.getContext()), R.layout.__res_0x7f0d322d, rootView, false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof FrameLayout) {
                frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            } else {
                frameLayout = null;
            }
            this.LIZLLL = frameLayout;
            if (frameLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._4wj_res_0x7f0ac836)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(ViewUtilsKt.LIZIZ(R.color.__res_0x7f060261, context));
            }
            rootView.addView(frameLayout);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS201S0100000_16(this, 13));
            valueAnimatorOfFloat.start();
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
                lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._4wi_res_0x7f0ac835);
            } else {
                lottieAnimationView = null;
            }
            this.LIZIZ = lottieAnimationView;
            this.LIZJ = frameLayout != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._4wk_res_0x7f0ac837) : null;
            LottieAnimationView lottieAnimationView2 = this.LIZIZ;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setImageAssetsFolder("gesture/images/");
                lottieAnimationView2.setAnimation("gesture/v_search_draw_circle_guide.json");
                lottieAnimationView2.playAnimation();
            }
            LottieAnimationView lottieAnimationView3 = this.LIZIZ;
            if (lottieAnimationView3 != null) {
                TimonTransmit.android_view_View_postDelayed(lottieAnimationView3, new Runnable() { // from class: X.0gyX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ();
                    }
                }, (long) (((C1190450gyW) VisionCircleSearchPageGuideConfig.LIZIZ.getValue()).LIZ() * 1000));
            }
            TextView textView = this.LIZJ;
            if (textView != null) {
                textView.setText(((C1190450gyW) VisionCircleSearchPageGuideConfig.LIZIZ.getValue()).LIZJ());
            }
            if (frameLayout != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new ATListenerS632S0100000_26(this, 13));
            }
        }
    }
}
