package com.ss.android.ugc.pendant_base.pipeline.topview.copyreward;

import X.C0XNL;
import X.C1136850fa4;
import X.C1137070faQ;
import X.C1138570fcq;
import X.C1148260fsT;
import X.InterfaceC1136900fa9;
import X.InterfaceC1148280fsV;
import X.InterfaceC1903800zX5;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant_base.pipeline.topview.copyreward.FeedAdRewardPendantGuideView;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class FeedAdRewardPendantGuideView extends FrameLayout implements Animator.AnimatorListener {
    public static final /* synthetic */ int g = 0;
    public DelegateAnimatorListener _d_p;
    public Map<Integer, View> a;
    public InterfaceC1136900fa9 b;
    public float c;
    public float d;
    public final C1136850fa4 e;
    public final C1148260fsT f;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public final InterfaceC1136900fa9 getCallback() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZ(R.id.azq).setAlpha(0.0f);
        LIZ(R.id.azq).animate().alpha(1.0f).setDuration(300L).setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f)).start();
        ((DmtTextView) LIZ(R.id.i2r)).setAlpha(0.0f);
        LIZ(R.id.i2r).animate().alpha(1.0f).setDuration(300L).setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f)).start();
    }

    public final void setCallback(InterfaceC1136900fa9 interfaceC1136900fa9) {
        this.b = interfaceC1136900fa9;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        SplashAdLogger.SHOW.d("FeedAdRewardPendantGuideView", "onAnimationStart");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        InterfaceC1136900fa9 interfaceC1136900fa9 = this.b;
        if (interfaceC1136900fa9 != null) {
            interfaceC1136900fa9.LIZIZ();
        }
        SplashAdLogger.SHOW.d("FeedAdRewardPendantGuideView", "onAnimationCancel");
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pip1.top.cop1.fee103", "com_ss_android_ugc_pendant_base_pipeline_topview_copyreward_FeedAdRewardPendantGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LIZ(R.id.kem).getGlobalVisibleRect(new Rect());
        LIZ(R.id.kem).animate().scaleX(0.0f).scaleY(0.0f).xBy(this.c - r3.centerX()).yBy(this.d - r3.centerY()).setDuration(300L).setInterpolator(new C1138570fcq(0.26f, 0.0f, 0.6f, 0.2f)).withEndAction(new Runnable() { // from class: X.0fa7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1136900fa9 callback = this.a.getCallback();
                if (callback != null) {
                    callback.LIZIZ();
                }
            }
        }).start();
        LIZ(R.id.i2r).animate().alpha(0.0f).setDuration(200L).setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f)).start();
        LIZ(R.id.azq).animate().alpha(0.0f).setDuration(200L).setStartDelay(200L).setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f)).start();
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0fa8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1136900fa9 callback = this.a.getCallback();
                if (callback != null) {
                    callback.LIZ();
                }
            }
        }, 500L);
        SplashAdLogger.SHOW.d("FeedAdRewardPendantGuideView", "onAnimationEnd");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0fa4] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0fsT] */
    public FeedAdRewardPendantGuideView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.e = new InterfaceC1903800zX5() { // from class: X.0fa4
            @Override // X.InterfaceC1903800zX5
            public final void LIZ(String str) {
                SplashAdLogger.SHOW.d("FeedAdRewardPendantGuideView", "onCompositionFailed");
                final FeedAdRewardPendantGuideView feedAdRewardPendantGuideView = this.LIZ;
                TimonTransmit.android_view_View_post(feedAdRewardPendantGuideView, new Runnable() { // from class: X.0fa6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((ImageView) feedAdRewardPendantGuideView.LIZ(R.id.kem)).setVisibility(8);
                        InterfaceC1136900fa9 callback = feedAdRewardPendantGuideView.getCallback();
                        if (callback != null) {
                            callback.LIZ();
                        }
                    }
                });
            }

            @Override // X.InterfaceC1903800zX5
            public final void LIZIZ(final LottieComposition lottieComposition) {
                SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCompositionReady: ");
                sb.append(lottieComposition);
                splashAdLogger.d("FeedAdRewardPendantGuideView", StringBuilderCache.release(sb));
                final FeedAdRewardPendantGuideView feedAdRewardPendantGuideView = this.LIZ;
                TimonTransmit.android_view_View_post(feedAdRewardPendantGuideView, new Runnable() { // from class: X.0fa5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (lottieComposition == null) {
                            return;
                        }
                        ((LottieAnimationView) feedAdRewardPendantGuideView.LIZ(R.id.kem)).setComposition(lottieComposition);
                        ((LottieAnimationView) feedAdRewardPendantGuideView.LIZ(R.id.kem)).addAnimatorListener(feedAdRewardPendantGuideView);
                        ((LottieAnimationView) feedAdRewardPendantGuideView.LIZ(R.id.kem)).playAnimation();
                    }
                });
            }
        };
        String str = C1137070faQ.LIZ;
        final String str2 = C1137070faQ.LIZ;
        this.f = new InterfaceC1148280fsV(str2) { // from class: X.0fsT
            public final String a;

            @Override // com.airbnb.lottie.ImageAssetDelegate
            public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(str2, "dirPath");
                this.a = str2;
            }

            @Override // X.InterfaceC1148280fsV
            public final void fetchBitmapAsync(LottieImageAsset lottieImageAsset, InterfaceC1903780zX3<Bitmap> interfaceC1903780zX3) {
                String fileName = lottieImageAsset.getFileName();
                if (fileName != null && fileName.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.a);
                    sb.append('/');
                    sb.append(lottieImageAsset.getDirName());
                    sb.append('/');
                    sb.append(lottieImageAsset.getFileName());
                    ((C1903790zX4) interfaceC1903780zX3).onSuccess(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(StringBuilderCache.release(sb)));
                    return;
                }
                ((C1903790zX4) interfaceC1903780zX3).onFailed();
            }
        };
    }
}
