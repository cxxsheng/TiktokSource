package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AbstractC1076190e0E;
import X.C08WP;
import X.C0XNL;
import X.C1115350f1O;
import X.C1115380f1R;
import X.C1115390f1S;
import X.C1115400f1T;
import X.C19315810an;
import X.C19456510xU;
import X.C19457010xZ;
import X.C21620319cc;
import X.InterfaceC2239108jC;
import Y.AObserverS268S0100000_38;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.experiment.FeedFollowModuleLargeFontAdapt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSpecialFollowActionPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class FeedSpecialFollowActionPresenter extends AbstractC1076190e0E implements View.OnClickListener {
    public static final /* synthetic */ int x = 0;
    public boolean r;
    public PthreadTimer s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10048t;
    public InterfaceC2239108jC<String> u;
    public boolean v;
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 250));

    public final void LJJJJLL() {
        if (this.r) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 82));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08EY
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getView().setVisibility(8);
                this.a.r = false;
            }
        });
        AsyncQuery query = getQuery();
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        query.LJJIFFI(valueAnimatorOfFloat);
        this.r = true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJJLI(this, view);
        } else {
            OperateMonitor.onClick(view, FeedSpecialFollowActionPresenter.class.getName());
            LJJJJLI(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM != null) {
            QLiveData<String> qLiveData = feedItemFragmentVM.p;
            if (qLiveData != null) {
                qLiveData.observe(fragment, new AObserverS268S0100000_38(this, 3));
            }
            QLiveData<String> qLiveData2 = feedItemFragmentVM.P3;
            if (qLiveData2 != null) {
                qLiveData2.observe(fragment, new AObserverS268S0100000_38(this, 4));
            }
            QLiveData<Boolean> qLiveData3 = feedItemFragmentVM.b;
            if (qLiveData3 != null) {
                qLiveData3.observe(fragment, new AObserverS268S0100000_38(this, 5));
            }
        }
    }

    public final void LJJJJZ(boolean z) {
        if (this.v && this.d) {
            if (!z || getView().getVisibility() == 0) {
                this.v = false;
                Lazy lazy = BottomActionTracker.LIZ;
                BottomActionTracker.LIZLLL((String) this.w.getValue(), LJJIZ().getAweme(), LJJIZ().getEventType(), null, null, false, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        float fDip2Px;
        boolean zLIZ = C19457010xZ.LIZ(LJJIZ());
        this.f10048t = zLIZ;
        if (zLIZ) {
            this.u = C1115350f1O.LIZ;
            getView().setBackgroundResource(R.drawable.__res_0x7f081fef);
        } else {
            this.u = C1115380f1R.LIZ;
            getView().setBackgroundResource(R.drawable.__res_0x7f081fed);
        }
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (c21620319cc.LIZLLL() && ((Boolean) FeedFollowModuleLargeFontAdapt.LIZ.getValue()).booleanValue()) {
            int i = C08WP.LIZ[c21620319cc.LIZIZ().ordinal()];
            if (i != 1) {
                if (i == 2 || i == 3) {
                    fDip2Px = UIUtils.dip2Px(getQContext().context(), 16.0f);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                fDip2Px = UIUtils.dip2Px(getQContext().context(), 14.0f);
            }
            getQuery().LJIIJ(R.id.jed).LJJIJ(fDip2Px, 0);
        }
        C1115390f1S c1115390f1S = C1115400f1T.LIZ;
        if ((c1115390f1S == null || c1115390f1S.LJ() == 0) && !this.f10048t) {
            getQuery().LJIIJ(R.id.jed).LJJIII(C1115400f1T.LIZ());
        } else {
            AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.jed);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("添加为");
            sb.append(C1115400f1T.LIZ());
            asyncQueryLJIIJ.LJJIII(StringBuilderCache.release(sb));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), this);
        getView().setVisibility(8);
    }

    @Override // X.AbstractC1076190e0E, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        String str;
        String authorUid;
        if (i == getView().getVisibility()) {
            return false;
        }
        if (i != 0) {
            if (i == 8) {
                LJJJJLL();
            }
        } else if (!this.r) {
            C19456510xU c19456510xU = C19456510xU.LIZIZ;
            String eventType = LJJIZ().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            if (this.f10048t) {
                str = "follow_recent_update";
            } else {
                str = "special_follow_bar";
            }
            Aweme aweme = LJJIZ().getAweme();
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            c19456510xU.LIZ(eventType, str, null, authorUid);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 84));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08EZ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.r = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    String uid;
                    User author;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.getView().setVisibility(0);
                    FeedSpecialFollowActionPresenter feedSpecialFollowActionPresenter = this.a;
                    InterfaceC2239108jC<String> interfaceC2239108jC = feedSpecialFollowActionPresenter.u;
                    if (interfaceC2239108jC != null) {
                        Aweme aweme2 = feedSpecialFollowActionPresenter.LJJIZ().getAweme();
                        if (aweme2 == null || (author = aweme2.getAuthor()) == null || (uid = author.getUid()) == null) {
                            uid = "";
                        }
                        interfaceC2239108jC.onShow(uid);
                    }
                }
            });
            AsyncQuery query = getQuery();
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            query.LJJIFFI(valueAnimatorOfFloat);
            this.r = true;
            PthreadTimer pthreadTimer = this.s;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            this.s = null;
            PthreadTimer pthreadTimer2 = new PthreadTimer("FeedSpecialFollowActionPresenter");
            this.s = pthreadTimer2;
            pthreadTimer2.schedule(new TransmitTimerTask() { // from class: X.14H6
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        FeedSpecialFollowActionPresenter feedSpecialFollowActionPresenter = this.b;
                        feedSpecialFollowActionPresenter.getClass();
                        C816770VuC.LIZJ(feedSpecialFollowActionPresenter, 8);
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            LJJJJZ(false);
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        String str;
        Aweme aweme;
        User author;
        Aweme aweme2;
        Aweme aweme3;
        User author2;
        String uid;
        User author3;
        User author4;
        User author5;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        Aweme aweme4 = videoItemParams.getAweme();
        Integer numLIZ = this.q.LIZ(videoItemParams);
        if (C19457010xZ.LIZ(videoItemParams)) {
            str = "special_follow_btn";
        } else {
            str = "special_follow";
        }
        if (BottomActionReverseConfig.LIZIZ(aweme4, numLIZ, eventType, str) || !C1115400f1T.LIZIZ() || (aweme = videoItemParams.getAweme()) == null || (author = aweme.getAuthor()) == null || !author.isShowSpecialFollowButton()) {
            return false;
        }
        Aweme aweme5 = videoItemParams.getAweme();
        if ((aweme5 != null && (author5 = aweme5.getAuthor()) != null && !C19315810an.LIZIZ(author5)) || ((aweme2 = videoItemParams.getAweme()) != null && (author4 = aweme2.getAuthor()) != null && author4.newFriendType == 1)) {
            return false;
        }
        Aweme aweme6 = videoItemParams.getAweme();
        if ((aweme6 == null || (author3 = aweme6.getAuthor()) == null || author3.specialFollowStatus != 1) && ComplianceServiceProvider.businessService().isPersonalRecommendOn() && (aweme3 = videoItemParams.getAweme()) != null && (author2 = aweme3.getAuthor()) != null && (uid = author2.getUid()) != null) {
            InterfaceC2239108jC<String> interfaceC2239108jC = this.u;
            if (interfaceC2239108jC != null && !interfaceC2239108jC.LIZIZ(uid)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static void LJJJJLI(FeedSpecialFollowActionPresenter feedSpecialFollowActionPresenter, View view) {
        String uid;
        User author;
        User author2;
        String uid2;
        String secUid;
        String str;
        FragmentManager childFragmentManager;
        User author3;
        Aweme aweme = feedSpecialFollowActionPresenter.LJJIZ().getAweme();
        if (aweme != null && (author2 = aweme.getAuthor()) != null && (uid2 = author2.getUid()) != null) {
            C19456510xU c19456510xU = C19456510xU.LIZIZ;
            Aweme aweme2 = feedSpecialFollowActionPresenter.LJJIZ().getAweme();
            if (aweme2 != null && (author3 = aweme2.getAuthor()) != null) {
                secUid = author3.getSecUid();
            } else {
                secUid = null;
            }
            String eventType = feedSpecialFollowActionPresenter.LJJIZ().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            if (feedSpecialFollowActionPresenter.f10048t) {
                str = "follow_recent_update";
            } else {
                str = "special_follow_bar";
            }
            Fragment fragment = feedSpecialFollowActionPresenter.LJJIZ().fragment;
            if (fragment != null) {
                childFragmentManager = fragment.getChildFragmentManager();
            } else {
                childFragmentManager = null;
            }
            c19456510xU.LIZJ(uid2, secUid, 1, eventType, str, null, childFragmentManager, feedSpecialFollowActionPresenter.getQContext().lifecycleOwner(), -1, new ALambdaS908S0100000_24(feedSpecialFollowActionPresenter, 471));
        }
        InterfaceC2239108jC<String> interfaceC2239108jC = feedSpecialFollowActionPresenter.u;
        if (interfaceC2239108jC != null) {
            Aweme aweme3 = feedSpecialFollowActionPresenter.LJJIZ().getAweme();
            if (aweme3 == null || (author = aweme3.getAuthor()) == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            interfaceC2239108jC.LIZ(uid);
        }
        Lazy lazy = BottomActionTracker.LIZ;
        String simpleName = null;
        BottomActionTracker.LIZIZ((String) feedSpecialFollowActionPresenter.w.getValue(), feedSpecialFollowActionPresenter.LJJIZ().getAweme(), feedSpecialFollowActionPresenter.LJJIZ().getEventType(), "btn", null, null, false, false, null);
        feedSpecialFollowActionPresenter.LJJJJLL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(feedSpecialFollowActionPresenter.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedSpecialFollowActionPresenter", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedSpecialFollowActionPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
