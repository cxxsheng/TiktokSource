package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C02WE;
import X.C08WQ;
import X.C1348700l5l;
import X.C1667170tNQ;
import X.C1679630thW;
import X.C1679640thX;
import X.C1690660tzJ;
import X.C21620319cc;
import X.InterpolatorC300840Bjz;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import android.animation.Animator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.view.DrawableCenterTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LLMRecommendFontAdaptExp;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionnaireType;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.QuestionnaireStruct;
import defpackage.v2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class QuestionnaireCardPresenter extends C1348700l5l {
    public static final Set<DrawableCenterTextView> M = new LinkedHashSet();
    public static int N = 25;

    /* renamed from: O, reason: collision with root package name */
    public static final InterpolatorC300840Bjz f10052O = new InterpolatorC300840Bjz(0.33f, 0.0f, 0.1f, 1.0f);
    public static final InterpolatorC300840Bjz P = new InterpolatorC300840Bjz(0.33f, 0.0f, 0.1f, 1.0f);
    public boolean A;
    public Animator B;
    public boolean C;
    public C1679640thX D;
    public boolean E;
    public HashMap<String, String> G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10053J;
    public boolean K;
    public FeedItemFragmentVM u;
    public View w;
    public View x;
    public View y;
    public boolean z;
    public final Set<View> v = new LinkedHashSet();
    public long F = -1;
    public final Lazy L = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 409));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State AVAILABLE;
        public static final State NOT_AVAILABLE;
        public static final State SHOWING;
        public static final State SHOWN;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("AVAILABLE", 0);
            AVAILABLE = state;
            State state2 = new State("SHOWING", 1);
            SHOWING = state2;
            State state3 = new State("SHOWN", 2);
            SHOWN = state3;
            State state4 = new State("NOT_AVAILABLE", 3);
            NOT_AVAILABLE = state4;
            State[] stateArr = {state, state2, state3, state4};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final View LJJJJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.x;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = this.y;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3i)) != null) {
                this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        if (!this.f10053J && this.K) {
            QuestionCardFrequencyControl questionCardFrequencyControl = QuestionCardFrequencyControl.LIZ;
            QuestionnaireStruct questionnaireStruct = this.h.questionnaire;
            questionCardFrequencyControl.getClass();
            QuestionCardFrequencyControl.LJIIL(questionnaireStruct);
        }
        this.K = false;
        this.A = false;
        this.D = null;
        this.B = null;
        this.f10053J = false;
        this.E = false;
        this.F = -1L;
        this.G = null;
        getQuery().LJJ(new ALambdaS864S0100000_33(this, 408));
    }

    public final EventMapBuilder LJJJJI() {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.i);
        Aweme aweme = this.h;
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.h;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("bar_type", "questionnaire_form");
        return eventMapBuilderNewBuilder;
    }

    public final EventMapBuilder LJJJJIZL() {
        Float fValueOf;
        QLiveData<Float> qLiveData;
        Float value;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        FeedItemFragmentVM feedItemFragmentVM = this.u;
        Map<String, String> map = null;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.u2) != null && (value = qLiveData.getValue()) != null) {
            fValueOf = Float.valueOf(value.floatValue() / 100.0f);
        } else {
            fValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("rate", fValueOf);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.g.getEventType());
        C1679640thX c1679640thX = this.D;
        if (c1679640thX != null) {
            map = c1679640thX.LJIIIZ;
        }
        eventMapBuilderNewBuilder.appendParam(map);
        return eventMapBuilderNewBuilder;
    }

    public final void LJJJJL() {
        LJJJJLL();
        Iterator<View> it = this.v.iterator();
        while (it.hasNext()) {
            it.next().setVisibility(0);
        }
        View viewLJJJJ = LJJJJ();
        if (viewLJJJJ != null) {
            viewLJJJJ.setVisibility(0);
        }
        getView().setVisibility(8);
    }

    public final void LJJJLL() {
        LJJJJLL();
        Iterator<View> it = this.v.iterator();
        while (it.hasNext()) {
            it.next().setVisibility(8);
        }
        View viewLJJJJ = LJJJJ();
        if (viewLJJJJ != null) {
            viewLJJJJ.setVisibility(8);
        }
        getView().setVisibility(0);
    }

    public final State LJJJIL() {
        Aweme aweme = this.h;
        if (aweme == null) {
            return State.NOT_AVAILABLE;
        }
        QuestionCardFrequencyControl questionCardFrequencyControl = QuestionCardFrequencyControl.LIZ;
        QuestionnaireStruct questionnaireStruct = aweme.questionnaire;
        questionCardFrequencyControl.getClass();
        if (!QuestionCardFrequencyControl.LIZJ(questionnaireStruct)) {
            return State.NOT_AVAILABLE;
        }
        if (QuestionCardFrequencyControl.LJ.contains(aweme.getAid())) {
            return State.SHOWN;
        }
        if (QuestionCardFrequencyControl.LIZLLL.contains(aweme.getAid())) {
            return State.SHOWING;
        }
        HashMap<QuestionnaireType, HashSet<QuestionnaireType>> map = C1667170tNQ.LIZ;
        if (!C1667170tNQ.LIZ(QuestionnaireType.TYPE_36)) {
            return State.NOT_AVAILABLE;
        }
        C1679640thX c1679640thX = this.D;
        if ((c1679640thX != null && c1679640thX.LIZLLL) || QuestionCardFrequencyControl.LIZIZ()) {
            return State.AVAILABLE;
        }
        return State.NOT_AVAILABLE;
    }

    public final void LJJJJLL() {
        for (View view : this.v) {
            view.setTranslationY(0.0f);
            view.setAlpha(1.0f);
        }
        View viewLJJJJ = LJJJJ();
        if (viewLJJJJ != null) {
            viewLJJJJ.setAlpha(1.0f);
        }
        View viewLJJJJ2 = LJJJJ();
        if (viewLJJJJ2 != null) {
            viewLJJJJ2.setTranslationY(0.0f);
        }
        View view2 = this.w;
        if (view2 != null) {
            view2.setTranslationY(0.0f);
        }
        getView().setAlpha(1.0f);
        getView().setTranslationY(0.0f);
        View view3 = getView();
        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
        Iterator<View> it = new C02WE((ViewGroup) view3).iterator();
        int i = 0;
        while (it.hasNext()) {
            View next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view4 = next;
            if (i != 0) {
                view4.setAlpha(1.0f);
                view4.setTranslationY(0.0f);
            }
            i = i2;
        }
    }

    public final void LJJJJLI(Boolean bool) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        if (bool != null) {
            bool.booleanValue();
            if (this.D != null && (feedItemFragmentVM = this.u) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                if (bool.booleanValue()) {
                    this.I = this.A;
                } else {
                    if (!this.I) {
                        return;
                    }
                    LJJJJJL(false);
                }
            }
        }
    }

    public final void LJJJJZ(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        if (z) {
            this.F = System.currentTimeMillis();
        } else {
            if (this.F < 0) {
                return;
            }
            EventMapBuilder eventMapBuilderLJJJJI = LJJJJI();
            eventMapBuilderLJJJJI.appendParam("show_duration", System.currentTimeMillis() - this.F);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("LLM_interaction_reco_bottom_bar_show_duration", eventMapBuilderLJJJJI.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.QuestionnaireCardPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.QuestionnaireCardPresenter", "setCardVisible", "(Z)V", "0");
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        Fragment fragment2;
        QLiveData<C1690660tzJ> qLiveData;
        QLiveData<C1690660tzJ> qLiveData2;
        QLiveData<C1690660tzJ> qLiveData3;
        QLiveData<C1690660tzJ> qLiveData4;
        QLiveData<Boolean> qLiveData5;
        if (fragment == null || this.g == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.u = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (qLiveData5 = feedItemFragmentVM.b) != null) {
            qLiveData5.observe(fragment, new C1679630thW(this));
        }
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(fragment.getActivity(), this.i);
        if (pinchViewModel != null) {
            pinchViewModel.V30(fragment, new AObjectS170S0100000_33(this, 221));
        }
        IPinchViewModel pinchViewModel2 = feedPinchService.getPinchViewModel(fragment.getActivity(), this.i);
        if (pinchViewModel2 != null) {
            pinchViewModel2.xA0(fragment, new AObjectS170S0100000_33(this, 222));
        }
        if (ViewLeakFixV3.LIZ()) {
            fragment2 = fragment;
        } else {
            fragment2 = this.g.fragment;
        }
        ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
        if (iCleanModeExecutorLJJIIJ != null) {
            iCleanModeExecutorLJJIIJ.observeHolderClean(fragment2, this.i, new AObjectS170S0100000_33(this, 223));
        }
        if (ViewLeakFixV3.LIZ()) {
            FeedItemFragmentVM feedItemFragmentVM2 = this.u;
            if (feedItemFragmentVM2 != null && (qLiveData4 = feedItemFragmentVM2.K4) != null) {
                qLiveData4.observe(fragment, new AObserverS263S0100000_33(this, 122));
            }
            FeedItemFragmentVM feedItemFragmentVM3 = this.u;
            if (feedItemFragmentVM3 != null && (qLiveData3 = feedItemFragmentVM3.L4) != null) {
                qLiveData3.observe(fragment, new AObserverS263S0100000_33(this, 123));
                return;
            }
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.u;
        if (feedItemFragmentVM4 != null && (qLiveData2 = feedItemFragmentVM4.K4) != null) {
            qLiveData2.observeForever(new AObserverS263S0100000_33(this, 124));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.u;
        if (feedItemFragmentVM5 == null || (qLiveData = feedItemFragmentVM5.L4) == null) {
            return;
        }
        qLiveData.observeForever(new AObserverS263S0100000_33(this, 125));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL(boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.A
            if (r0 != 0) goto L5
            return
        L5:
            r2 = 0
            r6.LJJJJZ(r2)
            boolean r0 = r6.f10053J
            if (r0 != 0) goto L12
            com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl r0 = com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl.LIZ
            r0.LJIIIIZZ()
        L12:
            if (r7 == 0) goto Laa
            android.view.View r0 = r6.getView()
            boolean r0 = r0.isAttachedToWindow()
            if (r0 == 0) goto Laa
            android.view.View r0 = r6.LJJJJ()
            r3 = 1
            if (r0 == 0) goto L8e
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L8e
        L2b:
            r5 = 0
        L2c:
            android.view.View r0 = r6.LJJJJ()
            if (r0 == 0) goto L7e
            int r0 = r0.getHeight()
            float r4 = (float) r0
        L37:
            r0 = 2
            int[] r0 = new int[r0]
            r0 = {x00ae: FILL_ARRAY_DATA , data: [0, 550} // fill-array
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofInt(r0)
            r0 = 550(0x226, double:2.717E-321)
            r3.setDuration(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            X.0thY r0 = new X.0thY
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r3, r0)
            Y.AUListenerS0S0110001_33 r1 = new Y.AUListenerS0S0110001_33
            r0 = 0
            r1.<init>(r6, r5, r4, r0)
            r3.addUpdateListener(r1)
            r3.start()
            r6.B = r3
        L5f:
            r6.A = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.h
            if (r0 == 0) goto L7d
            java.lang.String r1 = r0.getAid()
            if (r1 == 0) goto L7d
            com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl r0 = com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl.LIZ
            r0.getClass()
            java.util.Set<java.lang.String> r0 = com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl.LIZLLL
            r0.remove(r1)
            java.util.Set<java.lang.String> r0 = com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl.LJ
            r0.add(r1)
            com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl.LJII(r1)
        L7d:
            return
        L7e:
            r0 = 80
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r4 = android.util.TypedValue.applyDimension(r3, r1, r0)
            goto L37
        L8e:
            android.view.View r0 = r6.LJJJJ()
            if (r0 == 0) goto La8
            int r0 = r0.getHeight()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L9c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = X.C1066560dkh.LIZ(r1, r0)
            if (r0 == 0) goto L2b
            r5 = 1
            goto L2c
        La8:
            r1 = 0
            goto L9c
        Laa:
            r6.LJJJJL()
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.QuestionnaireCardPresenter.LJJJJJL(boolean):void");
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        if (!this.z) {
            this.z = true;
            View viewRootView = getQContext().getUiManager().rootView();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.ig__res_0x7f0a3aac);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.ik__res_0x7f0a3b4d);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                this.v.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.ig__res_0x7f0a3aad);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                this.v.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
            this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.ihc);
            this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.b_j_res_0x7f0a12b1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new View.OnClickListener() { // from class: X.04j9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1219604j9.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1219604j9 viewOnClickListenerC1219604j9, View view) {
                    String simpleName;
                    viewOnClickListenerC1219604j9.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1219604j9.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.QuestionnaireCardPresenter$init$2", "com_ss_android_ugc_aweme_feed_quick_presenter_QuestionnaireCardPresenter$init$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pvb);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this, 163));
            if (LLMRecommendFontAdaptExp.LIZ()) {
                C21620319cc c21620319cc = C21620319cc.LIZIZ;
                if (c21620319cc.LIZ()) {
                    int i = C08WQ.LIZ[c21620319cc.LIZIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2 && i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        N = 22;
                        getQuery().LJIIJ(R.id.pvf).LJJIJ(17.0f, 1);
                        View viewLJJIJL = getQuery().LJIIJ(R.id.pvb).LJJIJL();
                        if (viewLJJIJL != null) {
                            float f = 18;
                            viewLJJIJL.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            viewLJJIJL.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            ViewExtensionFunctionsKt.setMargin(viewLJJIJL, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, -1);
                            return;
                        }
                        return;
                    }
                    getQuery().LJIIJ(R.id.pvf).LJJIJ(15.0f, 1);
                    View viewLJJIJL2 = getQuery().LJIIJ(R.id.pvb).LJJIJL();
                    if (viewLJJIJL2 != null) {
                        float f2 = 16;
                        viewLJJIJL2.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        viewLJJIJL2.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        ViewExtensionFunctionsKt.setMargin(viewLJJIJL2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, -1);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLIIL(boolean r20) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.QuestionnaireCardPresenter.LJJJLIIL(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0296 A[PHI: r36
      0x0296: PHI (r36v1 boolean) = (r36v0 boolean), (r36v4 boolean) binds: [B:105:0x0288, B:107:0x0291] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b5 A[Catch: Exception -> 0x03ab, PHI: r17
      0x00b5: PHI (r17v2 java.lang.String) = (r17v0 java.lang.String), (r17v3 java.lang.String) binds: [B:40:0x00ac, B:38:0x00a8] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {Exception -> 0x03ab, blocks: (B:24:0x005d, B:26:0x0065, B:28:0x006c, B:30:0x0074, B:33:0x0099, B:37:0x00a4, B:45:0x00b5, B:54:0x00d4, B:60:0x00f2, B:66:0x0126, B:69:0x0137, B:71:0x0142, B:72:0x014c, B:77:0x0161, B:79:0x016c, B:80:0x0170, B:82:0x017f, B:83:0x0183, B:87:0x0196, B:90:0x019e, B:92:0x01a6, B:94:0x0247, B:96:0x024d, B:98:0x0270, B:99:0x0273, B:101:0x027a, B:106:0x028a, B:112:0x029f, B:113:0x02ab, B:65:0x011e, B:59:0x00ea, B:53:0x00cc, B:46:0x00bc), top: B:169:0x005d }] */
    @Override // X.C1348700l5l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL(android.view.View r49, com.ss.android.ugc.aweme.feed.model.VideoItemParams r50) {
        /*
            Method dump skipped, instructions count: 956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.QuestionnaireCardPresenter.LJJIL(android.view.View, com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }
}
