package com.ss.android.ugc.aweme.search.ai.commonbiz.component.assistpanel;

import X.AnonymousClass0851;
import X.C0XNL;
import X.C1237204lz;
import X.C1FYU;
import X.C840400WrD;
import X.C840410WrE;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.ALambdaS323S0300000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class AssistantPanel extends FrameLayout {
    public C1FYU a;
    public C840410WrE b;
    public final Lazy c;

    public final C840410WrE getPanelUiConfig() {
        return this.b;
    }

    public final C1237204lz getShadowView() {
        return (C1237204lz) this.c.getValue();
    }

    public final void LIZIZ() {
        C840410WrE uiConfig;
        final C1FYU c1fyu = this.a;
        this.a = null;
        ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(c1fyu, this, 48);
        if (c1fyu != null && (uiConfig = c1fyu.getUiConfig()) != null && uiConfig.LIZIZ != null) {
            final ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(aLambdaS575S0200000_50, (Function0<Unit>) 255);
            final View viewLIZIZ = c1fyu.LIZIZ();
            AnonymousClass0851 anonymousClass0851 = c1fyu.getUiConfig().LIZIZ;
            Intrinsics.checkNotNull(anonymousClass0851);
            final float measuredHeight = viewLIZIZ.getMeasuredHeight();
            LIZJ(viewLIZIZ, 0.0f, measuredHeight, anonymousClass0851.LIZJ, new ALambdaS272S0300000_50(c1fyu, anonymousClass0851, viewLIZIZ, 13), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.commonbiz.component.assistpanel.AssistantPanel$hidePanelWithScrollAnim$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    viewLIZIZ.setTranslationY(measuredHeight);
                    c1fyu.LIZLLL(0.0f);
                    aLambdaS881S0100000_50.invoke();
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        aLambdaS575S0200000_50.invoke();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.assistpanel.AssistantPanel", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_assistpanel_AssistantPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(C1FYU panelProvider) {
        Intrinsics.checkNotNullParameter(panelProvider, "panelProvider");
        LIZIZ();
        this.b = panelProvider.getUiConfig();
        this.a = panelProvider;
        View viewLIZIZ = panelProvider.LIZIZ();
        if (panelProvider.getUiConfig().LIZ != null) {
            C1237204lz shadowView = getShadowView();
            C840400WrD backgroundConfig = panelProvider.getUiConfig().LIZ;
            Intrinsics.checkNotNull(backgroundConfig);
            shadowView.getClass();
            Intrinsics.checkNotNullParameter(backgroundConfig, "backgroundConfig");
            shadowView.b = backgroundConfig;
            shadowView.setBackgroundColor(backgroundConfig.LIZIZ);
            if (backgroundConfig.LIZJ) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(shadowView, null);
            } else if (backgroundConfig.LIZLLL) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(shadowView, new ACListenerS40S0100000_2(shadowView, 3660));
            }
            shadowView.setShadowClickListener(new ALambdaS575S0200000_50(this, shadowView, 49));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(shadowView);
            shadowView.addView(viewLIZIZ);
            viewLIZIZ = shadowView;
        }
        panelProvider.LIZ();
        final ALambdaS323S0300000_50 aLambdaS323S0300000_50 = new ALambdaS323S0300000_50(this, viewLIZIZ, panelProvider, 13);
        if (panelProvider.getUiConfig().LIZJ) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Jbz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS323S0300000_50.invoke();
                }
            });
        } else {
            aLambdaS323S0300000_50.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssistantPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 377));
    }

    public static void LIZJ(View view, float f, float f2, long j, Function1 function1, final Function0 function0) {
        view.setTranslationY(f);
        view.animate().cancel();
        view.animate().translationY(f2).setDuration(j).setListener(new Animator.AnimatorListener() { // from class: X.04YS
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        }).setUpdateListener(new AUListenerS189S0100000_1(function1, 222)).start();
    }
}
