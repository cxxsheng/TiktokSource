package com.minigame.merge.miniapp.game.gift;

import X.C0BNH;
import X.C484670Iso;
import X.C492840JEh;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS193S0100000_6;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.game.gift.PaidGiftService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class PaidGiftService extends ContextService<BdpAppContext> {
    public long a;
    public View b;
    public final Lazy c;
    public CountDownTimer foldPaidGiftShowTimer;

    public final long getCountDownTime() {
        return this.a;
    }

    public final Handler getDelayHandler() {
        return (Handler) this.c.getValue();
    }

    public final void hidePaidGiftView() {
        removePaidGiftView(this.b);
        this.b = null;
    }

    public final void setCountDownTime(long j) {
        this.a = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidGiftService(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1L;
        this.c = LazyKt__LazyJVMKt.lazy((PaidGiftService$delayHandler$2) new Function0<Handler>() { // from class: com.minigame.merge.miniapp.game.gift.PaidGiftService$delayHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PaidGiftService$delayHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void removePaidGiftView(View view) {
        QmiHandler.removeCallbacksAndMessages2(getDelayHandler(), null);
        CountDownTimer countDownTimer = this.foldPaidGiftShowTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.foldPaidGiftShowTimer = null;
        this.a = -1L;
        if (view != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
    }

    public final String getTimeString(long j) {
        long j2 = j / 1000;
        long j3 = 60;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf((j2 / j3) % j3), Long.valueOf(j2 % j3)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final boolean showPaidGiftView(C0BNH gameGiftInfo) throws Throwable {
        AbsBdpTitleBar absGameTitleBar;
        Intrinsics.checkNotNullParameter(gameGiftInfo, "gameGiftInfo");
        if (this.b != null || (absGameTitleBar = ((BdpTitleBarService) getAppContext().getService(BdpTitleBarService.class)).getAbsGameTitleBar()) == null) {
            return false;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(absGameTitleBar.getContext()), R.layout.__res_0x7f0d255c, absGameTitleBar, false);
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bt4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bt7);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bt6);
        Drawable buttonBackground = absGameTitleBar.getButtonBackground();
        if (buttonBackground != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(buttonBackground);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(this, 1223));
        throw null;
    }

    public final void setCountDownTimer(final View view, final TextView textView, final long j) {
        this.foldPaidGiftShowTimer = new CountDownTimer(j) { // from class: X.0BNG
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    View view2 = view;
                    if (view2 instanceof ViewGroup) {
                        ((ViewGroup) view2).setVisibility(8);
                        int childCount = ((ViewGroup) view).getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) view, i).setVisibility(8);
                        }
                        this.removePaidGiftView(view);
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j2) {
                textView.setText(this.getTimeString(j2));
                this.setCountDownTime(j2);
            }
        };
        textView.setText(getTimeString(j));
    }

    public final void hidePaidGiftTipsWithAnim(final View view, final ImageView imageView, final TextView textView, final TextView textView2, final String str, final boolean z, final long j) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(C492840JEh.LIZ(view.getContext(), 112.0f), C492840JEh.LIZ(view.getContext(), 32.0f));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS193S0100000_6(view, 7));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0BAO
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
                textView.setVisibility(8);
                this.setCountDownTimer(view, textView2, j);
                textView2.setAlpha(0.0f);
                textView2.setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView2, "alpha", 1.0f);
                objectAnimatorOfFloat.setDuration(100L);
                final PaidGiftService paidGiftService = this;
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0BND
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation2) {
                        Intrinsics.checkNotNullParameter(animation2, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation2) {
                        Intrinsics.checkNotNullParameter(animation2, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation2) {
                        Intrinsics.checkNotNullParameter(animation2, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation2) {
                        Intrinsics.checkNotNullParameter(animation2, "animation");
                        CountDownTimer countDownTimer = paidGiftService.foldPaidGiftShowTimer;
                        if (countDownTimer != null) {
                            CallbackContextCarrier.captureAndSet(countDownTimer);
                            countDownTimer.start();
                        }
                    }
                });
                if (z) {
                    ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bt5);
                    imageView2.setAlpha(0.0f);
                    imageView2.setVisibility(0);
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(str);
                    bdpLoadImageOptions.into(imageView2);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(imageView2.getContext(), bdpLoadImageOptions);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView2, "alpha", 1.0f);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, "alpha", 0.0f);
                    final ImageView imageView3 = imageView;
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat3, new Animator.AnimatorListener() { // from class: X.04X8
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation2) {
                            Intrinsics.checkNotNullParameter(animation2, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation2) {
                            Intrinsics.checkNotNullParameter(animation2, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation2) {
                            Intrinsics.checkNotNullParameter(animation2, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation2) {
                            Intrinsics.checkNotNullParameter(animation2, "animation");
                            imageView3.setVisibility(4);
                        }
                    });
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat2);
                    animatorSet.setDuration(100L);
                    animatorSet.start();
                    return;
                }
                objectAnimatorOfFloat.start();
            }
        });
        valueAnimatorOfInt.start();
    }
}
