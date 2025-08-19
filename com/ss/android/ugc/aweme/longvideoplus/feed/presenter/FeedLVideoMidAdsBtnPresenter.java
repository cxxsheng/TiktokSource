package com.ss.android.ugc.aweme.longvideoplus.feed.presenter;

import X.AnonymousClass1457;
import X.C1025120cfr;
import X.C10G3;
import X.C1697090u9g;
import X.C814860Vr7;
import X.C814870Vr8;
import X.C817310Vv4;
import X.C818150VwQ;
import X.InterpolatorC1218690hi4;
import X.RunnableC817290Vv2;
import Y.AObserverS249S0100000_19;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class FeedLVideoMidAdsBtnPresenter extends C818150VwQ {
    public VideoItemParams a;
    public FeedItemFragmentVM b;
    public AObserverS249S0100000_19 c;
    public AnonymousClass1457 d;
    public AObserverS249S0100000_19 e;
    public C817310Vv4 f;
    public View g;
    public View h;
    public TextView i;
    public TextView j;
    public TextView k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11128m;
    public String n = "";
    public boolean o;
    public Animator p;
    public Animator q;

    public final void U() {
        boolean z;
        View view;
        View view2;
        View view3 = this.h;
        if (view3 != null && view3.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (view2 = this.h) != null) {
            view2.setVisibility(8);
        }
        View view4 = this.g;
        if (view4 != null && view4.getVisibility() == 8 && (view = this.g) != null) {
            view.setVisibility(0);
        }
    }

    public final void V() {
        Aweme aweme;
        VideoItemParams videoItemParams = this.a;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && !this.o) {
            this.o = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("is_landscape", "0");
            linkedHashMap.put("bar_text", this.n);
            linkedHashMap.put("bar_content_type", "button");
            C1697090u9g.LJIILJJIL(this.videoItemParams.getEventType(), "interstitial_ad_bar_show", linkedHashMap, aweme, null);
        }
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<C817310Vv4> mutableLiveData;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        super.unBindSafe();
        VideoItemParams videoItemParams = this.a;
        if (videoItemParams != null && videoItemParams.getAweme() != null) {
            AObserverS249S0100000_19 aObserverS249S0100000_19 = this.c;
            if (aObserverS249S0100000_19 != null && (feedItemFragmentVM = this.b) != null && (qLiveData = feedItemFragmentVM.b) != null) {
                qLiveData.removeObserver(aObserverS249S0100000_19);
            }
            this.b = null;
            AObserverS249S0100000_19 aObserverS249S0100000_192 = this.e;
            if (aObserverS249S0100000_192 != null && (anonymousClass1457 = this.d) != null && (mutableLiveData = anonymousClass1457.b) != null) {
                mutableLiveData.removeObserver(aObserverS249S0100000_192);
            }
            this.e = null;
            this.d = null;
            Animator animator = this.p;
            if (animator != null) {
                animator.cancel();
            }
            this.p = null;
            View view = this.g;
            if (view != null) {
                view.setAlpha(1.0f);
            }
            Animator animator2 = this.q;
            if (animator2 != null) {
                animator2.cancel();
            }
            this.q = null;
            LinearLayout linearLayout = this.l;
            if (linearLayout != null) {
                linearLayout.setAlpha(1.0f);
            }
            this.a = null;
            this.f = null;
            View view2 = this.g;
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
            }
            this.g = null;
            View view3 = this.h;
            if (view3 != null) {
                ViewExtensionsKt.LJIIIIZZ(view3);
            }
            this.h = null;
            this.i = null;
            this.j = null;
            this.k = null;
            this.l = null;
            this.f11128m = false;
            this.n = "";
            this.o = false;
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C10G3 c10g3 = C10G3.LIZIZ;
        QContext qContext = getQContext();
        String eventType = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c10g3.LIZLLL(qContext, fragment, eventType, false, new ALambdaS903S0100000_19(this, 515));
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        ViewGroup.LayoutParams layoutParams;
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<C817310Vv4> mutableLiveData;
        C1025120cfr c1025120cfr;
        QLiveData<Boolean> qLiveData;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onBindSafe(qModel);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            this.a = videoItemParams;
            if (videoItemParams.getAweme() == null) {
                return;
            }
            IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
            if (iPadCommonServiceDelegate.isPad() && C10G3.LIZIZ.LIZJ() && !FeedLargeScreenAdaption.LIZIZ()) {
                TimonTransmit.android_view_View_post(getView(), new RunnableC817290Vv2(this));
            }
            View viewViewNullable = getQuery().find(R.id.p5h).viewNullable();
            this.g = viewViewNullable;
            if (viewViewNullable != null) {
                layoutParams = viewViewNullable.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (FeedLargeScreenAdaption.LIZIZ()) {
                    C814870Vr8.LIZ(new BreakPointConfig(C814860Vr7.LIZ(getQContext().getUiManager())), new ALambdaS903S0100000_19(marginLayoutParams, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
                } else if (!iPadCommonServiceDelegate.isPad()) {
                    marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 94, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
            View view = this.g;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            View view2 = this.g;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04gx
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, ViewOnClickListenerC1206004gx.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1206004gx viewOnClickListenerC1206004gx, View view3) {
                        String simpleName;
                        viewOnClickListenerC1206004gx.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1206004gx.toString());
                                sb.append(',');
                                if (view3 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view3.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.f.pre.FeedLVideoMidAdsBtnPresenter$initView$2", "com_ss_android_ugc_aweme_longvideoplus_feed_presenter_FeedLVideoMidAdsBtnPresenter$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            View viewRootView = getQContext().getUiManager().rootView();
            if ((viewRootView instanceof ViewGroup) && viewRootView != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.p_i_res_0x7f0a6c1e);
            }
            this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.i = (TextView) getQuery().find(R.id.q_a_res_0x7f0a720d).viewNullable();
            this.j = (TextView) getQuery().find(R.id.q_c_res_0x7f0a720f).viewNullable();
            this.k = (TextView) getQuery().find(R.id.q9_).viewNullable();
            this.l = (LinearLayout) getQuery().find(R.id.q96).viewNullable();
            QContext qContext = getQContext();
            C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
            this.b = feedItemFragmentVM;
            if (this.c == null) {
                this.c = new AObserverS249S0100000_19(this, 38);
            }
            AObserverS249S0100000_19 aObserverS249S0100000_19 = this.c;
            if (aObserverS249S0100000_19 != null && feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                qLiveData.observe(getQContext().lifecycleOwner(), aObserverS249S0100000_19);
            }
            VideoItemParams videoItemParams2 = this.a;
            if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null) {
                this.d = (AnonymousClass1457) ViewModelProviders.of(c1025120cfr).get(AnonymousClass1457.class);
            }
            if (this.e == null) {
                this.e = new AObserverS249S0100000_19(this, 39);
            }
            AObserverS249S0100000_19 aObserverS249S0100000_192 = this.e;
            if (aObserverS249S0100000_192 != null && (anonymousClass1457 = this.d) != null && (mutableLiveData = anonymousClass1457.b) != null) {
                mutableLiveData.observe(getQContext().lifecycleOwner(), aObserverS249S0100000_192);
            }
        }
    }

    public final void T(long j, InterpolatorC1218690hi4 interpolatorC1218690hi4) {
        View view = this.g;
        if (view == null) {
            return;
        }
        Animator animator = this.p;
        if (animator != null) {
            animator.cancel();
        }
        this.p = null;
        View view2 = this.g;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
        this.p = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }
}
