package com.ss.android.ugc.aweme.ad.button;

import X.C085A;
import X.C0XNL;
import X.C951880alj;
import X.InterfaceC951870ali;
import X.RunnableC1997807lN;
import X.RunnableC923003cP;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS207S0100000_22;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.button.Ads4AdsDualButtonView;
import com.ss.android.ugc.aweme.feed.model.Ads4AdsData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class Ads4AdsDualButtonView extends ConstraintLayout implements InterfaceC951870ali {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public int d;
    public final int e;
    public AwemeRawAd f;
    public Function0<Unit> g;
    public Function1<? super Boolean, Unit> h;
    public long i;
    public RunnableC923003cP j;
    public RunnableC1997807lN k;

    @Override // X.InterfaceC951870ali
    public final void hide() {
        setVisibility(8);
    }

    private final AdTextProgressDualButton getLeftView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AdTextProgressDualButton) value;
    }

    private final DmtTextView getNoticeHintTv() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    @Override // X.InterfaceC951870ali
    public final void LJIJ() {
        RunnableC923003cP runnableC923003cP = this.j;
        if (runnableC923003cP != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnableC923003cP);
        }
        RunnableC1997807lN runnableC1997807lN = this.k;
        if (runnableC1997807lN != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnableC1997807lN);
        }
    }

    public final AdTextProgressDualButton getRightView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AdTextProgressDualButton) value;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onFinishInflate();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = -getHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
        }
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [X.07lN] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.03cP] */
    @Override // X.InterfaceC951870ali
    public final void LJJJJJL() {
        int showButtonSeconds;
        int showButtonColorSeconds;
        setVisibility(8);
        this.i = 0L;
        RunnableC923003cP runnableC923003cP = this.j;
        if (runnableC923003cP != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnableC923003cP);
        }
        if (this.j == null) {
            this.j = new Runnable() { // from class: X.03cP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Ads4AdsDualButtonView ads4AdsDualButtonView = this.a;
                    ads4AdsDualButtonView.getClass();
                    int i = -ads4AdsDualButtonView.getHeight();
                    if (i < 0) {
                        if (ads4AdsDualButtonView.getVisibility() == 8) {
                            ads4AdsDualButtonView.setVisibility(0);
                        }
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 0);
                        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) ads4AdsDualButtonView, 91));
                        valueAnimatorOfInt.setDuration(300L);
                        valueAnimatorOfInt.setTarget(ads4AdsDualButtonView);
                        valueAnimatorOfInt.start();
                    }
                    Function0<Unit> function0 = ads4AdsDualButtonView.g;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            };
        }
        AwemeRawAd awemeRawAd = this.f;
        if (awemeRawAd != null) {
            showButtonSeconds = awemeRawAd.getShowButtonSeconds();
        } else {
            showButtonSeconds = 0;
        }
        long j = this.i;
        long j2 = showButtonSeconds * 1000;
        if (j >= j2) {
            if (getVisibility() == 8) {
                setVisibility(0);
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.bottomMargin != 0) {
                marginLayoutParams.bottomMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
            }
            Function0<Unit> function0 = this.g;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            TimonTransmit.android_view_View_postDelayed(this, this.j, j2 - j);
        }
        AwemeRawAd awemeRawAd2 = this.f;
        if (awemeRawAd2 != null && awemeRawAd2.getAnimationType() == 3) {
            final ValueAnimator valueAnimatorOfObject = ObjectAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.e), Integer.valueOf(this.d));
            valueAnimatorOfObject.addUpdateListener(new AUListenerS207S0100000_22(this, 7));
            AwemeRawAd awemeRawAd3 = this.f;
            if (awemeRawAd3 != null) {
                showButtonColorSeconds = awemeRawAd3.getShowButtonColorSeconds();
            } else {
                showButtonColorSeconds = 0;
            }
            long j3 = showButtonColorSeconds * 1000;
            RunnableC1997807lN runnableC1997807lN = this.k;
            if (runnableC1997807lN != null) {
                TimonTransmit.android_view_View_removeCallbacks(this, runnableC1997807lN);
            }
            if (this.k == null) {
                this.k = new Runnable() { // from class: X.07lN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        valueAnimatorOfObject.setDuration(300L);
                        valueAnimatorOfObject.start();
                    }
                };
            }
            long j4 = this.i;
            if (j4 >= j3) {
                getRightView().setBgColor(this.d);
            } else {
                TimonTransmit.android_view_View_postDelayed(this, this.k, j3 - j4);
            }
        }
        AwemeRawAd awemeRawAd4 = this.f;
        if (awemeRawAd4 == null || awemeRawAd4.getAnimationType() != 3) {
            getRightView().setBgColor(this.d);
        }
        this.i = 0L;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.but.Ads4AdsDualButtonView", "com_ss_android_ugc_aweme_ad_button_Ads4AdsDualButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC951870ali
    public final void LJJIZ(C951880alj adsViewParams) throws Resources.NotFoundException {
        long jLongValue;
        String buttonText;
        Ads4AdsData ads4adsData;
        Intrinsics.checkNotNullParameter(adsViewParams, "adsViewParams");
        Ads4AdsData.Companion companion = Ads4AdsData.Companion;
        AwemeRawAd awemeRawAd = adsViewParams.LIZ;
        companion.getClass();
        Long lValueOf = null;
        if (!Ads4AdsData.Companion.LIZIZ(awemeRawAd)) {
            this.f = null;
            return;
        }
        this.f = adsViewParams.LIZ;
        this.g = adsViewParams.LIZIZ;
        this.h = adsViewParams.LIZJ;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060180);
        AwemeRawAd awemeRawAd2 = this.f;
        if (awemeRawAd2 != null) {
            lValueOf = Long.valueOf(awemeRawAd2.getButtonStyle());
        }
        getLeftView().setLoadedRightButtonColor(this.d);
        AdTextProgressDualButton leftView = getLeftView();
        long jLongValue2 = 0;
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        leftView.setButtonStyle(jLongValue);
        getRightView().setLoadedRightButtonColor(this.d);
        AdTextProgressDualButton rightView = getRightView();
        if (lValueOf != null) {
            jLongValue2 = lValueOf.longValue();
        }
        rightView.setButtonStyle(jLongValue2);
        String string = getContext().getResources().getString(R.string.__res_0x7f1119b5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AwemeRawAd awemeRawAd3 = this.f;
        if (awemeRawAd3 == null || (ads4adsData = awemeRawAd3.getAds4adsData()) == null || (buttonText = ads4adsData.getButtonText()) == null) {
            buttonText = "";
        }
        getLeftView().LIZ(string, this.e, Float.valueOf(C085A.LIZIZ(8)));
        getRightView().LIZ(buttonText, this.e, Float.valueOf(C085A.LIZIZ(8)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getLeftView(), new ACListenerS40S0100000_2(this, 1357));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getRightView(), new ACListenerS40S0100000_2(this, 1358));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ads4AdsDualButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 617));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 619));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 618));
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060035);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060035);
    }
}
