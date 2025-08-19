package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel;

import X.C0ZJF;
import X.C0ZJJ;
import X.C1212290hXk;
import X.C1212310hXm;
import X.C370620EYf;
import X.C383760EuR;
import X.InterfaceC1182970gmS;
import X.InterfaceC1217010hfM;
import X.InterfaceC383790EuU;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public abstract class KiwiFruitViewModel extends ViewModel implements InterfaceC1182970gmS {
    public static final Companion Companion = new Companion();
    public final SharedFlow<Unit> closeKiwiModeAction;
    public boolean isInitReportFinish;
    public final StateFlow<Pair<C1212310hXm, Boolean>> kiwiFlow;
    public C0ZJJ kiwiViewProvider;
    public Function0<? extends Fragment> linkFragment;
    public int lynxContainerHeight;
    public final MutableSharedFlow<Unit> mCloseKiwiModeAction;
    public final MutableStateFlow<Pair<C1212310hXm, Boolean>> mKiwiState;
    public final MutableSharedFlow<Unit> mMobHideEvent;
    public final MutableSharedFlow<Integer> mMobScrollEvent;
    public final MutableSharedFlow<Unit> mMobShowEvent;
    public final MutableStateFlow<Integer> mTheme;
    public final MutableStateFlow<C370620EYf> mViewState;
    public final SharedFlow<Unit> mobHideEvent;
    public final SharedFlow<Integer> mobScrollEvent;
    public final SharedFlow<Unit> mobShowEvent;
    public final StateFlow<Integer> theme;
    public Job tipAutoTask;
    public final StateFlow<C370620EYf> viewState;

    public abstract int getCurrentBehaviorStatus();

    public abstract /* synthetic */ C0ZJF getKiwiAutoPlayHandler();

    public abstract /* synthetic */ InterfaceC383790EuU getKiwiBehaviorStateHandler();

    public abstract int getKiwiModeRangeHeight();

    public final SharedFlow<Unit> getCloseKiwiModeAction() {
        return this.closeKiwiModeAction;
    }

    public final StateFlow<Pair<C1212310hXm, Boolean>> getKiwiFlow() {
        return this.kiwiFlow;
    }

    public final Function0<Fragment> getLinkFragment() {
        return this.linkFragment;
    }

    public final int getLynxContainerHeight() {
        return this.lynxContainerHeight;
    }

    public final SharedFlow<Unit> getMobHideEvent() {
        return this.mobHideEvent;
    }

    public final SharedFlow<Integer> getMobScrollEvent() {
        return this.mobScrollEvent;
    }

    public final SharedFlow<Unit> getMobShowEvent() {
        return this.mobShowEvent;
    }

    public final StateFlow<Integer> getTheme() {
        return this.theme;
    }

    public C0ZJJ getViewProvider() {
        return this.kiwiViewProvider;
    }

    public final StateFlow<C370620EYf> getViewState() {
        return this.viewState;
    }

    public final boolean isInitReportFinish() {
        return this.isInitReportFinish;
    }

    public final boolean canReportMobShow() {
        if (isKiwiFruitMode() && this.isInitReportFinish) {
            return true;
        }
        return false;
    }

    public final void closeTipTask() {
        Job job = this.tipAutoTask;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final boolean isBehaviorExpand() {
        if (getCurrentBehaviorStatus() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1182970gmS
    public boolean isKiwiFruitMode() {
        C1212310hXm kiwiState = getKiwiState();
        if (kiwiState == null || !kiwiState.LJ) {
            return false;
        }
        return true;
    }

    public final C1212310hXm getKiwiState() {
        Pair<C1212310hXm, Boolean> value = this.mKiwiState.getValue();
        if (value != null) {
            return value.getFirst();
        }
        return null;
    }

    public final void mobHide() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C2430751(null), 3, null);
    }

    public final void mobShow() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C2430761(null), 3, null);
    }

    public final boolean needInterceptMobShow() {
        if (isKiwiFruitMode() && getCurrentBehaviorStatus() != 3) {
            return true;
        }
        return false;
    }

    public final void startTipTask() {
        Job job = this.tipAutoTask;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C2430791(null), 3, null);
        this.tipAutoTask = jobLaunch$default;
        if (jobLaunch$default != null) {
            jobLaunch$default.invokeOnCompletion(new ALambdaS892S0100000_8(this, 138));
        }
    }

    public KiwiFruitViewModel() {
        MutableStateFlow<Pair<C1212310hXm, Boolean>> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.mKiwiState = MutableStateFlow;
        this.kiwiFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<C370620EYf> MutableStateFlow2 = StateFlowKt.MutableStateFlow(new C370620EYf(0));
        this.mViewState = MutableStateFlow2;
        this.viewState = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<Integer> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this.mTheme = MutableStateFlow3;
        this.theme = FlowKt.asStateFlow(MutableStateFlow3);
        MutableSharedFlow<Integer> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.mMobScrollEvent = mutableSharedFlowMutableSharedFlow$default;
        this.mobScrollEvent = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        MutableSharedFlow<Unit> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 1, bufferOverflow);
        this.mMobShowEvent = MutableSharedFlow;
        this.mobShowEvent = FlowKt.asSharedFlow(MutableSharedFlow);
        MutableSharedFlow<Unit> MutableSharedFlow2 = SharedFlowKt.MutableSharedFlow(1, 1, bufferOverflow);
        this.mMobHideEvent = MutableSharedFlow2;
        this.mobHideEvent = FlowKt.asSharedFlow(MutableSharedFlow2);
        MutableSharedFlow<Unit> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.mCloseKiwiModeAction = mutableSharedFlowMutableSharedFlow$default2;
        this.closeKiwiModeAction = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default2);
    }

    public final void setInitReportFinish(boolean z) {
        this.isInitReportFinish = z;
    }

    public final void setLinkFragment(Function0<? extends Fragment> function0) {
        this.linkFragment = function0;
    }

    public final void setLynxContainerHeight(int i) {
        this.lynxContainerHeight = i;
    }

    public final void setKiwiViewProvider(C0ZJJ provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.kiwiViewProvider = provider;
    }

    @Override // X.InterfaceC1182970gmS
    public View getBottomSheetView(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.w_2_res_0x7f0a986f);
    }

    @Override // X.InterfaceC1182970gmS
    public int getCustomFilterPanelOffset(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return getFilterPanelOffset(view);
    }

    public final void resetKiwi(boolean z) {
        closeTipTask();
        closeKiwiMode(z);
        this.kiwiViewProvider = null;
    }

    public static final class Companion {
        public final KiwiFruitViewModel get(FragmentActivity fragmentActivity) {
            if (fragmentActivity != null) {
                return (KiwiFruitViewModel) ViewModelProviders.of(fragmentActivity).get(C383760EuR.class);
            }
            return new C383760EuR();
        }

        public final KiwiFruitViewModel get(Fragment fragment) {
            if (fragment != null && fragment.getActivity() != null) {
                return (KiwiFruitViewModel) ViewModelProviders.of(fragment).get(C383760EuR.class);
            }
            return new C383760EuR();
        }

        public final KiwiFruitViewModel getFromFragmentRootView(View view) {
            Context context;
            View view2;
            Fragment fragmentInvoke;
            if (view == null) {
                context = null;
            } else {
                try {
                    context = view.getContext();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.kiw1.vie1.KiwiFruitViewModel$Companion", "getFromFragmentRootView", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            KiwiFruitViewModel kiwiFruitViewModel = get((FragmentActivity) context);
            Function0<Fragment> linkFragment = kiwiFruitViewModel.getLinkFragment();
            if (linkFragment != null && (fragmentInvoke = linkFragment.invoke()) != null) {
                view2 = fragmentInvoke.getView();
            } else {
                view2 = null;
            }
            if (view2 != view) {
                return null;
            }
            return kiwiFruitViewModel;
        }
    }

    public void closeKiwiMode(boolean z) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(z, null), 3, null);
    }

    public final void onChangeTheme(int i) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C2430771(i, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel$mobHide$1", f = "KiwiFruitViewModel.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel$mobHide$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2430751(Continuation<? super C2430751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KiwiFruitViewModel.this.new C2430751(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<Unit> mutableSharedFlow = KiwiFruitViewModel.this.mMobHideEvent;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(unit, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel$mobShow$1", f = "KiwiFruitViewModel.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel$mobShow$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2430761(Continuation<? super C2430761> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KiwiFruitViewModel.this.new C2430761(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<Unit> mutableSharedFlow = KiwiFruitViewModel.this.mMobShowEvent;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(unit, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel$onChangeTheme$1", f = "KiwiFruitViewModel.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel$onChangeTheme$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $theme;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430771(int i, Continuation<? super C2430771> continuation) {
            super(2, continuation);
            this.$theme = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KiwiFruitViewModel.this.new C2430771(this.$theme, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<Integer> mutableStateFlow = KiwiFruitViewModel.this.mTheme;
                Integer numBoxInt = Boxing.boxInt(this.$theme);
                this.label = 1;
                if (mutableStateFlow.emit(numBoxInt, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final int getFilterPanelOffset(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        int[] iArr = {0, 0};
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.w_1_res_0x7f0a986e);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.w_2_res_0x7f0a986f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
        return iArr[1] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getTop();
    }

    @Override // X.InterfaceC1182970gmS
    public boolean isCustomPanY(View view) {
        Fragment fragmentInvoke;
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            Function0<? extends Fragment> function0 = this.linkFragment;
            if (function0 == null || (fragmentInvoke = function0.invoke()) == null || view != fragmentInvoke.getView()) {
                return false;
            }
            if (!isKiwiFruitMode()) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.kiw1.vie1.kiw6", "iscuspan6y", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel$closeKiwiMode$1", f = "KiwiFruitViewModel.kt", i = {}, l = {90, 91}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel$closeKiwiMode$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $needResetSheet;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$needResetSheet = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KiwiFruitViewModel.this.new AnonymousClass1(this.$needResetSheet, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(1:(1:(6:6|7|22|15|18|19)(2:20|21))(1:11))(2:8|(1:10))|12|(1:14)|7|22|15|18|19) */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
        
            r4 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
        
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.d.com5.kiw1.vie1.KiwiFruitViewModel$closeKiwiMode$1", "invokeSuspend", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
            kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r4));
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                r4 = 2
                r2 = 1
                if (r0 == 0) goto L14
                if (r0 == r2) goto L26
                if (r0 != r4) goto L68
                kotlin.ResultKt.throwOnFailure(r7)
            L11:
                com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel r1 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel.this
                goto L42
            L14:
                kotlin.ResultKt.throwOnFailure(r7)
                com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel.this
                kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r1 = r0.mCloseKiwiModeAction
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                r6.label = r2
                java.lang.Object r0 = r1.emit(r0, r6)
                if (r0 != r5) goto L29
                return r5
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
            L29:
                com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel.this
                kotlinx.coroutines.flow.MutableStateFlow<kotlin.Pair<X.0hXm, java.lang.Boolean>> r3 = r0.mKiwiState
                kotlin.Pair r2 = new kotlin.Pair
                boolean r0 = r6.$needResetSheet
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                r0 = 0
                r2.<init>(r0, r1)
                r6.label = r4
                java.lang.Object r0 = r3.emit(r2, r6)
                if (r0 != r5) goto L11
                return r5
            L42:
                kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r0 = r1.mMobHideEvent     // Catch: java.lang.Throwable -> L52
                r0.resetReplayCache()     // Catch: java.lang.Throwable -> L52
                kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r0 = r1.mMobShowEvent     // Catch: java.lang.Throwable -> L52
                r0.resetReplayCache()     // Catch: java.lang.Throwable -> L52
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L52
                kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L52
                goto L65
            L52:
                r4 = move-exception
                java.lang.String r3 = "java/lang/Throwable"
                java.lang.String r2 = "1"
                java.lang.String r1 = "c.s.a.u.aw.d.com5.kiw1.vie1.KiwiFruitViewModel$closeKiwiMode$1"
                java.lang.String r0 = "invokeSuspend"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r0)
            L65:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L68:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel$startKiwiMode$1", f = "KiwiFruitViewModel.kt", i = {}, l = {102, 120}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel$startKiwiMode$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes20.dex */
    public static final class C2430781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1212290hXk $data;
        public final /* synthetic */ boolean $needResetSheet;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430781(C1212290hXk c1212290hXk, boolean z, Continuation<? super C2430781> continuation) {
            super(2, continuation);
            this.$data = c1212290hXk;
            this.$needResetSheet = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KiwiFruitViewModel.this.new C2430781(this.$data, this.$needResetSheet, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String imprId;
            String string;
            String string2;
            Boolean boolIsAutoPlay;
            Boolean needPlayFinish;
            Boolean boolIsWrapHeight;
            boolean z;
            Map<String, Object> logInfo;
            Object obj2;
            Map<String, Object> logInfo2;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<Pair<C1212310hXm, Boolean>> mutableStateFlow = KiwiFruitViewModel.this.mKiwiState;
                C1212290hXk c1212290hXk = this.$data;
                String str = c1212290hXk.LIZ;
                KiwiStruct kiwiStruct = c1212290hXk.LIZJ;
                LogPbBean logPbBean = c1212290hXk.LIZLLL;
                Boolean boolBoxBoolean = null;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                C1212290hXk c1212290hXk2 = this.$data;
                String str2 = c1212290hXk2.LJFF;
                KiwiStruct kiwiStruct2 = c1212290hXk2.LIZJ;
                if (kiwiStruct2 != null && (logInfo2 = kiwiStruct2.getLogInfo()) != null && (obj3 = logInfo2.get("search_result_id")) != null) {
                    string = obj3.toString();
                } else {
                    string = null;
                }
                C1212290hXk c1212290hXk3 = this.$data;
                String str3 = c1212290hXk3.LJI;
                KiwiStruct kiwiStruct3 = c1212290hXk3.LIZJ;
                if (kiwiStruct3 != null && (logInfo = kiwiStruct3.getLogInfo()) != null && (obj2 = logInfo.get("token_type")) != null) {
                    string2 = obj2.toString();
                } else {
                    string2 = null;
                }
                C1212290hXk c1212290hXk4 = this.$data;
                LogPbBean logPbBean2 = c1212290hXk4.LIZLLL;
                String str4 = c1212290hXk4.LIZIZ;
                KiwiStruct kiwiStruct4 = c1212290hXk4.LIZJ;
                if (kiwiStruct4 != null) {
                    boolIsAutoPlay = kiwiStruct4.isAutoPlay();
                } else {
                    boolIsAutoPlay = null;
                }
                KiwiStruct kiwiStruct5 = this.$data.LIZJ;
                if (kiwiStruct5 != null) {
                    needPlayFinish = kiwiStruct5.getNeedPlayFinish();
                } else {
                    needPlayFinish = null;
                }
                KiwiStruct kiwiStruct6 = this.$data.LIZJ;
                if (kiwiStruct6 != null) {
                    boolIsWrapHeight = kiwiStruct6.isWrapHeight();
                } else {
                    boolIsWrapHeight = null;
                }
                KiwiStruct kiwiStruct7 = this.$data.LIZJ;
                if (kiwiStruct7 != null) {
                    boolBoxBoolean = Boxing.boxBoolean(kiwiStruct7.isNativeReportShow());
                }
                KiwiStruct kiwiStruct8 = this.$data.LIZJ;
                if (kiwiStruct8 != null && kiwiStruct8.isAladdin()) {
                    z = true;
                } else {
                    z = false;
                }
                Pair<C1212310hXm, Boolean> pair = new Pair<>(new C1212310hXm(str, str2, imprId, string, kiwiStruct, str3, string2, str4, logPbBean2, boolIsAutoPlay, needPlayFinish, boolIsWrapHeight, boolBoxBoolean, z), Boxing.boxBoolean(this.$needResetSheet));
                this.label = 1;
                if (mutableStateFlow.emit(pair, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MutableStateFlow<Integer> mutableStateFlow2 = KiwiFruitViewModel.this.mTheme;
            Integer numBoxInt = Boxing.boxInt(this.$data.LJII);
            this.label = 2;
            if (mutableStateFlow2.emit(numBoxInt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel$startTipTask$1", f = "KiwiFruitViewModel.kt", i = {1}, l = {NitaOptAB.OPEN_ALL, 138}, m = "invokeSuspend", n = {"timeNum"}, s = {"I$0"})
    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel$startTipTask$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int I$0;
        public int label;

        public C2430791(Continuation<? super C2430791> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KiwiFruitViewModel.this.new C2430791(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:17:0x007e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007c -> B:7:0x0015). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r8.label
                java.lang.String r5 = "tipText"
                r4 = 2
                r3 = 1
                if (r0 == 0) goto L1a
                if (r0 == r3) goto L28
                if (r0 != r4) goto L7f
                int r7 = r8.I$0
                kotlin.ResultKt.throwOnFailure(r9)
            L15:
                if (r7 > 0) goto L46
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L1a:
                kotlin.ResultKt.throwOnFailure(r9)
                r8.label = r3
                r0 = 400(0x190, double:1.976E-321)
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r8)
                if (r0 != r6) goto L2b
                return r6
            L28:
                kotlin.ResultKt.throwOnFailure(r9)
            L2b:
                com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel.this
                kotlinx.coroutines.flow.MutableStateFlow<X.0EYf> r2 = r0.mViewState
                java.lang.Object r0 = r2.getValue()
                X.0EYf r0 = (X.C370620EYf) r0
                java.lang.String r1 = r0.LIZIZ
                r0.getClass()
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
                X.0EYf r0 = new X.0EYf
                r0.<init>(r3, r1)
                r2.setValue(r0)
                r7 = 3
            L46:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                r1.append(r7)
                java.lang.String r0 = "秒后自动收起"
                r1.append(r0)
                java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel.this
                kotlinx.coroutines.flow.MutableStateFlow<X.0EYf> r2 = r0.mViewState
                java.lang.Object r0 = r2.getValue()
                X.0EYf r0 = (X.C370620EYf) r0
                boolean r1 = r0.LIZ
                r0.getClass()
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r5)
                X.0EYf r0 = new X.0EYf
                r0.<init>(r1, r3)
                r2.setValue(r0)
                int r7 = r7 + (-1)
                r8.I$0 = r7
                r8.label = r4
                r0 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r8)
                if (r0 != r6) goto L15
                return r6
            L7f:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel.C2430791.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public void startKiwiMode(C1212290hXk data, boolean z, InterfaceC1217010hfM interfaceC1217010hfM) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C2430781(data, z, null), 3, null);
    }
}
