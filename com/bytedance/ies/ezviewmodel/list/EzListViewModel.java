package com.bytedance.ies.ezviewmodel.list;

import X.C0XH2;
import X.C374370EfI;
import X.C383960Eul;
import X.C847670X7a;
import X.InterfaceC847830X7q;
import X.InterfaceC850150XGo;
import Y.AObjectS500S0100000_20;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.EzViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes14.dex */
public abstract class EzListViewModel<Key, Value> extends EzViewModel<C374370EfI<Value>> {
    public String b;
    public final Lazy c;

    public abstract IEzPagingConfig<Key, Value> providePagingConfig();

    public final String getMonitorSceneName$ezlist_release() {
        return this.b;
    }

    public final void cancelPreJob() {
        getPaging().q();
    }

    public final InterfaceC847830X7q<Value> getData() {
        return getPaging().LIZJ();
    }

    public final C0XH2<Key> getEzPagingState() {
        return getPaging().o();
    }

    public final InterfaceC850150XGo<Key, Value> getPaging() {
        return (InterfaceC850150XGo) this.c.getValue();
    }

    public final boolean hasNext() {
        return getPaging().r().LIZ();
    }

    public final boolean hasPre() {
        return getPaging().r().LIZIZ();
    }

    public final boolean isError() {
        return ((C374370EfI) this.a.LIZIZ).b instanceof C383960Eul;
    }

    public final boolean isLoading() {
        return getPaging().r().LJ.LIZIZ();
    }

