package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import X.AbstractC693060R0j;
import X.C0MDT;
import X.C765970TuS;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransState;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransConnectScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class DraftTransConnectScene extends AbstractC693060R0j {
    public final int b = 750;
    public final int c = 1500;
    public final int d = 750;
    public LottieAnimationView e;
    public TextView f;
    public TextView g;
    public final ValueAnimator h;
    public final ValueAnimator i;
    public final ValueAnimator j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13109m;

    public final void LLJJL() {
        BuildersKt__Builders_commonKt.launch$default(LLJJIJIIJIL().a, C0MDT.LIZ, null, new DraftTransConnectScene$connectFailed$1(this, null), 2, null);
    }

    public final void LLJJJIL() {
        if (!this.i.isStarted() && !this.i.isRunning()) {
            C765970TuS.LIZJ().d("loop animator cancel , no running");
            this.f13109m = true;
        } else {
            C765970TuS.LIZJ().d("loop animator cancel , running");
            this.i.cancel();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.h.cancel();
        this.i.cancel();
        this.j.cancel();
        ((AnimatorSet) this.k.getValue()).cancel();
        ((AnimatorSet) this.l.getValue()).cancel();
    }

    public DraftTransConnectScene() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 60.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
        this.h = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(60.0f, 180.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
        this.i = valueAnimatorOfFloat2;
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(180.0f, 240.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ofFloat(...)");
        this.j = valueAnimatorOfFloat3;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 787));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 788));
    }

    @Override // X.AbstractC693060R0j
    public final void LLJJJ() {
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL = LLJJIJIIJIL();
        DraftTransConnectScene$observeViewModel$1 draftTransConnectScene$observeViewModel$1 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransConnectScene$observeViewModel$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getConnectSuccess();
            }
        };
        SubscriptionConfig subscriptionConfig = new SubscriptionConfig();
        subscriptionConfig.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL, draftTransConnectScene$observeViewModel$1, subscriptionConfig, new ALambdaS966S0100000_29(this, 42));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL2 = LLJJIJIIJIL();
        DraftTransConnectScene$observeViewModel$4 draftTransConnectScene$observeViewModel$4 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransConnectScene$observeViewModel$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getUnavailableIpError();
            }
        };
        SubscriptionConfig subscriptionConfig2 = new SubscriptionConfig();
        subscriptionConfig2.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL2, draftTransConnectScene$observeViewModel$4, subscriptionConfig2, new ALambdaS966S0100000_29(this, 43));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL3 = LLJJIJIIJIL();
        DraftTransConnectScene$observeViewModel$7 draftTransConnectScene$observeViewModel$7 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransConnectScene$observeViewModel$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getReceiverSocketTimeoutError();
            }
        };
        SubscriptionConfig subscriptionConfig3 = new SubscriptionConfig();
        subscriptionConfig3.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL3, draftTransConnectScene$observeViewModel$7, subscriptionConfig3, new ALambdaS966S0100000_29(this, 44));
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL4 = LLJJIJIIJIL();
        DraftTransConnectScene$observeViewModel$10 draftTransConnectScene$observeViewModel$10 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransConnectScene$observeViewModel$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((DraftTransState) obj).getSenderSocketError();
            }
        };
        SubscriptionConfig subscriptionConfig4 = new SubscriptionConfig();
        subscriptionConfig4.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJIIJ(this, draftTransViewModelLLJJIJIIJIL4, draftTransConnectScene$observeViewModel$10, subscriptionConfig4, new ALambdaS966S0100000_29(this, 41));
    }

    @Override // X.AbstractC693060R0j
    public final void LLJJIJIL() {
        TextView textView = this.g;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDevice");
            textView = null;
        }
        textView.setText(LLJJIJIIJIL().b);
        TimonTransmit.android_animation_Animator_addListener((Animator) this.k.getValue(), new AnimatorListenerAdapter() { // from class: X.0lyB
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ((AnimatorSet) this.a.l.getValue()).start();
                TextView textView2 = this.a.f;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPrompt");
                    textView2 = null;
                }
                textView2.setText(R.string.__res_0x7f112015);
            }
        });
        ValueAnimator valueAnimator = this.h;
        valueAnimator.setDuration(this.b);
        valueAnimator.addUpdateListener(new AUListenerS213S0100000_29(this, 106));
        TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.0lyA
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                DraftTransConnectScene draftTransConnectScene = this.a;
                if (draftTransConnectScene.f13109m) {
                    if (draftTransConnectScene.LLJJIJIIJIL().h.LJ()) {
                        DraftTransConnectScene draftTransConnectScene2 = this.a;
                        draftTransConnectScene2.j.start();
                        ((AnimatorSet) draftTransConnectScene2.k.getValue()).start();
                    }
                } else {
                    draftTransConnectScene.i.start();
                }
                this.a.f13109m = false;
            }
        });
        ValueAnimator valueAnimator2 = this.i;
        valueAnimator2.setDuration(this.c);
        valueAnimator2.setRepeatCount(2147483637);
        valueAnimator2.addUpdateListener(new AUListenerS213S0100000_29(this, 107));
        TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.0ly9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (this.a.LLJJIJIIJIL().h.LJ()) {
                    DraftTransConnectScene draftTransConnectScene = this.a;
                    draftTransConnectScene.j.start();
                    ((AnimatorSet) draftTransConnectScene.k.getValue()).start();
                }
            }
        });
        ValueAnimator valueAnimator3 = this.j;
        valueAnimator3.setDuration(this.d);
        valueAnimator3.addUpdateListener(new AUListenerS213S0100000_29(this, 108));
        TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new AnimatorListenerAdapter() { // from class: X.0ly0
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                DraftTransManager.LIZ().LIZLLL("success", this.a.LLJJIJIIJIL().il1());
                final DraftTransConnectScene draftTransConnectScene = this.a;
                SceneExtensionsKt.LIZLLL(draftTransConnectScene, new Runnable() { // from class: X.0ly1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        draftTransConnectScene.LLJJIJIIJIL().jl1();
                    }
                }, 1000L);
            }
        });
        this.h.start();
        if (!LLJJIJIIJIL().e) {
            LLJJIJIIJIL().cl1(DraftTransStage.INIT, false, null);
        }
        DraftTransManager.LIZ().LIZLLL("in_process", LLJJIJIIJIL().il1());
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.n_t_res_0x7f0a5f40);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewRequireViewById;
        this.e = lottieAnimationView;
        TextView textView = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lavConnectAnimator");
            lottieAnimationView = null;
        }
        lottieAnimationView.setAnimation("draftTransLottie/draft_trans_light_connecting.json");
        LottieAnimationView lottieAnimationView2 = this.e;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lavConnectAnimator");
            lottieAnimationView2 = null;
        }
        lottieAnimationView2.setImageAssetsFolder("draftTransLottie/images/");
        View viewRequireViewById2 = requireViewById(R.id._17d_res_0x7f0ab700);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        TextView textView2 = (TextView) viewRequireViewById2;
        this.f = textView2;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPrompt");
        } else {
            textView = textView2;
        }
        textView.setText(R.string.__res_0x7f112018);
        View viewRequireViewById3 = requireViewById(R.id._17c_res_0x7f0ab6ff);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.g = (TextView) viewRequireViewById3;
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dac, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
