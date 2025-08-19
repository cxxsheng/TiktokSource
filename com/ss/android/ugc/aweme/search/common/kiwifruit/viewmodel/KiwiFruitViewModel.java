package com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel;

import X.C0ZJQ;
import X.C1212270hXi;
import X.C1212300hXl;
import X.C370610EYe;
import X.C881690Ybc;
import X.InterfaceC1182970gmS;
import X.InterfaceC1184130goK;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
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

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f12051t = 0;
    public final MutableStateFlow<Pair<C1212300hXl, Boolean>> a;
    public final StateFlow<Pair<C1212300hXl, Boolean>> b;
    public final MutableStateFlow<C370610EYe> c;
    public final StateFlow<C370610EYe> d;
    public final MutableStateFlow<Integer> e;
    public final StateFlow<Integer> f;
    public final MutableSharedFlow<Integer> g;
    public final SharedFlow<Integer> h;
    public final MutableSharedFlow<Unit> i;
    public final SharedFlow<Unit> j;
    public final MutableSharedFlow<Unit> k;
    public final SharedFlow<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableSharedFlow<Unit> f12052m;
    public final SharedFlow<Unit> n;
    public C0ZJQ o;
    public Job p;
    public int q;
    public boolean r;
    public Function0<? extends Fragment> s;

    public abstract int getCurrentBehaviorStatus();

    public abstract int getKiwiModeRangeHeight();

    public final void closeTipTask() {
        Job job = this.p;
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
    public final boolean isKiwiFruitMode() {
        C1212300hXl c1212300hXlYk1 = Yk1();
        if (c1212300hXlYk1 == null || !c1212300hXlYk1.LJ) {
            return false;
        }
        return true;
    }

    public final C1212300hXl Yk1() {
        Pair<C1212300hXl, Boolean> value = this.a.getValue();
        if (value != null) {
            return value.getFirst();
        }
        return null;
    }

    public final void mobHide() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C2433081(null), 3, null);
    }

    public final void mobShow() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C2433091(null), 3, null);
    }

    public final void startTipTask() {
        Job job = this.p;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C2433101(null), 3, null);
        this.p = jobLaunch$default;
        if (jobLaunch$default != null) {
            jobLaunch$default.invokeOnCompletion(new ALambdaS892S0100000_8(this, 355));
        }
    }

    public KiwiFruitViewModel() {
        MutableStateFlow<Pair<C1212300hXl, Boolean>> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.a = MutableStateFlow;
        this.b = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<C370610EYe> MutableStateFlow2 = StateFlowKt.MutableStateFlow(new C370610EYe(0));
        this.c = MutableStateFlow2;
        this.d = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<Integer> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this.e = MutableStateFlow3;
        this.f = FlowKt.asStateFlow(MutableStateFlow3);
        MutableSharedFlow<Integer> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.g = mutableSharedFlowMutableSharedFlow$default;
        this.h = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        MutableSharedFlow<Unit> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 1, bufferOverflow);
        this.i = MutableSharedFlow;
        this.j = FlowKt.asSharedFlow(MutableSharedFlow);
        MutableSharedFlow<Unit> MutableSharedFlow2 = SharedFlowKt.MutableSharedFlow(1, 1, bufferOverflow);
        this.k = MutableSharedFlow2;
        this.l = FlowKt.asSharedFlow(MutableSharedFlow2);
        MutableSharedFlow<Unit> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.f12052m = mutableSharedFlowMutableSharedFlow$default2;
        this.n = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default2);
    }

    @Override // X.InterfaceC1182970gmS
    public final View getBottomSheetView(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.w_2_res_0x7f0a986f);
    }

    public void closeKiwiMode(boolean z) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(z, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel$mobHide$1", f = "KiwiFruitViewModel.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel$mobHide$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433081(Continuation<? super C2433081> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KiwiFruitViewModel.this.new C2433081(continuation);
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
                MutableSharedFlow<Unit> mutableSharedFlow = KiwiFruitViewModel.this.k;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(unit, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel$mobShow$1", f = "KiwiFruitViewModel.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel$mobShow$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433091(Continuation<? super C2433091> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KiwiFruitViewModel.this.new C2433091(continuation);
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
                MutableSharedFlow<Unit> mutableSharedFlow = KiwiFruitViewModel.this.i;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(unit, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC1182970gmS
    public final int getCustomFilterPanelOffset(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int[] iArr = {0, 0};
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w_1_res_0x7f0a986e);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w_2_res_0x7f0a986f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
        return iArr[1] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getTop();
    }

    @Override // X.InterfaceC1182970gmS
    public final boolean isCustomPanY(View view) {
        Fragment fragmentInvoke;
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            Function0<? extends Fragment> function0 = this.s;
            if (function0 == null || (fragmentInvoke = function0.invoke()) == null || view != fragmentInvoke.getView()) {
                return false;
            }
            if (!isKiwiFruitMode()) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.kiw1.vie1.kiw6", "iscuspan6y", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel$closeKiwiMode$1", f = "KiwiFruitViewModel.kt", i = {}, l = {93, 94}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel$closeKiwiMode$1, reason: invalid class name */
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
        
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.sea.com.kiw1.vie1.KiwiFruitViewModel$closeKiwiMode$1", "invokeSuspend", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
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
                com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel r1 = com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel.this
                goto L42
            L14:
                kotlin.ResultKt.throwOnFailure(r7)
                com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel r0 = com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel.this
                kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r1 = r0.f12052m
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                r6.label = r2
                java.lang.Object r0 = r1.emit(r0, r6)
                if (r0 != r5) goto L29
                return r5
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
            L29:
                com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel r0 = com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel.this
                kotlinx.coroutines.flow.MutableStateFlow<kotlin.Pair<X.0hXl, java.lang.Boolean>> r3 = r0.a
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
                kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r0 = r1.k     // Catch: java.lang.Throwable -> L52
                r0.resetReplayCache()     // Catch: java.lang.Throwable -> L52
                kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r0 = r1.i     // Catch: java.lang.Throwable -> L52
                r0.resetReplayCache()     // Catch: java.lang.Throwable -> L52
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L52
                kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L52
                goto L65
            L52:
                r4 = move-exception
                java.lang.String r3 = "java/lang/Throwable"
                java.lang.String r2 = "1"
                java.lang.String r1 = "c.s.a.u.aw.sea.com.kiw1.vie1.KiwiFruitViewModel$closeKiwiMode$1"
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
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel$startTipTask$1", f = "KiwiFruitViewModel.kt", i = {1}, l = {135, 146}, m = "invokeSuspend", n = {"timeNum"}, s = {"I$0"})
    /* renamed from: com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel$startTipTask$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int I$0;
        public int label;

        public C2433101(Continuation<? super C2433101> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KiwiFruitViewModel.this.new C2433101(continuation);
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
                com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel r0 = com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel.this
                kotlinx.coroutines.flow.MutableStateFlow<X.0EYe> r2 = r0.c
                java.lang.Object r0 = r2.getValue()
                X.0EYe r0 = (X.C370610EYe) r0
                java.lang.String r1 = r0.LIZIZ
                r0.getClass()
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
                X.0EYe r0 = new X.0EYe
                r0.<init>(r3, r1)
                r2.setValue(r0)
                r7 = 3
            L46:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                r1.append(r7)
                java.lang.String r0 = "秒后自动收起"
                r1.append(r0)
                java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel r0 = com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel.this
                kotlinx.coroutines.flow.MutableStateFlow<X.0EYe> r2 = r0.c
                java.lang.Object r0 = r2.getValue()
                X.0EYe r0 = (X.C370610EYe) r0
                boolean r1 = r0.LIZ
                r0.getClass()
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r5)
                X.0EYe r0 = new X.0EYe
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
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel.C2433101.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public void Zk1(C1212270hXi data, boolean z, InterfaceC1184130goK interfaceC1184130goK, C881690Ybc c881690Ybc) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new KiwiFruitViewModel$startKiwiMode$1(this, data, z, null), 3, null);
    }
}
