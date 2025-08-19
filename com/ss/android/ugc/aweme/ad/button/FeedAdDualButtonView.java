package com.ss.android.ugc.aweme.ad.button;

import X.AnonymousClass1967;
import X.C08P3;
import X.C0XNL;
import X.InterfaceC19773912Ic;
import X.RunnableC1357040lJD;
import X.RunnableC923103cQ;
import Y.ACListenerS42S0100000_4;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS219S0100000_35;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.button.FeedAdDualButtonView;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class FeedAdDualButtonView extends LinearLayout {
    public Map<Integer, View> a;
    public final Lazy b;
    public final Lazy c;
    public Context d;
    public Aweme e;
    public C08P3 f;
    public final int g;
    public int h;
    public long i;
    public RunnableC923103cQ j;
    public RunnableC1357040lJD k;

    static {
        new Object() { // from class: X.1968
        };
    }

    private final AdTextProgressDualButton getMDualButtonLeftView() {
        return (AdTextProgressDualButton) this.b.getValue();
    }

    public final AdTextProgressDualButton getMDualButtonRightView() {
        return (AdTextProgressDualButton) this.c.getValue();
    }

    private final int getShowSeconds() {
        AwemeRawAd awemeRawAdLIZIZ;
        int showButtonSeconds = 0;
        if (LIZLLL()) {
            return 0;
        }
        Aweme aweme = this.e;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            showButtonSeconds = awemeRawAdLIZIZ.getShowButtonSeconds();
        }
        return showButtonSeconds * 1000;
    }

    public final boolean LIZLLL() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (getMDualButtonLeftView().getDisplayMode() == 1 && getMDualButtonRightView().getDisplayMode() == 1) {
            if (marginLayoutParams.bottomMargin != -68) {
                getMDualButtonRightView().setBgColor(this.g);
                marginLayoutParams.bottomMargin = -68;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
            }
            return false;
        }
        if (marginLayoutParams.bottomMargin != 0) {
            marginLayoutParams.bottomMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        String downloadUrl;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        super.onDetachedFromWindow();
        ITTDownloader iTTDownloaderLJIIJ = AppDownloadServiceDelegate.LJIIL().LJIIJ();
        Aweme aweme = this.e;
        String downloadUrl2 = null;
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            downloadUrl = awemeRawAdLIZIZ2.getDownloadUrl();
        } else {
            downloadUrl = null;
        }
        iTTDownloaderLJIIJ.unbind(downloadUrl, getMDualButtonLeftView().hashCode());
        ITTDownloader iTTDownloaderLJIIJ2 = AppDownloadServiceDelegate.LJIIL().LJIIJ();
        Aweme aweme2 = this.e;
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            downloadUrl2 = awemeRawAdLIZIZ.getDownloadUrl();
        }
        iTTDownloaderLJIIJ2.unbind(downloadUrl2, getMDualButtonRightView().hashCode());
    }

    public static void LJFF(View view) {
        if (view.getVisibility() == 8) {
            view.setVisibility(0);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.bottomMargin != 0) {
            marginLayoutParams.bottomMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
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

    public final void LIZJ(AdTextProgressDualButton adTextProgressDualButton) {
        AwemeRawAd awemeRawAdLIZIZ;
        ITTDownloader iTTDownloaderLJIIJ = AppDownloadServiceDelegate.LJIIL().LJIIJ();
        Context context = this.d;
        int iHashCode = adTextProgressDualButton.hashCode();
        InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
        Context context2 = this.d;
        Aweme aweme = this.e;
        AdDownloadModel adDownloadModel = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        AdDownloadModel adDownloadModelCreateDownloadModel = downloadDepend.createDownloadModel(context2, awemeRawAdLIZIZ);
        if (adDownloadModelCreateDownloadModel != null) {
            adDownloadModelCreateDownloadModel.setSdkMonitorScene("ad_feed_dual_button");
            adDownloadModel = adDownloadModelCreateDownloadModel;
        }
        iTTDownloaderLJIIJ.bind(context, iHashCode, adTextProgressDualButton, adDownloadModel);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.but.FeedAdDualButtonView", "com_ss_android_ugc_aweme_ad_button_FeedAdDualButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0lJD] */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.03cQ] */
    public final void LJ(long j) {
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        int showButtonColorSeconds;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        this.i = j;
        if (!LIZLLL()) {
            RunnableC923103cQ runnableC923103cQ = this.j;
            if (runnableC923103cQ != null) {
                TimonTransmit.android_view_View_removeCallbacks(this, runnableC923103cQ);
            }
            if (this.j == null) {
                this.j = new Runnable() { // from class: X.03cQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedAdDualButtonView feedAdDualButtonView = this.a;
                        feedAdDualButtonView.getClass();
                        ViewGroup.LayoutParams layoutParams = feedAdDualButtonView.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        int i = ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        if (i < 0) {
                            if (feedAdDualButtonView.getVisibility() == 8) {
                                feedAdDualButtonView.setVisibility(0);
                            }
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 0);
                            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) feedAdDualButtonView, 92));
                            valueAnimatorOfInt.setDuration(300L);
                            valueAnimatorOfInt.setTarget(feedAdDualButtonView);
                            valueAnimatorOfInt.start();
                        }
                    }
                };
            }
            int showSeconds = getShowSeconds();
            long j2 = this.i;
            long j3 = showSeconds;
            if (j2 >= j3) {
                LJFF(this);
            } else {
                TimonTransmit.android_view_View_postDelayed(this, this.j, j3 - j2);
            }
        } else {
            LJFF(this);
        }
        Aweme aweme = this.e;
        if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ3.getAnimationType() == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z && !LIZLLL()) {
            final ValueAnimator valueAnimatorOfObject = ObjectAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.g), Integer.valueOf(this.h));
            valueAnimatorOfObject.addUpdateListener(new AUListenerS219S0100000_35(this, 5));
            Aweme aweme2 = this.e;
            if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                showButtonColorSeconds = awemeRawAdLIZIZ2.getShowButtonColorSeconds();
            } else {
                showButtonColorSeconds = 0;
            }
            long j4 = showButtonColorSeconds * 1000;
            RunnableC1357040lJD runnableC1357040lJD = this.k;
            if (runnableC1357040lJD != null) {
                TimonTransmit.android_view_View_removeCallbacks(this, runnableC1357040lJD);
            }
            if (this.k == null) {
                this.k = new Runnable() { // from class: X.0lJD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        valueAnimatorOfObject.setDuration(300L);
                        valueAnimatorOfObject.start();
                    }
                };
            }
            long j5 = this.i;
            if (j5 >= j4) {
                getMDualButtonRightView().setBgColor(this.h);
            } else {
                TimonTransmit.android_view_View_postDelayed(this, this.k, j4 - j5);
            }
        }
        Aweme aweme3 = this.e;
        if ((aweme3 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) == null || awemeRawAdLIZIZ.getAnimationType() != 3) && getMDualButtonRightView().getDisplayMode() != 2) {
            getMDualButtonRightView().setBgColor(this.h);
        }
        this.i = 0L;
    }

    public final void LIZIZ(AnonymousClass1967 dualButtonViewParams) throws Resources.NotFoundException {
        String learnMoreBgColor;
        String learnMoreBgColor2;
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        Long lValueOf;
        long jLongValue;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        Intrinsics.checkNotNullParameter(dualButtonViewParams, "dualButtonViewParams");
        Context context = dualButtonViewParams.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.d = context;
        Aweme aweme = dualButtonViewParams.LIZIZ;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aweme");
            aweme = null;
        }
        this.e = aweme;
        if (dualButtonViewParams.LIZJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adViewController");
        }
        C08P3 c08p3 = dualButtonViewParams.LIZLLL;
        if (c08p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adDualButtonCallback");
            c08p3 = null;
        }
        this.f = c08p3;
        Aweme aweme2 = this.e;
        if (aweme2 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            learnMoreBgColor = awemeRawAdLIZIZ5.getLearnMoreBgColor();
        } else {
            learnMoreBgColor = null;
        }
        if (TextUtils.isEmpty(learnMoreBgColor)) {
            learnMoreBgColor2 = getResources().getString(R.color.__res_0x7f0611a5);
        } else {
            Aweme aweme3 = this.e;
            if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                learnMoreBgColor2 = awemeRawAdLIZIZ.getLearnMoreBgColor();
            } else {
                learnMoreBgColor2 = null;
            }
        }
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(learnMoreBgColor2);
        Aweme aweme4 = this.e;
        if (aweme4 == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme4)) == null || (string = awemeRawAdLIZIZ4.getPlayableText()) == null) {
            string = getContext().getResources().getString(R.string.__res_0x7f110271);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        Aweme aweme5 = this.e;
        if (aweme5 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme5)) == null || awemeRawAdLIZIZ3.getButtonText() == null) {
            Intrinsics.checkNotNullExpressionValue(getContext().getResources().getString(R.string.__res_0x7f114ddf), "getString(...)");
        }
        Aweme aweme6 = this.e;
        if (aweme6 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme6)) != null) {
            lValueOf = Long.valueOf(awemeRawAdLIZIZ2.getButtonStyle());
        } else {
            lValueOf = null;
        }
        getMDualButtonLeftView().setLoadedRightButtonColor(this.h);
        AdTextProgressDualButton mDualButtonLeftView = getMDualButtonLeftView();
        long jLongValue2 = 0;
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        mDualButtonLeftView.setButtonStyle(jLongValue);
        getMDualButtonLeftView().setPlayText(string);
        getMDualButtonRightView().setLoadedRightButtonColor(this.h);
        AdTextProgressDualButton mDualButtonRightView = getMDualButtonRightView();
        if (lValueOf != null) {
            jLongValue2 = lValueOf.longValue();
        }
        mDualButtonRightView.setButtonStyle(jLongValue2);
        getMDualButtonRightView().setPlayText(string);
        LIZJ(getMDualButtonLeftView());
        LIZJ(getMDualButtonRightView());
        if (lValueOf != null && lValueOf.longValue() == 3) {
            getMDualButtonLeftView().LIZ(string, this.g, null);
            getMDualButtonLeftView().setButtonType(1);
            getMDualButtonRightView().setButtonType(2);
            LIZLLL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMDualButtonLeftView(), new ACListenerS42S0100000_4(this, 136));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMDualButtonRightView(), new ACListenerS42S0100000_4(this, 137));
            return;
        }
        getMDualButtonLeftView().setButtonType(2);
        getMDualButtonRightView().setButtonType(1);
        if (LIZLLL()) {
            getMDualButtonRightView().LIZ(string, this.h, null);
        } else {
            getMDualButtonRightView().LIZ(string, this.g, null);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMDualButtonLeftView(), new ACListenerS42S0100000_4(this, 138));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMDualButtonRightView(), new ACListenerS42S0100000_4(this, 139));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAdDualButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = LazyKt__LazyJVMKt.lazy(new Function0<AdTextProgressDualButton>() { // from class: com.ss.android.ugc.aweme.ad.button.FeedAdDualButtonView$mDualButtonLeftView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AdTextProgressDualButton invoke() {
                return (AdTextProgressDualButton) this.this$0.LIZ(R.id.u2z);
            }
        });
        this.c = LazyKt__LazyJVMKt.lazy(new Function0<AdTextProgressDualButton>() { // from class: com.ss.android.ugc.aweme.ad.button.FeedAdDualButtonView$mDualButtonRightView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AdTextProgressDualButton invoke() {
                return (AdTextProgressDualButton) this.this$0.LIZ(R.id.u20);
            }
        });
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060035);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060035);
    }
}
