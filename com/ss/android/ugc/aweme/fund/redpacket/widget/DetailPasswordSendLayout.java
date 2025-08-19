package com.ss.android.ugc.aweme.fund.redpacket.widget;

import X.C1309304xc;
import X.C1AYN;
import X.C1AZK;
import Y.ACListenerS16S0200000_2;
import Y.AObjectS139S0300000_46;
import Y.AUListenerS233S0200000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.loading.LineLoadingView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.widget.DetailPasswordSendLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class DetailPasswordSendLayout {
    public final View LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final RedPacketReceiveActivity LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public boolean LJIIJJI;
    public C1AZK LJIIL;

    public final DuxButton LIZJ() {
        return (DuxButton) this.LIZLLL.getValue();
    }

    public final LineLoadingView LIZLLL() {
        return (LineLoadingView) this.LJI.getValue();
    }

    public final DuxImageView LJ() {
        return (DuxImageView) this.LJ.getValue();
    }

    public final RelativeLayout LJFF() {
        return (RelativeLayout) this.LIZIZ.getValue();
    }

    public final DuxTextView LJI() {
        return (DuxTextView) this.LJFF.getValue();
    }

    public final NextLiveData<Boolean> LJIIIIZZ() {
        return (NextLiveData) this.LJIIJ.getValue();
    }

    public final void LJIIIZ() {
        LJIIIIZZ().setValue(Boolean.FALSE);
        this.LIZ.setVisibility(0);
        RelativeLayout relativeLayoutLJFF = LJFF();
        relativeLayoutLJFF.setVisibility(0);
        relativeLayoutLJFF.setAlpha(1.0f);
        relativeLayoutLJFF.setScaleX(1.0f);
        relativeLayoutLJFF.setScaleY(1.0f);
        LIZJ().setVisibility(0);
        LIZJ().setEnabled(true);
        LIZJ().endLoading();
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJ(), LJI(), LIZLLL()}).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(8);
        }
    }

    public final void LIZ() {
        LIZJ().setEnabled(false);
        ((RedPacketDetailViewModel) this.LJIIIZ.getValue()).ul1(LIZJ().getText().toString(), new ALambdaS930S0100000_46(this, 452), ((RedPacketDetailViewModel) this.LJIIIZ.getValue()).s);
        final C1AZK c1azk = this.LJIIL;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJFF(), "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(LJFF(), "scaleX", 1.0f, 0.6f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(LJFF(), "scaleY", 1.0f, 0.6f);
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3}).iterator();
        while (it.hasNext()) {
            ((ObjectAnimator) it.next()).setDuration(300L);
        }
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(LIZJ(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.1AZF
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJI().setVisibility(8);
            }
        });
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(LJ(), "alpha", 0.0f, 1.0f);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat5, new AnimatorListenerAdapter() { // from class: X.1AZE
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                DuxImageView duxImageViewLJ = this.a.LJ();
                duxImageViewLJ.setVisibility(0);
                duxImageViewLJ.setPivotY(C1501905na.LIZLLL(60));
                duxImageViewLJ.setPivotX(C1501905na.LIZLLL(30));
            }
        });
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(LJ(), "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(LJ(), "scaleX", 0.0f, 1.1f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(LJ(), "scaleY", 0.0f, 1.1f);
        Iterator it2 = CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat5, objectAnimatorOfFloat7, objectAnimatorOfFloat8}).iterator();
        while (it2.hasNext()) {
            ((ObjectAnimator) it2.next()).setDuration(300L);
        }
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(LJ(), "scaleX", 1.1f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(LJ(), "scaleY", 1.1f, 1.0f);
        Iterator it3 = CollectionsKt__CollectionsKt.listOf((Object[]) new ObjectAnimator[]{objectAnimatorOfFloat9, objectAnimatorOfFloat10, objectAnimatorOfFloat6}).iterator();
        while (it3.hasNext()) {
            ((ObjectAnimator) it3.next()).setDuration(200L);
        }
        ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(LJI(), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat11.setDuration(500L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat11, new AnimatorListenerAdapter() { // from class: X.1AZG
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJI().setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(LJI(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat12.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat12, new AnimatorListenerAdapter() { // from class: X.1AZH
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJI().setVisibility(8);
            }
        });
        ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(LIZLLL(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat13.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat13, new AnimatorListenerAdapter() { // from class: X.1AZI
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZLLL().setVisibility(8);
            }
        });
        final AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat13).with(objectAnimatorOfFloat11);
        animatorSet.play(objectAnimatorOfFloat6).with(objectAnimatorOfFloat12).after(500L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1AZJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ.setVisibility(8);
                C1AZK c1azk2 = c1azk;
                if (c1azk2 != null) {
                    c1azk2.animationEnd();
                }
            }
        });
        final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
        valueAnimatorOfInt.setDuration(1000L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS233S0200000_46(this, valueAnimatorOfInt, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.1AZD
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.LIZLLL().setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.LJIIJJI = false;
                if (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled()) {
                    AnimatorSet animatorSet2 = animatorSet;
                    DetailPasswordSendLayout detailPasswordSendLayout = this;
                    C979103lS.LIZ(detailPasswordSendLayout.LJIIIIZZ(), this.LJIIIIZZ, new AObjectS139S0300000_46(animatorSet2, c1azk, detailPasswordSendLayout, 0));
                    return;
                }
                if (Intrinsics.areEqual(this.LJIIIIZZ().getValue(), Boolean.TRUE)) {
                    animatorSet.start();
                    return;
                }
                this.LJIIIZ();
                C1AZK c1azk2 = c1azk;
                if (c1azk2 == null) {
                    return;
                }
                c1azk2.LIZ();
            }
        });
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
        animatorSet2.play(objectAnimatorOfFloat5).with(objectAnimatorOfFloat7).with(objectAnimatorOfFloat8).after(100L);
        animatorSet2.play(objectAnimatorOfFloat9).with(objectAnimatorOfFloat10).after(400L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.03Z8
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                valueAnimatorOfInt.start();
            }
        });
        animatorSet2.start();
    }

    public final <T extends View> T LIZIZ(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public DetailPasswordSendLayout(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 685));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 686));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 681));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 684));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 687));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 682));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 683));
        Context context = rootView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity");
        this.LJIIIIZZ = (RedPacketReceiveActivity) context;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 688));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(465));
        LJFF().setVisibility(0);
        LIZJ().setVisibility(0);
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJ(), LJI(), LIZLLL()}).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(8);
        }
    }

    public final void LJII(Boolean bool, RedPacketInfo redPacketInfo, C1AZK animationCallback) {
        String openCommand;
        Intrinsics.checkNotNullParameter(animationCallback, "animationCallback");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            this.LIZ.setVisibility(0);
            LJFF().setVisibility(0);
            TextView textView = (TextView) this.LIZJ.getValue();
            if (redPacketInfo == null || (openCommand = redPacketInfo.getOpenCommand()) == null) {
                openCommand = "";
            }
            textView.setText(openCommand);
            C1AYN.LJIJI("im_redpacket_recvpae_kouling_show", ((RedPacketDetailViewModel) this.LJIIIZ.getValue()).pl1(null), null);
            this.LJIIL = animationCallback;
            DuxButton duxButtonLIZJ = LIZJ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButtonLIZJ, new ACListenerS16S0200000_2(duxButtonLIZJ, this, 587));
            ((LiveData) ((RedPacketDetailViewModel) this.LJIIIZ.getValue()).n.getValue()).observe(this.LJIIIIZZ, new C1309304xc(new ALambdaS930S0100000_46(this, 453)));
            return;
        }
        this.LIZ.setVisibility(8);
    }
}
