package com.ss.android.ugc.aweme.lvideo.filter;

import X.C2398509Lg;
import X.C2398709Li;
import X.C2398909Lk;
import X.C2399309Lo;
import X.C782502uq;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.lvideo.filter.model.LoadMoreStatus;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S0110100_4;
import kotlin.jvm.internal.ALambdaS33S0100100_4;
import kotlin.jvm.internal.ALambdaS3S1101100_4;
import kotlin.jvm.internal.ALambdaS75S0110000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes45.dex */
public final class TheaterFilterViewModel extends ViewModel {
    public final C2398709Li a = new C2398709Li();
    public final MutableStateFlow<C2398909Lk> b;
    public final StateFlow<PageStatus> c;
    public final StateFlow<List<C782502uq>> d;
    public final StateFlow<C2398509Lg> e;
    public Job f;
    public final ArrayList<String> g;
    public boolean h;

    public TheaterFilterViewModel() {
        C2398909Lk c2398909Lk = C2398909Lk.LIZLLL;
        final MutableStateFlow<C2398909Lk> MutableStateFlow = StateFlowKt.MutableStateFlow(c2398909Lk);
        this.b = MutableStateFlow;
        Flow<PageStatus> flow = new Flow<PageStatus>() { // from class: com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super PageStatus> flowCollector, Continuation continuation) {
                Object objCollect = MutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$1$2", f = "TheaterFilterViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L37
                        r4 = r7
                        com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L37
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r2 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r2) goto L3d
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                        X.09Lk r6 = (X.C2398909Lk) r6
                        com.ss.android.ugc.aweme.lvideo.filter.PageStatus r0 = r6.LIZ
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L37:
                        com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L3d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.c = FlowKt.stateIn(flow, viewModelScope, companion.getEagerly(), PageStatus.LOADING);
        this.d = FlowKt.stateIn(new Flow<List<? extends C782502uq>>() { // from class: com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$2
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super List<? extends C782502uq>> flowCollector, Continuation continuation) {
                Object objCollect = MutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$2$2", f = "TheaterFilterViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L37
                        r4 = r7
                        com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$2$2$1 r4 = (com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L37
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r2 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r2) goto L3d
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                        X.09Lk r6 = (X.C2398909Lk) r6
                        java.util.List<X.02uq> r0 = r6.LIZIZ
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L37:
                        com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$2$2$1 r4 = new com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$2$2$1
                        r4.<init>(r7)
                        goto L12
                    L3d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, ViewModelKt.getViewModelScope(this), companion.getEagerly(), CollectionsKt__CollectionsKt.emptyList());
        this.e = FlowKt.stateIn(new Flow<C2398509Lg>() { // from class: com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$3
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super C2398509Lg> flowCollector, Continuation continuation) {
                Object objCollect = MutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$3$2, reason: invalid class name */
            /* loaded from: classes49.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$3$2", f = "TheaterFilterViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$3$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L37
                        r4 = r7
                        com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$3$2$1 r4 = (com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L37
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r2 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r2) goto L3d
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                        X.09Lk r6 = (X.C2398909Lk) r6
                        X.09Lg r0 = r6.LIZJ
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L37:
                        com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$3$2$1 r4 = new com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$3$2$1
                        r4.<init>(r7)
                        goto L12
                    L3d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterViewModel$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, ViewModelKt.getViewModelScope(this), companion.getEagerly(), c2398909Lk.LIZJ);
        this.g = new ArrayList<>();
        this.h = true;
    }

    public final void setState(Function1<? super C2398909Lk, C2398909Lk> function1) {
        MutableStateFlow<C2398909Lk> mutableStateFlow = this.b;
        mutableStateFlow.setValue(function1.invoke(mutableStateFlow.getValue()));
    }

    public final void Yk1(int i, String filterPageId) {
        Intrinsics.checkNotNullParameter(filterPageId, "filterPageId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2398709Li c2398709Li = this.a;
        c2398709Li.getClass();
        FlowKt.launchIn(ResultKt.LJFF(ResultKt.LJI(FlowKt.onStart(c2398709Li.LIZIZ.LIZIZ(new C2399309Lo(filterPageId, i)), new TheaterFilterViewModel$loadCategory$1(this, null)), new ALambdaS3S1101100_4(filterPageId, this, i, jCurrentTimeMillis, 0)), new ALambdaS33S0100100_4(this, jCurrentTimeMillis, 3)), ViewModelKt.getViewModelScope(this));
    }

    public final void Zk1(int i, boolean z) {
        if (!z) {
            Job job = this.f;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        } else if (this.a.LJ == LoadMoreStatus.LOADING || !this.h) {
            return;
        }
        this.f = FlowKt.launchIn(FlowKt.onCompletion(ResultKt.LJFF(ResultKt.LJI(FlowKt.onStart(this.a.LIZIZ(i, z), new TheaterFilterViewModel$searchFilms$1(z, this, null)), new ALambdaS1S0110100_4(System.currentTimeMillis(), z, this, 0)), new ALambdaS75S0110000_4(z, this, 8)), new TheaterFilterViewModel$searchFilms$4(null)), ViewModelKt.getViewModelScope(this));
    }
}