    @Override // com.bytedance.ies.ezviewmodel.EzViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        getPaging().destroy();
    }

    public InterfaceC850150XGo<Key, Value> provideEzPaging() {
        return providePagingConfig().LIZ();
    }

    public final boolean retry() {
        return getPaging().retry();
    }

    public final int size() {
        return getData().size();
    }

    public final boolean isLoadLatest() {
        C0XH2 c0xh2R = getPaging().r();
        if (c0xh2R.LJ.LIZIZ() && c0xh2R.LIZJ == EzPagingLoadType.LOAD_LATEST) {
            return true;
        }
        return false;
    }

    public final boolean isLoadMore() {
        C0XH2 c0xh2R = getPaging().r();
        if (c0xh2R.LJ.LIZIZ() && c0xh2R.LIZJ == EzPagingLoadType.LOAD_MORE) {
            return true;
        }
        return false;
    }

    public final boolean isRefresh() {
        if (getPaging().r().LIZJ == EzPagingLoadType.REFRESH) {
            return true;
        }
        return false;
    }

    public EzListViewModel() {
        this(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
    }

    public final void enableCleanState(boolean z) {
        getPaging().u(z);
    }

    public final void setMonitorSceneName$ezlist_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final Value get(int i) {
        return getData().get(i);
    }

    public final boolean refresh(boolean z) {
        return getPaging().LIZ(z);
    }

    public final void setEzPagingState(C0XH2<Key> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        getPaging().s(state);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EzListViewModel(C374370EfI<Value> initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.b = "ezlist_unknown_scene";
        this.c = LazyKt__LazyJVMKt.lazy(new AObjectS500S0100000_20(this, 3));
    }

    public final void observeLoadingLatest(Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        EzViewModel.al1(this, new PropertyReference1Impl() { // from class: com.bytedance.ies.ezviewmodel.list.EzListViewModel.observeLoadingLatest.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C374370EfI) obj).e);
            }
        }, new AnonymousClass2(action, null));
    }

    public final void observeLoadingMore(Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        EzViewModel.al1(this, new PropertyReference1Impl() { // from class: com.bytedance.ies.ezviewmodel.list.EzListViewModel.observeLoadingMore.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C374370EfI) obj).d);
            }
        }, new C2428662(action, null));
    }

    public final void observeRefreshing(Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        EzViewModel.al1(this, new PropertyReference1Impl() { // from class: com.bytedance.ies.ezviewmodel.list.EzListViewModel.observeRefreshing.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C374370EfI) obj).c);
            }
        }, new C2428682(action, null));
    }

    @DebugMetadata(c = "com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$3", f = "EzListViewModel.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$3, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<EzPagingEvent<Value>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<C383960Eul<Value>, Continuation<? super Unit>, Object> $action;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function2<? super C383960Eul<Value>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$action = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$action, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(EzPagingEvent<Value> ezPagingEvent, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(ezPagingEvent, continuation)).invokeSuspend(Unit.INSTANCE);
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
                EzPagingEvent ezPagingEvent = (EzPagingEvent) this.L$0;
                Function2<C383960Eul<Value>, Continuation<? super Unit>, Object> function2 = this.$action;
                Intrinsics.checkNotNull(ezPagingEvent, "null cannot be cast to non-null type com.bytedance.ies.ezlist.paging.EzPagingEvent.Error<Value of com.bytedance.ies.ezviewmodel.list.EzListViewModel>");
                this.label = 1;
                if (function2.invoke(ezPagingEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$3", f = "EzListViewModel.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2428643 extends SuspendLambda implements Function2<EzPagingEvent<Value>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<EzPagingEvent.Success<Value>, Continuation<? super Unit>, Object> $action;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2428643(Function2<? super EzPagingEvent.Success<Value>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C2428643> continuation) {
            super(2, continuation);
            this.$action = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2428643 c2428643 = new C2428643(this.$action, continuation);
            c2428643.L$0 = obj;
            return c2428643;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(EzPagingEvent<Value> ezPagingEvent, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(ezPagingEvent, continuation)).invokeSuspend(Unit.INSTANCE);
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
                EzPagingEvent ezPagingEvent = (EzPagingEvent) this.L$0;
                Function2<EzPagingEvent.Success<Value>, Continuation<? super Unit>, Object> function2 = this.$action;
                Intrinsics.checkNotNull(ezPagingEvent, "null cannot be cast to non-null type com.bytedance.ies.ezlist.paging.EzPagingEvent.Success<Value of com.bytedance.ies.ezviewmodel.list.EzListViewModel>");
                this.label = 1;
                if (function2.invoke(ezPagingEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadingLatest$2", f = "EzListViewModel.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadingLatest$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<Boolean, Continuation<? super Unit>, Object> $action;
        public /* synthetic */ boolean Z$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$action = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$action, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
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
                boolean z = this.Z$0;
                Function2<Boolean, Continuation<? super Unit>, Object> function2 = this.$action;
                Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                this.label = 1;
                if (function2.invoke(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadingMore$2", f = "EzListViewModel.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadingMore$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2428662 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<Boolean, Continuation<? super Unit>, Object> $action;
        public /* synthetic */ boolean Z$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2428662(Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C2428662> continuation) {
            super(2, continuation);
            this.$action = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2428662 c2428662 = new C2428662(this.$action, continuation);
            c2428662.Z$0 = ((Boolean) obj).booleanValue();
            return c2428662;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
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
                boolean z = this.Z$0;
                Function2<Boolean, Continuation<? super Unit>, Object> function2 = this.$action;
                Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                this.label = 1;
                if (function2.invoke(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeRefreshing$2", f = "EzListViewModel.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeRefreshing$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2428682 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<Boolean, Continuation<? super Unit>, Object> $action;
        public /* synthetic */ boolean Z$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2428682(Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C2428682> continuation) {
            super(2, continuation);
            this.$action = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2428682 c2428682 = new C2428682(this.$action, continuation);
            c2428682.Z$0 = ((Boolean) obj).booleanValue();
            return c2428682;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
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
                boolean z = this.Z$0;
                Function2<Boolean, Continuation<? super Unit>, Object> function2 = this.$action;
                Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                this.label = 1;
                if (function2.invoke(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void observeLoadError(Function2<? super C383960Eul<Value>, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        final SharedFlow<S> sharedFlow = this.a.LIZJ;
        final Flow<EzPagingEvent<Value>> flow = new Flow<EzPagingEvent<Value>>() { // from class: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = sharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$map$1$2", f = "EzListViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$map$1$2$1, reason: invalid class name */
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
                        boolean r0 = r7 instanceof com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L37
                        r4 = r7
                        com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$map$1$2$1 r4 = (com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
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
                        X.0EfI r6 = (X.C374370EfI) r6
                        com.bytedance.ies.ezlist.paging.EzPagingEvent<T> r0 = r6.b
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L37:
                        com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$map$1$2$1 r4 = new com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$map$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L3d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
        Yk1(FlowKt.distinctUntilChanged(new Flow<EzPagingEvent<Value>>() { // from class: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$filter$1$2", f = "EzListViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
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

                /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L37
                        r4 = r7
                        com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$filter$1$2$1 r4 = (com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r4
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
                        boolean r0 = r6 instanceof X.C383960Eul
                        if (r0 == 0) goto L22
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r6, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L37:
                        com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$filter$1$2$1 r4 = new com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$filter$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L3d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadError$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }), null, new AnonymousClass3(action, null));
    }

    public final void observeLoadSuccess(Function2<? super EzPagingEvent.Success<Value>, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        final SharedFlow<S> sharedFlow = this.a.LIZJ;
        final Flow<EzPagingEvent<Value>> flow = new Flow<EzPagingEvent<Value>>() { // from class: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = sharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$map$1$2", f = "EzListViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$map$1$2$1, reason: invalid class name */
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
                        boolean r0 = r7 instanceof com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L37
                        r4 = r7
                        com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$map$1$2$1 r4 = (com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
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
                        X.0EfI r6 = (X.C374370EfI) r6
                        com.bytedance.ies.ezlist.paging.EzPagingEvent<T> r0 = r6.b
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L37:
                        com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$map$1$2$1 r4 = new com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$map$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L3d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
        Yk1(FlowKt.distinctUntilChanged(new Flow<EzPagingEvent<Value>>() { // from class: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$filter$1$2", f = "EzListViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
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

                /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L37
                        r4 = r7
                        com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$filter$1$2$1 r4 = (com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r4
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
                        boolean r0 = r6 instanceof com.bytedance.ies.ezlist.paging.EzPagingEvent.Success
                        if (r0 == 0) goto L22
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r6, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L37:
                        com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$filter$1$2$1 r4 = new com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$filter$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L3d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezviewmodel.list.EzListViewModel$observeLoadSuccess$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }), null, new C2428643(action, null));
    }

    public final boolean loadLatest(boolean z, int i) {
        return getPaging().p(z, i);
    }

    public final boolean loadMore(boolean z, int i) {
        return getPaging().t(z, i);
    }

    public static /* synthetic */ boolean refresh$default(EzListViewModel ezListViewModel, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = true;
            }
            return ezListViewModel.refresh(z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refresh");
    }

    public static /* synthetic */ boolean loadLatest$default(EzListViewModel ezListViewModel, boolean z, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                z = true;
            }
            if ((i2 & 2) != 0) {
                i = 1;
            }
            return ezListViewModel.loadLatest(z, i);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadLatest");
    }

    public static /* synthetic */ boolean loadMore$default(EzListViewModel ezListViewModel, boolean z, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                z = true;
            }
            if ((i2 & 2) != 0) {
                i = 1;
            }
            return ezListViewModel.loadMore(z, i);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMore");
    }
}
