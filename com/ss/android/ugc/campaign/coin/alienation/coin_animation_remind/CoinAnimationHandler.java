package com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes12.dex */
public final class CoinAnimationHandler {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CoinAnimationHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind.CoinAnimationHandler$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CoinAnimationHandler$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public WeakReference<AnimatorSet> LIZIZ;
    public WeakReference<AnimatorSet> LIZJ;
    public WeakReference<AnimatorSet> LIZLLL;
    public WeakReference<ValueAnimator> LJ;

    public final void LIZIZ() {
        ValueAnimator valueAnimator;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZ.getValue(), null);
        WeakReference<AnimatorSet> weakReference = this.LIZIZ;
        if (weakReference != null && (animatorSet3 = weakReference.get()) != null && animatorSet3.isRunning()) {
            animatorSet3.cancel();
        }
        this.LIZIZ = null;
        WeakReference<AnimatorSet> weakReference2 = this.LIZJ;
        if (weakReference2 != null && (animatorSet2 = weakReference2.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        this.LIZJ = null;
        WeakReference<AnimatorSet> weakReference3 = this.LIZLLL;
        if (weakReference3 != null && (animatorSet = weakReference3.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LIZLLL = null;
        WeakReference<ValueAnimator> weakReference4 = this.LJ;
        if (weakReference4 != null && (valueAnimator = weakReference4.get()) != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        this.LJ = null;
    }

    public final void LIZ(View view, View view2) {
        LIZIZ();
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.clearAnimation();
            }
            if (view != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2b);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.clearAnimation();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2b);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.clearAnimation();
                }
            }
        }
        if (view2 != null) {
            view2.clearAnimation();
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZ.getValue(), null);
    }
}
