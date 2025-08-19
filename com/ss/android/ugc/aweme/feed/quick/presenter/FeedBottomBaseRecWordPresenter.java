package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1025120cfr;
import X.C2240201CfP;
import X.C2240231CfS;
import X.C2240311Cfa;
import X.C411540Fy9;
import X.InterpolatorC836940Wld;
import Y.AObjectS75S0200000_19;
import Y.AObserverS249S0100000_19;
import Y.AObserverS389S0200000_19;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.llm.api.LLMApi;
import com.ss.android.ugc.aweme.feed.llm.assist.PrinterTextView;
import com.ss.android.ugc.aweme.feed.llm.store.LLMBarState;
import com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.InteractBarStruct;
import com.ss.ugc.aweme.InteractSubBar;
import com.ss.ugc.aweme.InteractSubBarBtn;
import com.ss.ugc.aweme.InteractSubBarContent;
import defpackage.v2;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public abstract class FeedBottomBaseRecWordPresenter extends FeedKtAsyncPresenter {
    public C2240311Cfa s;

    /* renamed from: t, reason: collision with root package name */
    public Runnable f10017t;
    public long u;
    public boolean x;
    public final float q = TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public final Lazy r = LazyKt__LazyJVMKt.lazy((FeedBottomBaseRecWordPresenter$mainHandlder$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter$mainHandlder$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FeedBottomBaseRecWordPresenter$mainHandlder$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 126));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(419));

    public abstract boolean LJJJJZ(Aweme aweme);

    public View LJJLIIIIJ() {
        return null;
    }

    public abstract LLMEntrance LJJLIIIJJIZ();

    public String LJJLIIIJLLLLLLLZ() {
        return null;
    }

    public abstract PrinterTextView LJJLIIJ();

    public abstract void LJL();

    public abstract void LJLIL(LLMBarState lLMBarState);

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        LJLI(true);
    }

    public final Handler LJJLIIIJLJLI() {
        return (Handler) this.r.getValue();
    }

    public void LJJLJLI() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new View.OnClickListener() { // from class: X.04j6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1219304j6.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1219304j6 viewOnClickListenerC1219304j6, View view) {
                String simpleName;
                viewOnClickListenerC1219304j6.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1219304j6.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedBottomBaseRecWordPresenter$initView$1", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedBottomBaseRecWordPresenter$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final LLMBarState LJJLIIIJJI() {
        C2240201CfP c2240201CfP = LLMBarState.Companion;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        c2240201CfP.getClass();
        int iLIZ = C411540Fy9.LIZ(awemeLJJIJLIJ, null);
        Map<Integer, LLMBarState> map = LLMBarState.stateMap;
        LLMBarState lLMBarState = map.get(Integer.valueOf(iLIZ));
        if (lLMBarState == null) {
            LLMBarState lLMBarState2 = LLMBarState.STATE_PREPARE;
            Integer numValueOf = Integer.valueOf(iLIZ);
            c2240201CfP.getClass();
            map.put(numValueOf, lLMBarState2);
            return lLMBarState2;
        }
        return lLMBarState;
    }

    public final void LJLIIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restState: ");
        sb.append(LJJLIIIJJI());
        LJJLL(StringBuilderCache.release(sb));
        getQuery().LJJ(new ALambdaS879S0100000_48(this, NitaOptAB.OPEN_ALL));
    }

    public final boolean LJJJZ() {
        View view;
        Object parent = getView().getParent();
        if (parent instanceof View) {
            view = (View) parent;
        } else {
            view = null;
        }
        if ((view != null && !view.isShown()) || (!PopViewManager.LJFF().isEmpty()) || ((DialogShowingManager) this.v.getValue()).isAnyDialogShowing(true)) {
            LJJLL("bottom bar invisible delay execute action");
            LJJLI();
            return false;
        }
        LJJLL("bottom bar visible, continue");
        return true;
    }

    public final void LJJLJ() {
        LJJLL("hide bottom bar");
        getQuery().LJJIFFI(LJJLIIIJ(this, 0L, 267L, new ALambdaS932S0100000_48(this, 110), new InterpolatorC836940Wld(0.33f, 0.0f, 0.13f, 1.0f)));
        getQuery().LJJIFFI(LJJLIIIJ(this, 200L, 200L, new ALambdaS932S0100000_48(this, 111), new InterpolatorC836940Wld(0.17f, 0.0f, 0.67f, 1.0f)));
        LJLJJLL(false);
        LJLI(false);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Cfc] */
    public final void LJJJLL() {
        boolean z;
        long jLongValue;
        if (LJJLIIIJJI().isVisibleState()) {
            C2240311Cfa c2240311Cfa = this.s;
            if (c2240311Cfa != null && c2240311Cfa.LIZJ) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (c2240311Cfa != null && !c2240311Cfa.LIZIZ) {
                    c2240311Cfa.LIZIZ = true;
                    Long lValueOf = Long.valueOf(c2240311Cfa.LJ);
                    if (lValueOf.longValue() > 0) {
                        jLongValue = lValueOf.longValue();
                    } else {
                        jLongValue = c2240311Cfa.LIZ;
                    }
                    c2240311Cfa.LIZLLL = System.currentTimeMillis();
                    c2240311Cfa.LJI.postDelayed(c2240311Cfa.LJFF, jLongValue);
                    c2240311Cfa.LJ = c2240311Cfa.LIZ;
                }
                LJJLL("resume visible check loop");
                return;
            }
            if (c2240311Cfa != null) {
                c2240311Cfa.LIZJ = false;
                c2240311Cfa.LIZIZ = false;
                QmiHandler.removeCallbacks2(c2240311Cfa.LJI, c2240311Cfa.LJFF);
            }
            this.s = null;
            C2240311Cfa c2240311Cfa2 = new C2240311Cfa(new Runnable() { // from class: X.1Cfc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJJZ();
                }
            });
            this.s = c2240311Cfa2;
            if (!c2240311Cfa2.LIZJ) {
                c2240311Cfa2.LIZJ = true;
                c2240311Cfa2.LIZIZ = true;
                long j = c2240311Cfa2.LIZ;
                c2240311Cfa2.LIZLLL = System.currentTimeMillis();
                c2240311Cfa2.LJI.postDelayed(c2240311Cfa2.LJFF, j);
            }
            LJJLL("start visible check loop");
        }
    }

    public final void LJJLI() {
        LJJLL("delayExecuteNextAction");
        Runnable runnable = this.f10017t;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(LJJLIIIJLJLI(), runnable);
        }
        this.f10017t = null;
        this.u = System.currentTimeMillis();
        int i = C2240231CfS.LIZ[LJJLIIIJJI().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        Runnable runnable2 = new Runnable() { // from class: X.1Cff
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LJJLJ();
                            }
                        };
                        this.f10017t = runnable2;
                        LJJLIIIJLJLI().postDelayed(runnable2, PageSessionHandleDelay.DEFAULT);
                        return;
                    }
                    return;
                }
                Runnable runnable3 = new Runnable() { // from class: X.1Cfe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJLJ();
                    }
                };
                this.f10017t = runnable3;
                if (LJJLIIIJJIZ() == LLMEntrance.BAR) {
                    LJJLIIIJLJLI().postDelayed(runnable3, LJJLIIIJJIZ().getSDuration() * 1000);
                    return;
                } else {
                    LJJLIIIJLJLI().postDelayed(runnable3, PageSessionHandleDelay.DEFAULT);
                    return;
                }
            }
            Runnable runnable4 = new Runnable() { // from class: X.1Cfd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLJ();
                }
            };
            this.f10017t = runnable4;
            LJJLIIIJLJLI().postDelayed(runnable4, LJJLIIIJJIZ().getSDuration() * 1000);
            return;
        }
        Runnable runnable5 = new Runnable() { // from class: X.1CfV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final FeedBottomBaseRecWordPresenter feedBottomBaseRecWordPresenter = this.a;
                if (feedBottomBaseRecWordPresenter.LJJJZ()) {
                    feedBottomBaseRecWordPresenter.LJJLL("start show bottom bar");
                    feedBottomBaseRecWordPresenter.getQuery().LJJIFFI(FeedBottomBaseRecWordPresenter.LJJLIIIJ(feedBottomBaseRecWordPresenter, 0L, 433L, new ALambdaS932S0100000_48(feedBottomBaseRecWordPresenter, 113), new InterpolatorC836940Wld(0.6f, 0.0f, 0.49f, 1.0f)));
                    feedBottomBaseRecWordPresenter.getView().setTranslationY(feedBottomBaseRecWordPresenter.q);
                    ValueAnimator valueAnimatorLJJLIIIJ = FeedBottomBaseRecWordPresenter.LJJLIIIJ(feedBottomBaseRecWordPresenter, 200L, 333L, new ALambdaS932S0100000_48(feedBottomBaseRecWordPresenter, 114), new InterpolatorC836940Wld(0.33f, 0.0f, 0.24f, 1.0f));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorLJJLIIIJ, new Animator.AnimatorListener() { // from class: X.1CfW
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            feedBottomBaseRecWordPresenter.LJL();
                            FeedBottomBaseRecWordPresenter feedBottomBaseRecWordPresenter2 = feedBottomBaseRecWordPresenter;
                            feedBottomBaseRecWordPresenter2.LJJZZIII(feedBottomBaseRecWordPresenter2.LJJLIIIJLLLLLLLZ());
                        }
                    });
                    feedBottomBaseRecWordPresenter.getQuery().LJJIFFI(valueAnimatorLJJLIIIJ);
                    LLMEntrance entrance = feedBottomBaseRecWordPresenter.LJJLIIIJJIZ();
                    Aweme awemeLJJIJLIJ = feedBottomBaseRecWordPresenter.LJJIJLIJ();
                    ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(feedBottomBaseRecWordPresenter, 128);
                    Intrinsics.checkNotNullParameter(entrance, "entrance");
                    if (awemeLJJIJLIJ != null && entrance.getEnable()) {
                        String str = null;
                        int iLIZ = C411540Fy9.LIZ(awemeLJJIJLIJ, null);
                        LLMBarState.Companion.getClass();
                        Map<Integer, LLMBarState> map = LLMBarState.stateMap;
                        if (map.get(Integer.valueOf(iLIZ)) == LLMBarState.STATE_PREPARE) {
                            Iterator<T> it = map.keySet().iterator();
                            while (it.hasNext()) {
                                int iIntValue = ((Number) it.next()).intValue();
                                if (iIntValue != iLIZ) {
                                    Integer numValueOf = Integer.valueOf(iIntValue);
                                    LLMBarState.Companion.getClass();
                                    LLMBarState.stateMap.put(numValueOf, LLMBarState.STATE_EXCLUDE);
                                }
                            }
                            InteractBarStruct interactBarStruct = awemeLJJIJLIJ.interactBar;
                            if (interactBarStruct != null) {
                                str = interactBarStruct.bizInfo;
                            }
                            if (str != null && str.length() != 0) {
                                LLMApi.LJII(awemeLJJIJLIJ);
                                aLambdaS879S0100000_48.invoke();
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            long lastShowTS = entrance.getLastShowTS();
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTimeInMillis(lastShowTS);
                            int i2 = calendar.get(6);
                            calendar.setTimeInMillis(jCurrentTimeMillis);
                            if (i2 == calendar.get(6)) {
                                entrance.setShowTimesToday(entrance.getShowTimesToday() + 1);
                            } else {
                                entrance.setShowTimesToday(1);
                            }
                            entrance.setLastShowTS(jCurrentTimeMillis);
                        }
                    }
                    feedBottomBaseRecWordPresenter.LJLJJLL(false);
                    feedBottomBaseRecWordPresenter.LJJLI();
                    feedBottomBaseRecWordPresenter.LJJJLL();
                }
            }
        };
        this.f10017t = runnable5;
        long sAppearAt = LJJLIIIJJIZ().getSAppearAt() * 1000;
        if (sAppearAt < 500) {
            sAppearAt = 500;
        }
        LJJLIIIJLJLI().postDelayed(runnable5, sAppearAt);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        LJJLL("onSyncBind");
        LJJLJLI();
        LJLIIIL();
    }

    public final void LJJJLIIL(float f) {
        View view = getView();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (int) f;
        }
        view.requestLayout();
    }

    public final void LJJJJLI(EventMapBuilder eventMapBuilder) {
        String aid;
        String authorUid;
        eventMapBuilder.appendParam("enter_from", "homepage_hot");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("group_id", aid);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            authorUid = awemeLJJIJLIJ2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilder.appendParam("author_id", authorUid);
    }

    public final String LJJLIL(int i) {
        InteractBarStruct interactBarStruct;
        List<InteractSubBar> list;
        InteractSubBar interactSubBar;
        List<InteractSubBarContent> list2;
        InteractSubBarContent interactSubBarContent;
        String str;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (interactBarStruct = awemeLJJIJLIJ.interactBar) == null || (list = interactBarStruct.bars) == null || list.size() <= i || (interactSubBar = list.get(i)) == null || (list2 = interactSubBar.contents) == null || (interactSubBarContent = (InteractSubBarContent) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null || (str = interactSubBarContent.text) == null) {
            return "";
        }
        return str;
    }

    public final void LJJLL(String content) {
        String aid;
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(" aid: ");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(' ');
        sb.append(content);
        CrashlyticsWrapper.log("LLMBar", StringBuilderCache.release(sb));
    }

    public final void LJJZZIII(String str) {
        if (str == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJJJLI(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("bar_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("LLM_interaction_reco_bottom_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter", "mobShow", "(Ljava/lang/String;)V", "0");
    }

    public final void LJLILLLLZI(boolean z) {
        if (this.x == z) {
            return;
        }
        this.x = z;
        if (z) {
            if (LJJJJZ(LJJIJLIJ())) {
                LJJLL("becomeVisible");
                LJLIIIL();
                LJJLI();
                LJJJLL();
                return;
            }
            return;
        }
        LJJLL("becomeInvisible");
        Runnable runnable = this.f10017t;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(LJJLIIIJLJLI(), runnable);
        }
        this.f10017t = null;
        LJLI(false);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        if (feedItemFragmentVM == null) {
            return;
        }
        feedItemFragmentVM.K4.observeForever(new AObserverS389S0200000_19(this, feedItemFragmentVM, 1));
        feedItemFragmentVM.L4.observeForever(new AObserverS389S0200000_19(this, feedItemFragmentVM, 2));
        feedItemFragmentVM.b.observe(fragment, new AObserverS249S0100000_19(this, 20));
        IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(fragment.getActivity(), this.h);
        if (pinchViewModel != null) {
            pinchViewModel.V30(fragment, new AObjectS75S0200000_19(feedItemFragmentVM, this, 2));
        }
    }

    public final void LJLI(boolean z) {
        if (this.s == null) {
            return;
        }
        if (!z && LJJLIIIJJI().isVisibleState()) {
            C2240311Cfa c2240311Cfa = this.s;
            if (c2240311Cfa != null && c2240311Cfa.LIZIZ) {
                c2240311Cfa.LIZIZ = false;
                QmiHandler.removeCallbacks2(c2240311Cfa.LJI, c2240311Cfa.LJFF);
                c2240311Cfa.LJ = (c2240311Cfa.LIZ + c2240311Cfa.LIZLLL) - System.currentTimeMillis();
            }
            LJJLL("pause visible check loop");
            return;
        }
        LJJLL("end visible check loop");
        C2240311Cfa c2240311Cfa2 = this.s;
        if (c2240311Cfa2 != null) {
            c2240311Cfa2.LIZJ = false;
            c2240311Cfa2.LIZIZ = false;
            QmiHandler.removeCallbacks2(c2240311Cfa2.LJI, c2240311Cfa2.LJFF);
        }
        this.s = null;
    }

    public final void LJLJJLL(boolean z) {
        String strLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
        if (strLJJLIIIJLLLLLLLZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            LJJJJLI(eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("bar_type", strLJJLIIIJLLLLLLLZ);
            eventMapBuilderNewBuilder.appendParam("show_duration", System.currentTimeMillis() - this.u);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("LLM_interaction_reco_bottom_bar_show_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter", "mobDuration", "(Ljava/lang/String;)V", "0");
        }
        LLMBarState.switchToNextState$default(LJJLIIIJJI(), LJJIJLIJ(), z, null, 4, null);
    }

    public static boolean LJJL(Aweme aweme) {
        List<InteractSubBar> list;
        String str;
        String str2;
        String str3;
        List<InteractSubBarBtn> list2;
        List<InteractSubBarBtn> list3;
        InteractSubBarBtn interactSubBarBtn;
        InteractSubBarBtn interactSubBarBtn2;
        InteractSubBarContent interactSubBarContent;
        InteractSubBarBtn interactSubBarBtn3;
        InteractSubBarContent interactSubBarContent2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        InteractBarStruct interactBarStruct = aweme.interactBar;
        if (interactBarStruct == null || (list = interactBarStruct.bars) == null || list.size() <= 1) {
            return false;
        }
        List<InteractSubBarContent> list4 = list.get(0).contents;
        String str4 = null;
        if (list4 != null && (interactSubBarContent2 = (InteractSubBarContent) CollectionsKt___CollectionsKt.firstOrNull((List) list4)) != null) {
            str = interactSubBarContent2.text;
        } else {
            str = null;
        }
        List<InteractSubBarBtn> list5 = list.get(0).btns;
        if (list5 != null && (interactSubBarBtn3 = (InteractSubBarBtn) CollectionsKt___CollectionsKt.firstOrNull((List) list5)) != null) {
            str2 = interactSubBarBtn3.text;
        } else {
            str2 = null;
        }
        List<InteractSubBarContent> list6 = list.get(1).contents;
        if (list6 != null && (interactSubBarContent = (InteractSubBarContent) CollectionsKt___CollectionsKt.firstOrNull((List) list6)) != null) {
            str3 = interactSubBarContent.text;
        } else {
            str3 = null;
        }
        int i = interactBarStruct.type;
        if (i == 0) {
            List<InteractSubBarBtn> list7 = list.get(1).btns;
            if (list7 != null && (interactSubBarBtn2 = (InteractSubBarBtn) CollectionsKt___CollectionsKt.firstOrNull((List) list7)) != null) {
                str4 = interactSubBarBtn2.text;
            }
        } else if (i == 1 && (list2 = list.get(0).btns) != null && list2.size() > 1 && (list3 = list.get(0).btns) != null && (interactSubBarBtn = list3.get(1)) != null) {
            str4 = interactSubBarBtn.text;
        }
        if (!StringExtKt.isNotNullOrEmpty(str) || !StringExtKt.isNotNullOrEmpty(str2) || !StringExtKt.isNotNullOrEmpty(str3) || !StringExtKt.isNotNullOrEmpty(str4)) {
            return false;
        }
        return true;
    }

    public final void LJJZ(String str, String position) {
        Intrinsics.checkNotNullParameter(position, "position");
        if (str == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJJJLI(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("bar_type", str);
        eventMapBuilderNewBuilder.appendParam("click_duration", System.currentTimeMillis() - this.u);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("LLM_interaction_reco_bottom_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter", "mobClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LJJJJLL(EventMapBuilder eventMapBuilder, int i, int i2) {
        String requestId;
        String aid;
        String groupId;
        InteractBarStruct interactBarStruct;
        List<InteractSubBar> list;
        List<InteractSubBarBtn> list2;
        InteractBarStruct interactBarStruct2;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str = null;
        if (awemeLJJIJLIJ != null) {
            requestId = awemeLJJIJLIJ.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilder.appendParam("req_id", requestId);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            aid = awemeLJJIJLIJ2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("item_id", aid);
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            groupId = awemeLJJIJLIJ3.getGroupId();
        } else {
            groupId = null;
        }
        eventMapBuilder.appendParam("gid", groupId);
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null && (interactBarStruct2 = awemeLJJIJLIJ4.interactBar) != null) {
            str = interactBarStruct2.bizInfo;
        }
        eventMapBuilder.appendParam("biz_info", str);
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 != null && (interactBarStruct = awemeLJJIJLIJ5.interactBar) != null && (list = interactBarStruct.bars) != null && list.size() > i && (list2 = list.get(i).btns) != null && list2.size() > i2) {
            eventMapBuilder.appendParam("btn_extra", list2.get(i2).extra);
        }
    }

    public final void LJLJJL(final String content, final Function0 function0, final boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bottom bar set content: ");
        sb.append(content);
        sb.append(", hide btn: ");
        sb.append(z);
        LJJLL(StringBuilderCache.release(sb));
        ValueAnimator valueAnimatorLJJLIIIJ = LJJLIIIJ(this, 0L, 300L, new ALambdaS932S0100000_48(this, 112), new InterpolatorC836940Wld(0.33f, 0.0f, 0.67f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorLJJLIIIJ, new Animator.AnimatorListener() { // from class: X.1CfX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                FeedBottomBaseRecWordPresenter feedBottomBaseRecWordPresenter = this.a;
                String content2 = content;
                feedBottomBaseRecWordPresenter.getClass();
                Intrinsics.checkNotNullParameter(content2, "content");
                PrinterTextView printerTextViewLJJLIIJ = feedBottomBaseRecWordPresenter.LJJLIIJ();
                if (printerTextViewLJJLIIJ != null) {
                    printerTextViewLJJLIIJ.setText(content2);
                }
                if (z) {
                    View viewLJJLIIIIJ = this.a.LJJLIIIIJ();
                    if (viewLJJLIIIIJ != null) {
                        viewLJJLIIIIJ.setVisibility(8);
                    }
                } else {
                    View viewLJJLIIIIJ2 = this.a.LJJLIIIIJ();
                    if (viewLJJLIIIIJ2 != null) {
                        viewLJJLIIIIJ2.setVisibility(0);
                    }
                }
                FeedBottomBaseRecWordPresenter feedBottomBaseRecWordPresenter2 = this.a;
                feedBottomBaseRecWordPresenter2.getClass();
                feedBottomBaseRecWordPresenter2.getQuery().LJJIFFI(FeedBottomBaseRecWordPresenter.LJJLIIIJ(feedBottomBaseRecWordPresenter2, 0L, 233L, new ALambdaS932S0100000_48(feedBottomBaseRecWordPresenter2, 115), new InterpolatorC836940Wld(0.33f, 0.0f, 0.67f, 1.0f)));
                Function0 function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        getQuery().LJJIFFI(valueAnimatorLJJLIIIJ);
        LJLJJLL(true);
        LJJLI();
    }

    public static String LJJLIIIJILLIZJL(FeedBottomBaseRecWordPresenter feedBottomBaseRecWordPresenter, int i, int i2, int i3) {
        InteractBarStruct interactBarStruct;
        List<InteractSubBar> list;
        InteractSubBar interactSubBar;
        List<InteractSubBarBtn> list2;
        InteractSubBarBtn interactSubBarBtn;
        String str;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        Aweme awemeLJJIJLIJ = feedBottomBaseRecWordPresenter.LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (interactBarStruct = awemeLJJIJLIJ.interactBar) == null || (list = interactBarStruct.bars) == null || list.size() <= i || (interactSubBar = list.get(i)) == null || (list2 = interactSubBar.btns) == null || list2.size() <= i2 || (interactSubBarBtn = list2.get(i2)) == null || (str = interactSubBarBtn.text) == null) {
            return "";
        }
        return str;
    }

    public static void LJJZZI(FeedBottomBaseRecWordPresenter feedBottomBaseRecWordPresenter, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        feedBottomBaseRecWordPresenter.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        feedBottomBaseRecWordPresenter.LJJJJLL(eventMapBuilderNewBuilder, i, i2);
        eventMapBuilderNewBuilder.appendParam("click_duration", System.currentTimeMillis() - feedBottomBaseRecWordPresenter.u);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("llm_bottom_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter", "mobExtraClick", "(II)V", "0");
    }

    public static ValueAnimator LJJLIIIJ(FeedBottomBaseRecWordPresenter feedBottomBaseRecWordPresenter, long j, long j2, Function1 update, InterpolatorC836940Wld interpolatorC836940Wld) {
        feedBottomBaseRecWordPresenter.getClass();
        Intrinsics.checkNotNullParameter(update, "update");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(update, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        valueAnimatorOfFloat.setDuration(j2);
        if (j > 0) {
            valueAnimatorOfFloat.setStartDelay(j);
        }
        valueAnimatorOfFloat.setInterpolator(interpolatorC836940Wld);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
