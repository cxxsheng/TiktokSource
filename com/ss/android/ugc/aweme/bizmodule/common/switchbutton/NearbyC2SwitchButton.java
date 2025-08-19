package com.ss.android.ugc.aweme.bizmodule.common.switchbutton;

import X.C1657906Uk;
import X.C2005607md;
import X.C983130ba8;
import X.C987930bhs;
import X.C987980bhx;
import X.C994330bsC;
import X.InterfaceC973680bKt;
import Y.ACListenerS41S0100000_3;
import Y.AUListenerS208S0100000_23;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.SwitchFeedStyleEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizmodule.common.switchbutton.ButtonPosition;
import com.ss.android.ugc.aweme.bizmodule.common.switchbutton.NearbyC2SwitchButton;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2SwitchButton {
    public final InterfaceC973680bKt LIZ;
    public final ViewGroup LIZIZ;
    public final NearbyContainerViewModel LIZJ;
    public final C987980bhx LIZLLL;
    public View LJ;
    public View LJFF;
    public final int LJI;
    public ValueAnimator LJII;
    public ValueAnimator LJIIIIZZ;
    public boolean LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;

    public final ValueAnimator LIZ(final boolean z) {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        float f = 1.0f;
        if (!z) {
            floatRef.element = 1.0f;
            f = 0.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(floatRef.element, f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0100000_23(this, 5));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0bhz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                View view = this.a.LJFF;
                if (view != null) {
                    view.setAlpha(floatRef.element);
                }
                View view2 = this.a.LJ;
                if (view2 != null) {
                    view2.setAlpha(1 - floatRef.element);
                }
                View view3 = this.a.LJFF;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = this.a.LJ;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0bhw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (z) {
                    View view = this.LJ;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    NearbyC2SwitchButton nearbyC2SwitchButton = this;
                    nearbyC2SwitchButton.LJIIIZ = true;
                    nearbyC2SwitchButton.LIZLLL.LIZIZ(ButtonPosition.BOTTOM_RIGHT);
                    return;
                }
                View view2 = this.LJFF;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                NearbyC2SwitchButton nearbyC2SwitchButton2 = this;
                nearbyC2SwitchButton2.LJIIIZ = false;
                nearbyC2SwitchButton2.LIZLLL.LIZIZ(ButtonPosition.BOTTOM);
            }
        });
        valueAnimatorOfFloat.setDuration(160L);
        return valueAnimatorOfFloat;
    }

    public final void LIZIZ(ButtonPosition buttonPosition) {
        SwitchFeedStyleEvent.ClickArea clickArea = SwitchFeedStyleEvent.ClickArea.SWITCH;
        ((C987930bhs) this.LJIIJ.getValue()).al1(clickArea, this.LIZLLL.LIZ(buttonPosition));
        ((C983130ba8) this.LJIIJJI.getValue()).a.setValue(Unit.INSTANCE);
        NearbyContainerViewModel nearbyContainerViewModel = this.LIZJ;
        if (nearbyContainerViewModel != null) {
            nearbyContainerViewModel.switchFeedStyle(new SwitchFeedStyleEvent(clickArea), null);
        }
        TimonTransmit.android_view_View_postDelayed(this.LIZIZ, new Runnable() { // from class: X.0bhy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
                NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.a.LIZ.getPageType());
                if (nearbyTabPopupMenuManagerLIZ != null) {
                    nearbyTabPopupMenuManagerLIZ.LJIIJ();
                }
            }
        }, 1000L);
        HashMap map = new HashMap();
        map.put("life_homepage_fresh_type", "full");
        C994330bsC.LJIIJ(this.LIZ.getPageType(), "click_fresh_type_button", map);
    }

    public NearbyC2SwitchButton(InterfaceC973680bKt c2Context, ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = c2Context;
        this.LIZIZ = rootView;
        this.LIZJ = c2Context.LJII();
        this.LIZLLL = new C987980bhx(c2Context.getPageType());
        Lazy lazy = UtilsKt.LIZ;
        this.LJI = UnitUtils.dp2px(4);
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 272));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 270));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 271));
        this.LJIIL = lazy2;
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LayoutInflater.from(rootView.getContext()).inflate(R.layout.__res_0x7f0d26a2, rootView), R.id.r0f);
        this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LayoutInflater.from(rootView.getContext()).inflate(R.layout.__res_0x7f0d26a1, rootView), R.id.r0e);
        this.LJII = LIZ(true);
        this.LJIIIIZZ = LIZ(false);
        View view = this.LJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 283));
        }
        View view2 = this.LJFF;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(this, 284));
        }
        C2005607md c2005607md = (C2005607md) lazy2.getValue();
        if (c2005607md != null) {
            c2005607md.b.observe(c2Context.getFragment(), new C1657906Uk(new ALambdaS907S0100000_23(this, 264)));
        }
    }
}
