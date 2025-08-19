package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight;

import X.C1004010c7o;
import X.C1IJW;
import X.C20741315zE;
import X.C992970bq0;
import X.C998630bz8;
import X.C998760bzL;
import X.C999260c09;
import X.C999310c0E;
import X.C999330c0G;
import X.C999680c0p;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.component.nearbyfragment.NFNearbyDiamondPoiStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait.DiamondUserPortraitViewModel;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.EnterBottomLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbySkyLightEnterManager {
    public final LifecycleOwner LIZ;
    public final C999310c0E LIZIZ;
    public final Lazy LIZJ;
    public final FrameLayout LIZLLL;
    public final EnterBottomLayout LJ;
    public final FrameLayout LJFF;
    public final View LJI;
    public final DuxTextView LJII;
    public final ImageView LJIIIIZZ;
    public final View LJIIIZ;
    public final SmartImageView LJIIJ;
    public final DmtTextView LJIIJJI;
    public final View LJIIL;
    public final DmtTextView LJIILIIL;
    public final View LJIILJJIL;
    public boolean LJIILL;
    public DiamondUserPortraitViewModel LJIILLIIL;
    public ObjectAnimator LJIIZILJ;
    public ObjectAnimator LJIJ;
    public ObjectAnimator LJIJI;
    public final AnimatorSet LJIJJ;
    public final int LJIJJLI;
    public final C999680c0p LJIL;

    public static final class ViewWidthWrapper {
        public final View mTarget;

        public final int getTrueWidth() {
            return this.mTarget.getLayoutParams().width;
        }

        public ViewWidthWrapper(View mTarget) {
            Intrinsics.checkNotNullParameter(mTarget, "mTarget");
            this.mTarget = mTarget;
        }

        public final void setTrueWidth(int i) {
            this.mTarget.getLayoutParams().width = i;
            this.mTarget.requestLayout();
        }
    }

    public final void LIZLLL() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0c0l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1002310c54.LIZJ("spread_transformer_card_show", this.a.LIZIZ());
            }
        });
    }

    public final String LIZ() {
        String str;
        C998630bz8 value = this.LIZIZ.y1.getValue();
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        String value2 = this.LIZIZ.g1.getValue();
        if (value2 == null) {
            return "";
        }
        return value2;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0105 A[PHI: r1
      0x0105: PHI (r1v21 com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct) = 
      (r1v20 com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct)
      (r1v22 com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct)
      (r1v22 com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct)
      (r1v22 com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct)
     binds: [B:81:0x0101, B:20:0x0048, B:22:0x004c, B:24:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> LIZIZ() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbySkyLightEnterManager.LIZIZ():java.util.HashMap");
    }

    public final void LIZJ(boolean z) {
        this.LJIJJ.cancel();
        this.LJIJJ.removeAllListeners();
        this.LIZIZ.f2780Y = false;
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZLLL, "alpha", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LIZLLL, "scaleX", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LIZLLL, "scaleY", 1.0f, 0.0f);
            this.LJIJJ.setDuration(300L);
            this.LJIJJ.setInterpolator(new DecelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(this.LJIJJ, new AnimatorListenerAdapter() { // from class: X.0c0i
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZLLL.setVisibility(8);
                }
            });
            this.LJIJJ.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            this.LJIJJ.start();
            return;
        }
        this.LIZLLL.setVisibility(8);
    }

    public final void LJ(View view) {
        long j;
        Aweme aweme;
        this.LIZIZ.b1.setValue(3);
        if (!this.LIZIZ.W) {
            return;
        }
        C998760bzL.LJ = 4;
        if (C998760bzL.LIZ() == 1) {
            C998760bzL.LJ(3, null);
        }
        this.LIZIZ.P0.setValue(new C999260c09(1, 1, "click_capsule"));
        C999330c0G.LIZ.getClass();
        C999330c0G.LJIIIZ = true;
        if (NFNearbyDiamondPoiStatusHelper.LJ != 1 && C999330c0G.LIZ() && (aweme = C999330c0G.LIZLLL) != null && Intrinsics.areEqual(aweme, C999330c0G.LJ)) {
            C999330c0G.LJIIIIZZ = true;
            EventBusWrapper.post(new C992970bq0(0));
        }
        if (Build.VERSION.SDK_INT >= 28) {
            view.setAccessibilityPaneTitle(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116185));
        } else {
            view.announceForAccessibility(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116185));
        }
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0c0m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1002310c54.LIZJ("spread_transformer_card", this.a.LIZIZ());
            }
        });
        DiamondUserPortraitViewModel diamondUserPortraitViewModel = this.LJIILLIIL;
        if (diamondUserPortraitViewModel != null) {
            C1IJW c1ijwAl1 = diamondUserPortraitViewModel.al1();
            long j2 = 0;
            if (c1ijwAl1 != null) {
                C1IJW c1ijwAl12 = diamondUserPortraitViewModel.al1();
                if (c1ijwAl12 != null) {
                    j = c1ijwAl12.LJI;
                } else {
                    j = 0;
                }
                c1ijwAl1.LJI = j + 1;
            }
            C1IJW c1ijwAl13 = diamondUserPortraitViewModel.al1();
            if (c1ijwAl13 != null) {
                C1IJW c1ijwAl14 = diamondUserPortraitViewModel.al1();
                if (c1ijwAl14 != null) {
                    j2 = c1ijwAl14.LJII;
                }
                c1ijwAl13.LJII = j2 + 1;
            }
        }
    }

    public final void LJFF(int i, boolean z) {
        this.LJIJJ.cancel();
        this.LJIJJ.removeAllListeners();
        if (z) {
            if (this.LIZLLL.getPaddingTop() == 0) {
                this.LIZLLL.setPadding(0, this.LJIJJLI, 0, 0);
            }
        } else {
            this.LIZLLL.setPadding(0, 0, 0, 0);
        }
        this.LIZIZ.f2780Y = true;
        if (i != 1) {
            if (i != 2) {
                FrameLayout frameLayout = this.LIZLLL;
                frameLayout.setVisibility(0);
                frameLayout.setAlpha(1.0f);
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(1.0f);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZLLL, "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LIZLLL, "scaleX", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LIZLLL, "scaleY", 0.0f, 1.0f);
            this.LJIJJ.setDuration(300L);
            this.LJIJJ.setInterpolator(new DecelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(this.LJIJJ, new AnimatorListenerAdapter() { // from class: X.0c0j
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZLLL.setVisibility(0);
                }
            });
            this.LJIJJ.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            this.LJIJJ.start();
        }
        if (this.LJIILL) {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01h9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1002310c54.LIZJ("show_fresh_screening_reset", MapsKt__MapsKt.emptyMap());
                }
            });
        }
    }

    public final void LJI(final View view, final View view2) {
        view2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = view2.getMeasuredWidth();
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth2 = view.getMeasuredWidth();
        if (measuredWidth > 0 && measuredWidth2 > 0) {
            this.LJIIZILJ.cancel();
            this.LJIIZILJ.removeAllListeners();
            this.LJIJ.cancel();
            this.LJIJ.removeAllListeners();
            this.LJIJI.cancel();
            this.LJIJI.removeAllListeners();
            view.setVisibility(0);
            view2.setVisibility(8);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            this.LJIIZILJ = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(this.LJIIZILJ.setDuration(200L), new AnimatorListenerAdapter() { // from class: X.04XB
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setVisibility(8);
                }
            });
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            this.LJIJ = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setStartDelay(100L);
            this.LJIJ.setInterpolator(new DecelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(this.LJIJ.setDuration(200L), new AnimatorListenerAdapter() { // from class: X.04XC
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view2.setVisibility(0);
                }
            });
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(new ViewWidthWrapper(this.LJFF), "trueWidth", measuredWidth2, measuredWidth);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(...)");
            this.LJIJI = objectAnimatorOfInt;
            objectAnimatorOfInt.setStartDelay(100L);
            this.LJIJI.setInterpolator(new DecelerateInterpolator());
            this.LJIJI.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(this.LJIJI, new AnimatorListenerAdapter() { // from class: X.0c0T
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LJFF.getLayoutParams().width = -2;
                    this.a.LJFF.requestLayout();
                }
            });
            this.LJIIZILJ.start();
            this.LJIJ.start();
            this.LJIJI.start();
        }
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [X.0c0p] */
    public NearbySkyLightEnterManager(View rootView, LifecycleOwner lifecycleOwner, C999310c0E mSkylightViewModel) {
        int iDip2Px;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mSkylightViewModel, "mSkylightViewModel");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = mSkylightViewModel;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(197));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r2g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r2b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJ = (EnterBottomLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r2e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJFF = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r2d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r2i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJII = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r1__res_0x7f0a770d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIIIIZZ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r2c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r2h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIIJ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r2j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.LJIIJJI = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r2z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r2w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.LJIILIIL = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.r2y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.LJIILJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        this.LJIIZILJ = new ObjectAnimator();
        this.LJIJ = new ObjectAnimator();
        this.LJIJI = new ObjectAnimator();
        this.LJIJJ = new AnimatorSet();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int iDip2Px2 = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), C1004010c7o.LIZ);
        if (C20741315zE.LIZ(NearbyPageType.TAB_NEARBY)) {
            iDip2Px = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 6.0f);
        } else {
            iDip2Px = 0;
        }
        this.LJIJJLI = iDip2Px2 - iDip2Px;
        this.LJIL = new Animation() { // from class: X.0c0p
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                this.a.LIZLLL.setPadding(0, (int) (r0.LJIJJLI * (1 - f)), 0, 0);
            }
        };
    }
}
