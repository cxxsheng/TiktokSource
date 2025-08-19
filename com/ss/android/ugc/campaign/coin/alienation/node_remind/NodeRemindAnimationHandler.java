package com.ss.android.ugc.campaign.coin.alienation.node_remind;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.coin_anim.CoinCollectAnimationView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class NodeRemindAnimationHandler {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NodeRemindAnimationHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeRemindAnimationHandler$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "NodeRemindAnimationHandler$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(926));
    public WeakReference<AnimatorSet> LIZJ;
    public WeakReference<AnimatorSet> LIZLLL;
    public WeakReference<AnimatorSet> LJ;
    public WeakReference<ValueAnimator> LJFF;

    public final Handler LIZJ() {
        return (Handler) this.LIZ.getValue();
    }

    public final void LIZIZ() {
        ValueAnimator valueAnimator;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3;
        QmiHandler.removeCallbacksAndMessages2(LIZJ(), null);
        WeakReference<AnimatorSet> weakReference = this.LIZJ;
        if (weakReference != null && (animatorSet3 = weakReference.get()) != null && animatorSet3.isRunning()) {
            animatorSet3.cancel();
        }
        this.LIZJ = null;
        WeakReference<AnimatorSet> weakReference2 = this.LIZLLL;
        if (weakReference2 != null && (animatorSet2 = weakReference2.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        this.LIZLLL = null;
        WeakReference<AnimatorSet> weakReference3 = this.LJ;
        if (weakReference3 != null && (animatorSet = weakReference3.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LJ = null;
        WeakReference<ValueAnimator> weakReference4 = this.LJFF;
        if (weakReference4 != null && (valueAnimator = weakReference4.get()) != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        this.LJFF = null;
    }

    public final void LIZ(View view, View view2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CoinCollectAnimationView coinCollectAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LIZIZ();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d39)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.clearAnimation();
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d36);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof CoinCollectAnimationView) && (coinCollectAnimationView = (CoinCollectAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            Animator animator = coinCollectAnimationView.f8941m;
            if (animator != null) {
                animator.cancel();
            }
            coinCollectAnimationView.f8941m = null;
            coinCollectAnimationView.l = null;
        }
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3__res_0x7f0a1edc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.clearAnimation();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3__res_0x7f0a1edc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.clearAnimation();
            }
        }
        if (view2 != null) {
            view2.clearAnimation();
        }
        QmiHandler.removeCallbacksAndMessages2(LIZJ(), null);
    }
}
