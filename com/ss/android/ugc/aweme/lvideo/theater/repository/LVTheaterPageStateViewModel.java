package com.ss.android.ugc.aweme.lvideo.theater.repository;

import X.C09JC;
import X.C09KN;
import X.InterfaceC2383809Fp;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.feed.model.longvideo.GuideConfig;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes45.dex */
public final class LVTheaterPageStateViewModel extends ViewModel {
    public final LVTheaterPageRepository a;
    public final MutableStateFlow<C09JC> b;
    public final StateFlow<PageState> c;
    public final StateFlow<LoadState> d;
    public final StateFlow<List<InterfaceC2383809Fp>> e;
    public final SharedFlow<C09KN> f;
    public final QArchLiveData<GuideConfig> g;

    public final void loadMore() {
        LVTheaterPageRepository lVTheaterPageRepository = this.a;
        if (lVTheaterPageRepository.LJIIIZ.getValue() != LoadState.Loading) {
            if (!lVTheaterPageRepository.LIZJ.LIZLLL && !lVTheaterPageRepository.LIZLLL.LIZLLL) {
                lVTheaterPageRepository.LJIIIIZZ.setValue(LoadState.Empty);
            } else {
                lVTheaterPageRepository.LJIJ = BuildersKt__Builders_commonKt.launch$default(lVTheaterPageRepository.LIZ, null, null, new LVTheaterPageRepository$loadMore$1(lVTheaterPageRepository, null), 3, null);
            }
        }
    }

    public LVTheaterPageStateViewModel() {
        LVTheaterPageRepository lVTheaterPageRepository = new LVTheaterPageRepository(ViewModelKt.getViewModelScope(this));
        this.a = lVTheaterPageRepository;
        final MutableStateFlow<C09JC> MutableStateFlow = StateFlowKt.MutableStateFlow(C09JC.LIZLLL);
        this.b = MutableStateFlow;
        Flow<PageState> flow = new Flow<PageState>() { // from class: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super PageState> flowCollector, Continuation continuation) {
                Object objCollect = MutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$1$2", f = "LVTheaterPageStateViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L37
                        r4 = r7
                        com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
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
                        X.09JC r6 = (X.C09JC) r6
                        com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState r0 = r6.LIZ
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L37:
                        com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L3d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.c = FlowKt.stateIn(flow, viewModelScope, companion.getEagerly(), PageState.Loading);
        this.d = FlowKt.stateIn(new Flow<LoadState>() { // from class: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$2
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super LoadState> flowCollector, Continuation continuation) {
                Object objCollect = MutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$2$2", f = "LVTheaterPageStateViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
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
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L37
                        r4 = r7
                        com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$2$2$1 r4 = (com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r4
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
                        X.09JC r6 = (X.C09JC) r6
                        com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState r0 = r6.LIZIZ
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L37:
                        com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$2$2$1 r4 = new com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$2$2$1
                        r4.<init>(r7)
                        goto L12
                    L3d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, ViewModelKt.getViewModelScope(this), companion.getEagerly(), LoadState.Normal);
        this.e = FlowKt.stateIn(new Flow<List<? extends InterfaceC2383809Fp>>() { // from class: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$3
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super List<? extends InterfaceC2383809Fp>> flowCollector, Continuation continuation) {
                Object objCollect = MutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$3$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$3$2", f = "LVTheaterPageStateViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$3$2$1, reason: invalid class name */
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
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L37
                        r4 = r7
                        com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$3$2$1 r4 = (com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r4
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
                        X.09JC r6 = (X.C09JC) r6
                        java.util.List<X.09Fp> r0 = r6.LIZJ
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L37:
                        com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$3$2$1 r4 = new com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$3$2$1
                        r4.<init>(r7)
                        goto L12
                    L3d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageStateViewModel$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, ViewModelKt.getViewModelScope(this), companion.getEagerly(), CollectionsKt__CollectionsKt.emptyList());
        this.f = lVTheaterPageRepository.LJFF;
        this.g = new QArchLiveData<>();
    }

    public final void setState(Function1<? super C09JC, C09JC> function1) {
        MutableStateFlow<C09JC> mutableStateFlow = this.b;
        mutableStateFlow.setValue(function1.invoke(mutableStateFlow.getValue()));
    }

    public final void Zk1(Function0<Unit> afterRefresh) {
        Intrinsics.checkNotNullParameter(afterRefresh, "afterRefresh");
        setState(AFLambdaS356S0000000_4.get$arr$(436));
        this.a.LIZIZ(afterRefresh);
    }

    public final void al1(Function1<? super BlockBeanInfo, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LVTheaterPageRepository lVTheaterPageRepository = this.a;
        lVTheaterPageRepository.getClass();
        FlowKt.launchIn(FlowKt.onEach(lVTheaterPageRepository.LIZJ.LIZIZ(lVTheaterPageRepository.LJIILIIL, lVTheaterPageRepository.LJIILJJIL, lVTheaterPageRepository.LJIILL, lVTheaterPageRepository.LJIILLIIL), new LVTheaterPageRepository$refreshHistory$1(callback, null)), lVTheaterPageRepository.LIZ);
    }

    public final void Yk1(String id, PageEntityType requestType, int i, String scene) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        LVTheaterPageRepository lVTheaterPageRepository = this.a;
        lVTheaterPageRepository.getClass();
        lVTheaterPageRepository.LJIILIIL = id;
        lVTheaterPageRepository.LJIILJJIL = requestType;
        lVTheaterPageRepository.LJIILL = i;
        lVTheaterPageRepository.LJIILLIIL = scene;
        FlowKt.launchIn(FlowKt.onEach(this.a.LJIIIZ, new LVTheaterPageStateViewModel$observeRepository$1(this, null)), ViewModelKt.getViewModelScope(this));
        FlowKt.launchIn(ResultKt.LJFF(ResultKt.LJI(this.a.LJIIL, new ALambdaS888S0100000_4(this, 573)), new ALambdaS888S0100000_4(this, 574)), ViewModelKt.getViewModelScope(this));
        FlowKt.launchIn(FlowKt.onEach(this.a.LJII, new LVTheaterPageStateViewModel$observeRepository$4(this, null)), ViewModelKt.getViewModelScope(this));
        this.a.LIZIZ(null);
    }
}
