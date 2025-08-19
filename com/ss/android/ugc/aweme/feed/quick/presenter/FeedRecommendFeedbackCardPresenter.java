package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C02W8;
import X.C08WO;
import X.C1348700l5l;
import X.C1679600thT;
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
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.InteractCardStruct;
import com.ss.ugc.aweme.InteractCardWord;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class FeedRecommendFeedbackCardPresenter extends C1348700l5l {
    public static final Set<DrawableCenterTextView> I = new LinkedHashSet();

    /* renamed from: J, reason: collision with root package name */
    public static int f10043J = 25;
    public static final InterpolatorC300840Bjz K = new InterpolatorC300840Bjz(0.33f, 0.0f, 0.1f, 1.0f);
    public static final InterpolatorC300840Bjz L = new InterpolatorC300840Bjz(0.33f, 0.0f, 0.1f, 1.0f);
    public boolean A;
    public Animator B;
    public boolean C;
    public boolean E;
    public boolean F;
    public boolean G;
    public FeedItemFragmentVM u;
    public View w;
    public View x;
    public View y;
    public boolean z;
    public final Set<View> v = new LinkedHashSet();
    public long D = -1;
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 402));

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

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        this.A = false;
        this.B = null;
        this.G = false;
        this.D = -1L;
        getQuery().LJJ(new ALambdaS864S0100000_33(this, 401));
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

    public final State LJJJIL() {
        Aweme aweme = this.h;
        if (aweme == null) {
            return State.NOT_AVAILABLE;
        }
        QuestionCardFrequencyControl.LIZ.getClass();
        if (QuestionCardFrequencyControl.LJ.contains(aweme.getAid())) {
            return State.SHOWN;
        }
        if (QuestionCardFrequencyControl.LIZLLL.contains(aweme.getAid())) {
            return State.SHOWING;
        }
        if (!QuestionCardFrequencyControl.LIZIZ()) {
            return State.NOT_AVAILABLE;
        }
        return State.AVAILABLE;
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
        eventMapBuilderNewBuilder.appendParam("bar_type", "multi_reco_questionnaire");
        return eventMapBuilderNewBuilder;
    }

    public final void LJJJJJL() {
        LJJJJLI();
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

    public final void LJJJLIIL() {
        LJJJJLI();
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

    public final void LJJJJLI() {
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
        Iterator<View> it = new C02W8((ViewGroup) view3).iterator();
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

    public final void LJJJJL(Boolean bool) {
        QLiveData<Boolean> qLiveData;
        if (bool != null) {
            bool.booleanValue();
            FeedItemFragmentVM feedItemFragmentVM = this.u;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                if (bool.booleanValue()) {
                    this.F = this.A;
                } else {
                    if (!this.F) {
                        return;
                    }
                    LJJJJIZL(false);
                }
            }
        }
    }

    public final void LJJJJLL(boolean z) {
        InteractCardStruct interactCardStruct;
        List<InteractCardWord> list;
        if (this.E == z) {
            return;
        }
        this.E = z;
        if (z) {
            this.D = System.currentTimeMillis();
            return;
        }
        if (this.D < 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Aweme aweme = this.h;
        if (aweme != null && (interactCardStruct = aweme.interactCard) != null && (list = interactCardStruct.words) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(',');
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        EventMapBuilder eventMapBuilderLJJJJI = LJJJJI();
        eventMapBuilderLJJJJI.appendParam("show_duration", System.currentTimeMillis() - this.D);
        eventMapBuilderLJJJJI.appendParam("keyword", sb);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("LLM_interaction_reco_bottom_bar_show_duration", eventMapBuilderLJJJJI.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter", "setCardVisible", "(Z)V", "0");
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        Fragment fragment2;
        QLiveData<C1690660tzJ> qLiveData;
        QLiveData<C1690660tzJ> qLiveData2;
        QLiveData<C1690660tzJ> qLiveData3;
        QLiveData<C1690660tzJ> qLiveData4;
        QLiveData<Boolean> qLiveData5;
        if (fragment == null) {
            return;
        }
        if (ViewLeakFixV3.LIZ()) {
            fragment2 = fragment;
        } else {
            fragment2 = this.g.fragment;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.u = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (qLiveData5 = feedItemFragmentVM.b) != null) {
            qLiveData5.observe(fragment, new C1679600thT(this));
        }
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(fragment.getActivity(), this.i);
        if (pinchViewModel != null) {
            pinchViewModel.V30(fragment, new AObjectS170S0100000_33(this, 207));
        }
        IPinchViewModel pinchViewModel2 = feedPinchService.getPinchViewModel(fragment.getActivity(), this.i);
        if (pinchViewModel2 != null) {
            pinchViewModel2.xA0(fragment, new AObjectS170S0100000_33(this, 208));
        }
        ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
        if (iCleanModeExecutorLJJIIJ != null) {
            iCleanModeExecutorLJJIIJ.observeHolderClean(fragment2, this.i, new AObjectS170S0100000_33(this, 209));
        }
        if (ViewLeakFixV3.LIZ()) {
            FeedItemFragmentVM feedItemFragmentVM2 = this.u;
            if (feedItemFragmentVM2 != null && (qLiveData4 = feedItemFragmentVM2.K4) != null) {
                qLiveData4.observe(fragment, new AObserverS263S0100000_33(this, 117));
            }
            FeedItemFragmentVM feedItemFragmentVM3 = this.u;
            if (feedItemFragmentVM3 != null && (qLiveData3 = feedItemFragmentVM3.L4) != null) {
                qLiveData3.observe(fragment, new AObserverS263S0100000_33(this, 118));
                return;
            }
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.u;
        if (feedItemFragmentVM4 != null && (qLiveData2 = feedItemFragmentVM4.K4) != null) {
            qLiveData2.observeForever(new AObserverS263S0100000_33(this, 119));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.u;
        if (feedItemFragmentVM5 == null || (qLiveData = feedItemFragmentVM5.L4) == null) {
            return;
        }
        qLiveData.observeForever(new AObserverS263S0100000_33(this, 120));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL(boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.A
            if (r0 != 0) goto L5
            return
        L5:
            r2 = 0
            r6.LJJJJLL(r2)
            boolean r0 = r6.G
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
            X.0thU r0 = new X.0thU
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r3, r0)
            Y.AUListenerS0S0110001_33 r1 = new Y.AUListenerS0S0110001_33
            r0 = 1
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
            r6.LJJJJJL()
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter.LJJJJIZL(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZ(boolean r12) {
        /*
            r11 = this;
            r5 = r11
            com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter$State r2 = r5.LJJJIL()
            com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter$State r0 = com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter.State.AVAILABLE
            r4 = 0
            r3 = 1
            if (r2 == r0) goto Lf
            com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter$State r0 = com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter.State.SHOWING
            if (r2 != r0) goto Lcd
        Lf:
            r0 = 1
            r1 = 0
            if (r0 == 0) goto Lcd
            if (r2 == 0) goto Lcd
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r5.h
            if (r2 != 0) goto L1a
            return
        L1a:
            boolean r0 = r5.A
            if (r0 == 0) goto L1f
            return
        L1f:
            r5.A = r3
            if (r12 == 0) goto Lc9
            android.view.View r0 = r5.LJJJJ()
            if (r0 == 0) goto Lc7
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Lc7
            android.view.View r0 = r5.LJJJJ()
            if (r0 == 0) goto L3d
            int r0 = r0.getHeight()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L3d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            boolean r0 = X.C1066560dkh.LIZ(r1, r0)
            if (r0 == 0) goto Lc7
            r6 = 1
        L48:
            android.view.View r0 = r5.LJJJJ()
            if (r0 == 0) goto Lb3
            int r7 = r0.getHeight()
        L52:
            r0 = 45
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r1, r0)
            float r8 = -r0
            r0 = 30
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r1, r0)
            float r9 = -r0
            r0 = 2
            int[] r0 = new int[r0]
            r0 = {x00ce: FILL_ARRAY_DATA , data: [0, 800} // fill-array
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofInt(r0)
            r0 = 800(0x320, double:3.953E-321)
            r3.setDuration(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            X.08ID r0 = new X.08ID
            r0.<init>()
            t.TimonTransmit.android_animation_Animator_addListener(r3, r0)
            Y.AUListenerS0S0111002_33 r4 = new Y.AUListenerS0S0111002_33
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r3.addUpdateListener(r4)
            r3.start()
            r5.B = r3
        L9a:
            com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl r0 = com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl.LIZ
            r0.getClass()
            java.util.Set<java.lang.String> r1 = com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl.LIZLLL
            java.lang.String r0 = r2.getAid()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto Lb2
            java.lang.String r0 = r2.getAid()
            r1.add(r0)
        Lb2:
            return
        Lb3:
            r0 = 80
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r1, r0)
            int r7 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L52
        Lc7:
            r6 = 0
            goto L48
        Lc9:
            r5.LJJJLIIL()
            goto L9a
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter.LJJJJZ(boolean):void");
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new View.OnClickListener() { // from class: X.04j7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1219404j7.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1219404j7 viewOnClickListenerC1219404j7, View view) {
                    String simpleName;
                    viewOnClickListenerC1219404j7.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1219404j7.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedRecommendFeedbackCardPresenter$init$2", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedRecommendFeedbackCardPresenter$init$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pvb);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this, 155));
            if (LLMRecommendFontAdaptExp.LIZ()) {
                C21620319cc c21620319cc = C21620319cc.LIZIZ;
                if (c21620319cc.LIZ()) {
                    int i = C08WO.LIZ[c21620319cc.LIZIZ().ordinal()];
                    if (i != 1) {
                        if (i != 2 && i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        f10043J = 22;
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

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        Aweme aweme;
        State stateLJJJIL;
        InteractCardStruct interactCardStruct;
        String str;
        List<InteractCardWord> list;
        String str2;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (stateLJJJIL = LJJJIL()) != State.SHOWN && stateLJJJIL != State.NOT_AVAILABLE && (interactCardStruct = aweme.interactCard) != null && (str = interactCardStruct.cardTitle) != null && (list = interactCardStruct.words) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (InteractCardWord interactCardWord : list) {
                if (interactCardWord == null || (str2 = interactCardWord.text) == null) {
                    str2 = "";
                }
                arrayList.add(str2);
            }
            int size = arrayList.size();
            if (3 <= size && size < 7) {
                int i = f10043J;
                int length = str.length();
                if (1 <= length && length <= i) {
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            int length2 = ((String) it.next()).length();
                            if (1 > length2 || length2 >= 11) {
                                return;
                            }
                        }
                    }
                    getQuery().LJIIJ(R.id.pvf).LJJIII(str);
                    getQuery().LJJ(new ALambdaS529S0200000_4(this, (FeedRecommendFeedbackCardPresenter) arrayList, (List<String>) 56));
                    if (stateLJJJIL == State.SHOWING) {
                        getQuery().LJJ(new ALambdaS864S0100000_33(this, 400));
                    }
                }
            }
        }
    }
}
