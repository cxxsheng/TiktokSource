package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.guide;

import X.C048V;
import X.C1000420c21;
import X.C1006000cB1;
import X.C212800l9;
import X.InterfaceC787540Uo9;
import Y.ASListenerS6S0000000_23;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.guide.LowActiveUserGuide;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.guide.LowActiveUserGuideMaskView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class LowActiveUserGuide implements InterfaceC787540Uo9 {
    public static boolean LJIILIIL;
    public static boolean LJIILJJIL;
    public final C1006000cB1 LIZ;
    public final View LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final int LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public Function0<Unit> LJIIIZ;
    public final Lazy LJIIJ;
    public AnimationImageView LJIIJJI;
    public LowActiveUserGuideMaskView LJIIL;

    @Override // X.InterfaceC787540Uo9
    public final int getLevel() {
        return 105;
    }

    public final View LIZJ() {
        Object value = this.LJIIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final AnimationImageView LIZLLL() {
        if (this.LJIIJJI == null) {
            this.LJIIJJI = (AnimationImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZJ(), R.id.p9y);
        }
        return this.LJIIJJI;
    }

    @Subscribe
    public final void onLowActiveUserGuideShowEvent(C1000420c21 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        this.LJI = false;
    }

    @Subscribe
    public final void onLowActiveUserGuideSizeEvent(C048V c048v) {
        int i;
        int i2 = 0;
        if (c048v != null && c048v.LIZJ == 0) {
            this.LJ = c048v.LIZIZ;
            return;
        }
        if (LJIILIIL) {
            if (c048v != null) {
                i = c048v.LIZ;
            } else {
                i = 0;
            }
            this.LIZJ = i;
            if (c048v != null) {
                i2 = c048v.LIZIZ;
            }
            this.LIZLLL = i2;
            View viewLIZJ = LIZJ();
            if (viewLIZJ != null) {
                TimonTransmit.android_view_View_postDelayed(viewLIZJ, new Runnable() { // from class: X.0cEE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams;
                        ViewGroup.LayoutParams layoutParams2;
                        final LowActiveUserGuide lowActiveUserGuide = this.a;
                        lowActiveUserGuide.LIZJ().setVisibility(8);
                        if (lowActiveUserGuide.LJIIIIZZ) {
                            if (LowActiveUserGuide.LJIILJJIL) {
                                Function0<Unit> function0 = lowActiveUserGuide.LJIIIZ;
                                if (function0 != null) {
                                    function0.invoke();
                                    return;
                                }
                                return;
                            }
                            if (!lowActiveUserGuide.LJI) {
                                Function0<Unit> function02 = lowActiveUserGuide.LJIIIZ;
                                if (function02 == null) {
                                    return;
                                }
                                function02.invoke();
                                return;
                            }
                            lowActiveUserGuide.LIZJ().setVisibility(0);
                            View viewLIZJ2 = lowActiveUserGuide.LIZJ();
                            Context context = null;
                            if (viewLIZJ2 != null) {
                                layoutParams = viewLIZJ2.getLayoutParams();
                            } else {
                                layoutParams = null;
                            }
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
                            layoutParams3.topMargin += lowActiveUserGuide.LJ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lowActiveUserGuide.LIZJ(), layoutParams3);
                            if (lowActiveUserGuide.LJIIL == null) {
                                lowActiveUserGuide.LJIIL = (LowActiveUserGuideMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(lowActiveUserGuide.LIZJ(), R.id.p9z);
                            }
                            LowActiveUserGuideMaskView lowActiveUserGuideMaskView = lowActiveUserGuide.LJIIL;
                            if (lowActiveUserGuideMaskView != null) {
                                lowActiveUserGuideMaskView.setVisibility(0);
                            }
                            if (lowActiveUserGuide.LJIIL == null) {
                                lowActiveUserGuide.LJIIL = (LowActiveUserGuideMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(lowActiveUserGuide.LIZJ(), R.id.p9z);
                            }
                            LowActiveUserGuideMaskView lowActiveUserGuideMaskView2 = lowActiveUserGuide.LJIIL;
                            if (lowActiveUserGuideMaskView2 != null) {
                                lowActiveUserGuideMaskView2.onNearbyNetRefreshEvent(new C048V(lowActiveUserGuide.LIZJ, lowActiveUserGuide.LIZLLL, 0));
                            }
                            AnimationImageView animationImageViewLIZLLL = lowActiveUserGuide.LIZLLL();
                            if (animationImageViewLIZLLL != null) {
                                layoutParams2 = animationImageViewLIZLLL.getLayoutParams();
                            } else {
                                layoutParams2 = null;
                            }
                            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                            AnimationImageView animationImageViewLIZLLL2 = lowActiveUserGuide.LIZLLL();
                            if (animationImageViewLIZLLL2 != null) {
                                context = animationImageViewLIZLLL2.getContext();
                            }
                            int iDip2Px = (int) UIUtils.dip2Px(context, 120.0f);
                            int i3 = lowActiveUserGuide.LIZJ - iDip2Px;
                            int i4 = lowActiveUserGuide.LJFF;
                            marginLayoutParams.setMargins(i3 + i4, lowActiveUserGuide.LIZLLL - iDip2Px, i4, 0);
                            AnimationImageView animationImageViewLIZLLL3 = lowActiveUserGuide.LIZLLL();
                            if (animationImageViewLIZLLL3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(animationImageViewLIZLLL3, marginLayoutParams);
                            }
                            AnimationImageView animationImageViewLIZLLL4 = lowActiveUserGuide.LIZLLL();
                            if (animationImageViewLIZLLL4 != null) {
                                animationImageViewLIZLLL4.setVisibility(0);
                            }
                            AnimationImageView animationImageViewLIZLLL5 = lowActiveUserGuide.LIZLLL();
                            if (animationImageViewLIZLLL5 != null) {
                                animationImageViewLIZLLL5.setAnimation("low_active_user_guide_lottie.json");
                            }
                            AnimationImageView animationImageViewLIZLLL6 = lowActiveUserGuide.LIZLLL();
                            if (animationImageViewLIZLLL6 != null) {
                                animationImageViewLIZLLL6.playAnimation();
                            }
                            AnimationImageView animationImageViewLIZLLL7 = lowActiveUserGuide.LIZLLL();
                            if (animationImageViewLIZLLL7 != null) {
                                animationImageViewLIZLLL7.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0cEF
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                        View viewLIZJ3 = lowActiveUserGuide.LIZJ();
                                        if (viewLIZJ3 != null) {
                                            viewLIZJ3.setVisibility(8);
                                        }
                                        Function0<Unit> function03 = lowActiveUserGuide.LJIIIZ;
                                        if (function03 != null) {
                                            function03.invoke();
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                        View viewLIZJ3 = lowActiveUserGuide.LIZJ();
                                        if (viewLIZJ3 != null) {
                                            viewLIZJ3.setVisibility(8);
                                        }
                                        Keva.getRepo("nearbyr").storeBoolean("low_active_user_guided", true);
                                        Function0<Unit> function03 = lowActiveUserGuide.LJIIIZ;
                                        if (function03 != null) {
                                            function03.invoke();
                                        }
                                        LowActiveUserGuide lowActiveUserGuide2 = lowActiveUserGuide;
                                        if (lowActiveUserGuide2.LJII) {
                                            Object objFindViewHolderForAdapterPosition = lowActiveUserGuide2.LIZ.e.findViewHolderForAdapterPosition(1);
                                            if (objFindViewHolderForAdapterPosition instanceof InterfaceC1008010cEG) {
                                                ((InterfaceC1008010cEG) objFindViewHolderForAdapterPosition).u();
                                            }
                                        }
                                    }
                                });
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                            C1002310c54.LIZJ("auto_enter_fresh_play", mapBuilder);
                        }
                    }
                }, 50L);
            }
        }
    }

    public LowActiveUserGuide(C1006000cB1 fragmentPanel, View itemView) {
        Intrinsics.checkNotNullParameter(fragmentPanel, "fragmentPanel");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = fragmentPanel;
        this.LIZIZ = itemView;
        this.LJFF = UnitUtils.dp2px(2.0d);
        this.LJI = true;
        this.LJII = true;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 367));
        EventBusWrapper.register(this);
        fragmentPanel.e.addOnScrollListener(new ASListenerS6S0000000_23(2));
    }

    @Override // X.InterfaceC787540Uo9
    public final void LIZ(Activity activity, NearbyPageType pageType, Function0<Unit> dismissListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        this.LJIIIZ = dismissListener;
        this.LJIIIIZZ = true;
    }

    @Override // X.InterfaceC787540Uo9
    public final boolean LIZIZ(Activity activity, NearbyPageType pageType, String from) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if ((!Intrinsics.areEqual(from, "from_set_user_visible_hint") && !Intrinsics.areEqual(from, "from_on_view_created")) || !C212800l9.LIZ || LJIILJJIL || Keva.getRepo("nearbyr").getBoolean("low_active_user_guided", false)) {
            return false;
        }
        return true;
    }
}
