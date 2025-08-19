package com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.hades;

import X.AbstractC1707130uPs;
import X.AbstractC1712420uYP;
import X.C1712120uXv;
import X.C1712200uY3;
import X.C1712390uYM;
import X.C1720340ulB;
import X.C1740710vI2;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS7S0102000_34;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMLongPressPanelAnimOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.hades.HadesEmojiWindowManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class HadesEmojiWindowManager extends AbstractC1712420uYP {
    public static final int LJIJ = (int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f07066e);
    public static final int LJIJI = (int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f07066d);
    public static final int LJIJJ = DuxUnitExtensionKt.dp2px(4);
    public static final int LJIJJLI = DuxUnitExtensionKt.dp2px(5);
    public static final int LJIL = DuxUnitExtensionKt.dp2px(9);
    public static final int LJJ = (int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f070667);
    public static final int LJJI = (int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f070685);
    public static final int LJJIFFI = (int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f070687);
    public static final int LJJII = C1712200uY3.LIZ();
    public static final int LJJIII = (int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f070682);
    public final SessionInfo LIZLLL;
    public final String LJ;
    public ViewPager LJFF;
    public View LJI;
    public View LJII;
    public LinearLayout LJIIIIZZ;
    public View LJIIIZ;
    public View LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Function1<C1720340ulB, Unit> LJIILL;
    public boolean LJIILLIIL;
    public int LJIIZILJ;

    public final boolean LIZ() {
        if (!Intrinsics.areEqual(this.LJ, "hades_guide_panel") && !IMLongPressPanelAnimOpt.LIZ()) {
            return false;
        }
        return true;
    }

    public static final void LIZLLL(HadesEmojiWindowManager hadesEmojiWindowManager) {
        View view = hadesEmojiWindowManager.LJI;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            view.setVisibility(8);
            view.setAlpha(0.0f);
        }
        View view2 = hadesEmojiWindowManager.LJII;
        if (view2 != null) {
            view2.setAlpha(1.0f);
            view2.setVisibility(0);
        }
    }

    public final void LJ(String str) {
        SessionInfo sessionInfo;
        if (!Intrinsics.areEqual(this.LJ, "long_press_panel")) {
            return;
        }
        Message message = this.LIZ;
        if (ImAbNewReportExperiment.LIZ() && (sessionInfo = this.LIZLLL) != null && message != null) {
            new C1712120uXv(message, sessionInfo, str).report();
        }
    }

    public final void LIZJ(boolean z) {
        int height;
        if (!z) {
            LIZLLL(this);
            return;
        }
        View view = this.LJII;
        int height2 = 0;
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        View view2 = this.LJI;
        if (view2 != null) {
            height2 = view2.getHeight();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0uYN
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
                View view3 = this.a.LJII;
                if (view3 != null) {
                    view3.setAlpha(0.0f);
                    view3.setVisibility(0);
                }
                View view4 = this.a.LJI;
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                }
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS7S0102000_34(height, height2 - height, this, 3));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0uYQ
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
                HadesEmojiWindowManager.LIZLLL(this.a);
            }
        });
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.start();
    }

    public HadesEmojiWindowManager(SessionInfo sessionInfo, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZLLL = sessionInfo;
        this.LJ = from;
        this.LJIIJJI = DuxUnitExtensionKt.dp2px(113);
        this.LJIIL = (int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f07066b);
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(226));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 512));
        this.LJIILL = new ALambdaS918S0100000_34(this, 628);
    }

    public final void LIZIZ(Message message, PopupWindow popupWindow, AbstractC1707130uPs hadesRoom) {
        ViewGroup.LayoutParams layoutParams;
        View contentView;
        Intrinsics.checkNotNullParameter(hadesRoom, "hadesRoom");
        this.LIZ = message;
        this.LIZIZ = popupWindow;
        this.LIZJ = new WeakReference<>(hadesRoom);
        if (popupWindow != null && (contentView = popupWindow.getContentView()) != null) {
            this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.mhv);
            this.LJFF = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.kgz);
            this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.plo);
            this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.plq);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.plp);
            this.LJIIIIZZ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.kgy);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.kg1);
            this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        }
        ViewPager viewPager = this.LJFF;
        int i = (LJJIII * 4) + (C1712390uYM.h * 3);
        if (viewPager != null && (layoutParams = viewPager.getLayoutParams()) != null) {
            int i2 = C1712390uYM.g * LJJII;
            Context context = viewPager.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.width = i2 + (((int) context.getResources().getDimension(R.dimen.__res_0x7f07068d)) * 2);
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewPager, layoutParams);
        }
        LIZJ(false);
        View view = this.LJIIJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2429));
        }
    }
}
