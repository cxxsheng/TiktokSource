package com.ss.android.ugc.aweme.commercialize.views;

import X.C0XNL;
import X.C1033090csi;
import X.C1033100csj;
import X.C1033110csk;
import X.InterfaceC1549190qJ8;
import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.views.HeaderFrameLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class OpenURLHintLayout extends HeaderFrameLayout implements View.OnClickListener {
    public Aweme k;
    public boolean l;

    @Override // com.ss.android.ugc.aweme.commercialize.views.HeaderFrameLayout
    public boolean getCanScaleContent() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.views.HeaderFrameLayout
    public boolean getCanScroll() {
        return this.l;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, OpenURLHintLayout.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.views.HeaderFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.OpenURLHintLayout", "com_ss_android_ugc_aweme_commercialize_views_OpenURLHintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setAweme(Aweme aweme) throws Resources.NotFoundException {
        AwemeRawAd awemeRawAdLIZIZ;
        int tipsType;
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        String string;
        String string2 = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (awemeRawAdLIZIZ != null && ((3 == (tipsType = awemeRawAdLIZIZ.getTipsType()) || 2 == tipsType || 1 == tipsType) && (interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ()) != null && interfaceC1549190qJ8LIZ.LJII(awemeRawAdLIZIZ.getOpenUrl()))) {
            if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.getTipsType() == 1) {
                View header = getHeader();
                if (header == null) {
                    header = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0ac4, this);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(header, R.id._1o_res_0x7f0a04a7);
                if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    String schemaName = awemeRawAdLIZIZ3.getSchemaName();
                    if (schemaName != null && schemaName.length() != 0) {
                        string = awemeRawAdLIZIZ3.getSchemaName();
                    } else {
                        string = getResources().getString(R.string.__res_0x7f11028a);
                    }
                    string2 = getResources().getString(R.string.__res_0x7f110290, string);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                textView.setText(string2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(header, R.id._1m_res_0x7f0a04a5), this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(header, R.id._1k_res_0x7f0a04a3), this);
            } else {
                C1033100csj.LIZJ(this, aweme, (int) getResources().getDimension(R.dimen.__res_0x7f070ab5));
            }
            this.l = true;
            this.k = aweme;
            return;
        }
        this.l = false;
        this.k = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenURLHintLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setHeaderId(R.id._1n_res_0x7f0a04a6);
    }

    public final void LIZJ(Aweme aweme, boolean z) throws Resources.NotFoundException {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        int i;
        setScrollOffset(0);
        setAweme(aweme);
        View header = getHeader();
        if (header != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            header.setVisibility(i);
        }
        if (this.l && !z && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getTipsType() == 1) {
            if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                C1033110csk c1033110csk = new C1033110csk();
                c1033110csk.LIZ = awemeRawAdLIZIZ2;
                c1033110csk.LIZJ = false;
                iAdLogServiceLJI.onV1AdEvent("draw_ad", "open_card_show", c1033110csk.LIZ(), awemeRawAdLIZIZ2);
            }
            final View header2 = getHeader();
            if (header2 != null) {
                TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0ctZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (header2.getMeasuredHeight() <= 0) {
                            HeaderFrameLayout headerFrameLayout = this;
                            headerFrameLayout.measureChild(header2, headerFrameLayout.d, headerFrameLayout.e);
                        }
                        final ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "scrollOffset", this.getScrollOffset(), header2.getMeasuredHeight());
                        objectAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                        objectAnimatorOfInt.setDuration(250L);
                        objectAnimatorOfInt.addUpdateListener(new AUListenerS209S0100000_24(this, 23));
                        final HeaderFrameLayout headerFrameLayout2 = this;
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0ctp
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                headerFrameLayout2.j = null;
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                headerFrameLayout2.j = null;
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation, boolean z2) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Animator animator = headerFrameLayout2.j;
                                if (animator != null) {
                                    animator.cancel();
                                }
                                headerFrameLayout2.j = objectAnimatorOfInt;
                            }
                        });
                        objectAnimatorOfInt.start();
                    }
                }, 500L);
            }
        }
        C1033100csj.LIZ(this, aweme);
    }

    public static void LIZIZ(final OpenURLHintLayout openURLHintLayout, View v) throws Resources.NotFoundException {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        openURLHintLayout.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id._1m_res_0x7f0a04a5) {
            InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
            if (interfaceC1549190qJ8LIZ != null) {
                interfaceC1549190qJ8LIZ.LIZIZ(openURLHintLayout.getContext(), openURLHintLayout.k);
            }
            Aweme aweme = openURLHintLayout.k;
            if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                C1033110csk c1033110csk = new C1033110csk();
                c1033110csk.LIZ = awemeRawAdLIZIZ2;
                c1033110csk.LIZJ = false;
                iAdLogServiceLJI.onV1AdEvent("draw_ad", "open_card_jump", c1033110csk.LIZ(), awemeRawAdLIZIZ2);
            }
        } else if (id == R.id._1k_res_0x7f0a04a3) {
            final View header = openURLHintLayout.getHeader();
            if (header != null) {
                TimonTransmit.android_view_View_postDelayed(openURLHintLayout, new Runnable() { // from class: X.0cta
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (header.getMeasuredHeight() <= 0) {
                            HeaderFrameLayout headerFrameLayout = openURLHintLayout;
                            headerFrameLayout.measureChild(header, headerFrameLayout.d, headerFrameLayout.e);
                        }
                        final ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(openURLHintLayout, "scrollOffset", openURLHintLayout.getScrollOffset(), 0);
                        objectAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                        objectAnimatorOfInt.setDuration(250L);
                        objectAnimatorOfInt.addUpdateListener(new AUListenerS209S0100000_24(openURLHintLayout, 24));
                        final HeaderFrameLayout headerFrameLayout2 = openURLHintLayout;
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0ctq
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                headerFrameLayout2.j = null;
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                headerFrameLayout2.j = null;
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation, boolean z) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Animator animator = headerFrameLayout2.j;
                                if (animator != null) {
                                    animator.cancel();
                                }
                                headerFrameLayout2.j = objectAnimatorOfInt;
                            }
                        });
                        objectAnimatorOfInt.start();
                    }
                }, 0L);
            }
            Aweme aweme2 = openURLHintLayout.k;
            if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                IAdLogService iAdLogServiceLJI2 = AdLogService.LJI();
                C1033110csk c1033110csk2 = new C1033110csk();
                c1033110csk2.LIZ = awemeRawAdLIZIZ;
                c1033110csk2.LIZJ = false;
                iAdLogServiceLJI2.onV1AdEvent("draw_ad", "open_card_close", c1033110csk2.LIZ(), awemeRawAdLIZIZ);
            }
            openURLHintLayout.setAweme(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + openURLHintLayout.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.OpenURLHintLayout", "com_ss_android_ugc_aweme_commercialize_views_OpenURLHintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
