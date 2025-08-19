package com.ss.android.ugc.aweme.rewarded_ad.feed;

import X.C0XNL;
import X.C1140170ffQ;
import X.C21398218ht;
import X.C21537019Af;
import X.InterfaceC1903800zX5;
import X.InterfaceC21537519Ak;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardPendantGuideView;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class FeedAdRewardPendantGuideView extends FrameLayout implements Animator.AnimatorListener {
    public static final /* synthetic */ int h = 0;
    public DelegateAnimatorListener _d_p;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public InterfaceC21537519Ak e;
    public float f;
    public float g;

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

    public final InterfaceC21537519Ak getCallback() {
        return this.e;
    }

    private final View getBg() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final DmtTextView getGuideSubText() {
        return (DmtTextView) this.c.getValue();
    }

    private final DmtTextView getGuideText() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final LottieAnimationView getGuideLottie() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LottieAnimationView) value;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View bg = getBg();
        bg.setAlpha(0.0f);
        bg.animate().alpha(1.0f).setDuration(300L).setInterpolator(new C1140170ffQ(0.42f, 0.0f, 0.58f, 1.0f)).start();
        DmtTextView guideText = getGuideText();
        guideText.setAlpha(0.0f);
        guideText.animate().alpha(1.0f).setDuration(300L).setInterpolator(new C1140170ffQ(0.42f, 0.0f, 0.58f, 1.0f)).start();
        InterfaceC21537519Ak interfaceC21537519Ak = this.e;
        if (interfaceC21537519Ak != null) {
            interfaceC21537519Ak.onShow();
        }
    }

    public final void LIZIZ() {
        getGuideLottie().getGlobalVisibleRect(new Rect());
        getGuideLottie().animate().scaleX(0.0f).scaleY(0.0f).xBy(this.f - r3.centerX()).yBy(this.g - r3.centerY()).setDuration(300L).setInterpolator(new C1140170ffQ(0.26f, 0.0f, 0.6f, 0.2f)).withEndAction(new Runnable() { // from class: X.19Ah
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC21537519Ak callback = this.a.getCallback();
                if (callback != null) {
                    callback.LIZIZ();
                }
            }
        }).start();
        getGuideText().animate().alpha(0.0f).setDuration(200L).setInterpolator(new C1140170ffQ(0.42f, 0.0f, 0.58f, 1.0f)).start();
        getBg().animate().alpha(0.0f).setDuration(200L).setStartDelay(200L).setInterpolator(new C1140170ffQ(0.42f, 0.0f, 0.58f, 1.0f)).start();
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.19Ai
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC21537519Ak callback = this.a.getCallback();
                if (callback != null) {
                    callback.LIZ();
                }
            }
        }, 500L);
    }

    public final void setCallback(InterfaceC21537519Ak interfaceC21537519Ak) {
        this.e = interfaceC21537519Ak;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LIZIZ();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.f.fee103", "com_ss_android_ugc_aweme_rewarded_ad_feed_FeedAdRewardPendantGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C21537019Af pendantGuideConfig) {
        String strRelease;
        String strRelease2;
        Intrinsics.checkNotNullParameter(pendantGuideConfig, "pendantGuideConfig");
        this.f = pendantGuideConfig.LIZ;
        this.g = pendantGuideConfig.LIZIZ;
        LottieAnimationView guideLottie = getGuideLottie();
        int i = pendantGuideConfig.LJFF;
        if (i != 3 && i != 4) {
            StringBuilder sb = StringBuilderCache.get();
            String anywhereChannelPath = GeckoUtils.getAnywhereChannelPath("aweme_lite_commerce_widget_resource");
            Intrinsics.checkNotNullExpressionValue(anywhereChannelPath, "getAnywhereChannelPath(...)");
            sb.append(anywhereChannelPath);
            sb.append("/commerce_coin_drop_android");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            String anywhereChannelPath2 = GeckoUtils.getAnywhereChannelPath("aweme_lite_commerce_widget_resource");
            Intrinsics.checkNotNullExpressionValue(anywhereChannelPath2, "getAnywhereChannelPath(...)");
            sb2.append(anywhereChannelPath2);
            sb2.append("/feed_ad/reward_pendant_v2/mask_guide");
            strRelease = StringBuilderCache.release(sb2);
        }
        C21398218ht.LIZIZ(guideLottie, strRelease, new InterfaceC1903800zX5() { // from class: X.19Ag
            @Override // X.InterfaceC1903800zX5
            public final void LIZ(String str) {
                this.LIZ.getGuideLottie().setVisibility(8);
                final FeedAdRewardPendantGuideView feedAdRewardPendantGuideView = this.LIZ;
                TimonTransmit.android_view_View_postDelayed(feedAdRewardPendantGuideView, new Runnable() { // from class: X.19Aj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        feedAdRewardPendantGuideView.LIZIZ();
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }

            @Override // X.InterfaceC1903800zX5
            public final void LIZIZ(LottieComposition lottieComposition) {
                if (lottieComposition == null) {
                    return;
                }
                this.LIZ.getGuideLottie().setVisibility(0);
                this.LIZ.getGuideLottie().addAnimatorListener(this.LIZ);
                this.LIZ.getGuideLottie().playAnimation();
                C19AD.LIZIZ(this.LIZ.getContext());
            }
        });
        int i2 = pendantGuideConfig.LJFF;
        if (i2 != 3 && i2 != 4) {
            String str = pendantGuideConfig.LJII;
            if (str != null && str.length() != 0) {
                getGuideText().setText(pendantGuideConfig.LJII);
                return;
            } else {
                getGuideText().setText(getContext().getString(R.string.__res_0x7f112f53, Integer.valueOf(pendantGuideConfig.LIZLLL)));
                return;
            }
        }
        DmtTextView guideText = getGuideText();
        C21398218ht.LIZLLL(guideText);
        guideText.setTypeface(getGuideText().getTypeface(), 3);
        DmtTextView guideSubText = getGuideSubText();
        if (guideSubText != null) {
            C21398218ht.LIZLLL(guideSubText);
            guideSubText.setTypeface(getGuideText().getTypeface(), 3);
        }
        DmtTextView guideText2 = getGuideText();
        if (pendantGuideConfig.LJI == 10026) {
            StringBuilder sb3 = StringBuilderCache.get();
            String str2 = pendantGuideConfig.LJII;
            String str3 = String.format("看完%d个视频", Arrays.copyOf(new Object[]{Integer.valueOf(pendantGuideConfig.LIZJ)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            sb3.append(C21398218ht.LIZ(str2, str3));
            sb3.append(' ');
            strRelease2 = StringBuilderCache.release(sb3);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            String str4 = pendantGuideConfig.LJII;
            String str5 = String.format("看%d秒本视频", Arrays.copyOf(new Object[]{Integer.valueOf(pendantGuideConfig.LIZLLL)}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            sb4.append(C21398218ht.LIZ(str4, str5));
            sb4.append(' ');
            strRelease2 = StringBuilderCache.release(sb4);
        }
        guideText2.setText(strRelease2);
        DmtTextView guideSubText2 = getGuideSubText();
        if (guideSubText2 == null) {
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        String str6 = pendantGuideConfig.LJIIIIZZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("可得");
        sb6.append(pendantGuideConfig.LJ);
        sb6.append("金币");
        sb5.append(C21398218ht.LIZ(str6, StringBuilderCache.release(sb6)));
        sb5.append(' ');
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb5));
        String strValueOf = String.valueOf(pendantGuideConfig.LJ);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, strValueOf, 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(32, true), iIndexOf$default, strValueOf.length() + iIndexOf$default, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFDB7F")), iIndexOf$default, strValueOf.length() + iIndexOf$default, 33);
        guideSubText2.setText(spannableStringBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAdRewardPendantGuideView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 532));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 534));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 533));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 531));
    }
}
