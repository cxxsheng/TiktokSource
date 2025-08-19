package com.bytedance.jedi.arch.ext.list;

import X.C0DWN;
import X.C0DWO;
import X.C0DWP;
import X.C0DZ6;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.jedi.arch.ext.list.differ.FetcherDelegate;
import com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS112S0101000_7;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.ALambdaS61S0201000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

@Deprecated(message = "use ListViewModel instead")
/* loaded from: classes53.dex */
public final class ListMiddleware<S extends State, T, P extends Payload> extends Middleware<S, ListState<T, P>> implements JediListPrefetcher.Fetcher {
    public final Function1<S, Observable<Pair<List<T>, P>>> a;
    public final Function1<S, Observable<Pair<List<T>, P>>> b;
    public final Function2<List<? extends T>, List<? extends T>, List<T>> c;
    public final Function2<List<? extends T>, List<? extends T>, List<T>> d;
    public final Lazy<C0DZ6> e;

    public final void loadMore() {
        final Function1<S, Observable<Pair<List<T>, P>>> function1 = this.b;
        if (function1 != null) {
            final Function2<List<? extends T>, List<? extends T>, List<T>> function2 = this.d;
            withState(new Function2<State, ListState<Object, Payload>, Unit>(this) { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$doLoadMore$1
                public final /* synthetic */ ListMiddleware<State, Object, Payload> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(State state, ListState<Object, Payload> listState) {
                    State state2 = state;
                    ListState<Object, Payload> substate = listState;
                    Intrinsics.checkNotNullParameter(state2, "state");
                    Intrinsics.checkNotNullParameter(substate, "substate");
                    if (substate.getHasMore().getValue() && !(substate.getLoadMore() instanceof C0DWO)) {
                        ListMiddleware<State, Object, Payload> listMiddleware = this.this$0;
                        Observable<Pair<List<Object>, Payload>> observableInvoke = function1.invoke(state2);
                        final ListMiddleware<State, Object, Payload> listMiddleware2 = this.this$0;
                        final Function2<List<Object>, List<Object>, List<Object>> function22 = function2;
                        listMiddleware.execute(observableInvoke, new Function2<ListState<Object, Payload>, Async<? extends Pair<? extends List<Object>, Payload>>, ListState<Object, Payload>>() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$doLoadMore$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:17:0x0072 A[PHI: r11 r14
                              0x0072: PHI (r11v4 java.util.List<? extends java.lang.Object>) = (r11v3 java.util.List<? extends java.lang.Object>), (r11v5 java.util.List<? extends java.lang.Object>) binds: [B:14:0x0061, B:16:0x0070] A[DONT_GENERATE, DONT_INLINE]
                              0x0072: PHI (r14v3 com.bytedance.jedi.arch.ext.list.DistinctBoolean) = (r14v2 com.bytedance.jedi.arch.ext.list.DistinctBoolean), (r14v4 com.bytedance.jedi.arch.ext.list.DistinctBoolean) binds: [B:14:0x0061, B:16:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
                            @Override // kotlin.jvm.functions.Function2
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public /* bridge */ /* synthetic */ com.bytedance.jedi.arch.ext.list.ListState<java.lang.Object, com.bytedance.jedi.arch.ext.list.Payload> invoke(com.bytedance.jedi.arch.ext.list.ListState<java.lang.Object, com.bytedance.jedi.arch.ext.list.Payload> r16, com.bytedance.jedi.arch.Async<? extends kotlin.Pair<? extends java.util.List<java.lang.Object>, com.bytedance.jedi.arch.ext.list.Payload>> r17) {
                                /*
                                    r15 = this;
                                    r2 = r17
                                    r9 = r16
                                    com.bytedance.jedi.arch.ext.list.ListState r9 = (com.bytedance.jedi.arch.ext.list.ListState) r9
                                    com.bytedance.jedi.arch.Async r2 = (com.bytedance.jedi.arch.Async) r2
                                    java.lang.String r0 = "$this$execute"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                                    java.lang.String r0 = "loadMore"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                                    java.lang.Object r0 = r2.invoke()
                                    kotlin.Pair r0 = (kotlin.Pair) r0
                                    r3 = 0
                                    r4 = r15
                                    if (r0 == 0) goto L84
                                    com.bytedance.jedi.arch.ext.list.ListMiddleware<com.bytedance.jedi.arch.State, java.lang.Object, com.bytedance.jedi.arch.ext.list.Payload> r7 = r2
                                    kotlin.jvm.functions.Function2<java.util.List<java.lang.Object>, java.util.List<java.lang.Object>, java.util.List<java.lang.Object>> r8 = r3
                                    java.lang.Object r5 = r0.getFirst()
                                    java.util.List r5 = (java.util.List) r5
                                    java.lang.Object r10 = r0.getSecond()
                                    com.bytedance.jedi.arch.ext.list.Payload r10 = (com.bytedance.jedi.arch.ext.list.Payload) r10
                                    int r6 = r5.size()
                                    kotlin.Lazy<X.0DZ6> r1 = r7.e
                                    boolean r0 = r1.isInitialized()
                                    if (r0 == 0) goto L53
                                    java.lang.Object r1 = r1.getValue()
                                    com.bytedance.jedi.arch.ext.list.differ.FetcherDelegate r1 = (com.bytedance.jedi.arch.ext.list.differ.FetcherDelegate) r1
                                    boolean r0 = r1.b
                                    if (r0 == 0) goto L53
                                    r1.a = r3
                                    if (r6 == 0) goto L53
                                    int r0 = r1.c
                                    int r0 = r0 - r6
                                    r1.c = r0
                                    if (r0 <= 0) goto L53
                                    r0 = 1
                                    r1.a = r0
                                    r1.LIZ()
                                L53:
                                    java.util.List r0 = r9.getList()
                                    java.lang.Object r11 = r8.invoke(r0, r5)
                                    java.util.List r11 = (java.util.List) r11
                                    com.bytedance.jedi.arch.ext.list.DistinctBoolean r14 = r7.LIZ(r9, r11)
                                    if (r10 == 0) goto L72
                                    X.0DWP r13 = new X.0DWP
                                    r13.<init>(r5)
                                    r11 = r11
                                    com.bytedance.jedi.arch.Async<java.util.List<T>> r12 = r9.refresh
                                    r14 = r14
                                    com.bytedance.jedi.arch.ext.list.ListState r0 = r9.copy(r10, r11, r12, r13, r14)
                                    if (r0 != 0) goto L82
                                L72:
                                    X.0DWP r1 = new X.0DWP
                                    r1.<init>(r5)
                                    P extends com.bytedance.jedi.arch.ext.list.Payload r10 = r9.payload
                                    com.bytedance.jedi.arch.Async<java.util.List<T>> r0 = r9.refresh
                                    r9 = r9
                                    r12 = r0
                                    r13 = r1
                                    com.bytedance.jedi.arch.ext.list.ListState r0 = r9.copy(r10, r11, r12, r13, r14)
                                L82:
                                    if (r0 != 0) goto Lb3
                                L84:
                                    com.bytedance.jedi.arch.ext.list.ListMiddleware<com.bytedance.jedi.arch.State, java.lang.Object, com.bytedance.jedi.arch.ext.list.Payload> r1 = r2
                                    boolean r0 = r2 instanceof X.C0DWN
                                    if (r0 == 0) goto Lb4
                                    X.0DWN r2 = (X.C0DWN) r2
                                    kotlin.Lazy<X.0DZ6> r1 = r1.e
                                    boolean r0 = r1.isInitialized()
                                    if (r0 == 0) goto La0
                                    java.lang.Object r1 = r1.getValue()
                                    com.bytedance.jedi.arch.ext.list.differ.FetcherDelegate r1 = (com.bytedance.jedi.arch.ext.list.differ.FetcherDelegate) r1
                                    boolean r0 = r1.b
                                    if (r0 == 0) goto La0
                                    r1.a = r3
                                La0:
                                    X.0DWN r13 = new X.0DWN
                                    java.lang.Throwable r0 = r2.LIZ
                                    r13.<init>(r0)
                                    P extends com.bytedance.jedi.arch.ext.list.Payload r10 = r9.payload
                                    java.util.List<T> r11 = r9.list
                                    com.bytedance.jedi.arch.Async<java.util.List<T>> r12 = r9.refresh
                                    com.bytedance.jedi.arch.ext.list.DistinctBoolean r14 = r9.isEmpty
                                    com.bytedance.jedi.arch.ext.list.ListState r0 = r9.copy(r10, r11, r12, r13, r14)
                                Lb3:
                                    return r0
                                Lb4:
                                    X.0DWO r13 = new X.0DWO
                                    r13.<init>()
                                    P extends com.bytedance.jedi.arch.ext.list.Payload r10 = r9.payload
                                    java.util.List<T> r11 = r9.list
                                    com.bytedance.jedi.arch.Async<java.util.List<T>> r12 = r9.refresh
                                    com.bytedance.jedi.arch.ext.list.DistinctBoolean r14 = r9.isEmpty
                                    com.bytedance.jedi.arch.ext.list.ListState r0 = r9.copy(r10, r11, r12, r13, r14)
                                    return r0
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.jedi.arch.ext.list.ListMiddleware$doLoadMore$1.AnonymousClass1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void refresh() {
        final Function2<List<? extends T>, List<? extends T>, List<T>> function2 = this.c;
        final Function1<S, Observable<Pair<List<T>, P>>> function1 = this.a;
        withState(new Function2<State, ListState<Object, Payload>, Unit>(this) { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$doRefresh$1
            public final /* synthetic */ ListMiddleware<State, Object, Payload> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(State state, ListState<Object, Payload> listState) {
                State state2 = state;
                ListState<Object, Payload> substate = listState;
                Intrinsics.checkNotNullParameter(state2, "state");
                Intrinsics.checkNotNullParameter(substate, "substate");
                if (!(substate.getRefresh() instanceof C0DWO)) {
                    ListMiddleware<State, Object, Payload> listMiddleware = this.this$0;
                    Observable<Pair<List<Object>, Payload>> observableInvoke = function1.invoke(state2);
                    final Function2<List<Object>, List<Object>, List<Object>> function22 = function2;
                    final ListMiddleware<State, Object, Payload> listMiddleware2 = this.this$0;
                    listMiddleware.execute(observableInvoke, new Function2<ListState<Object, Payload>, Async<? extends Pair<? extends List<Object>, Payload>>, ListState<Object, Payload>>() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$doRefresh$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ ListState<Object, Payload> invoke(ListState<Object, Payload> listState2, Async<? extends Pair<? extends List<Object>, Payload>> async) {
                            ListState<Object, Payload> listStateCopy;
                            ListState<Object, Payload> execute = listState2;
                            Async<? extends Pair<? extends List<Object>, Payload>> refresh = async;
                            Intrinsics.checkNotNullParameter(execute, "$this$execute");
                            Intrinsics.checkNotNullParameter(refresh, "refresh");
                            Pair<? extends List<Object>, Payload> pairInvoke = refresh.invoke();
                            if (pairInvoke != null) {
                                Function2<List<Object>, List<Object>, List<Object>> function23 = function22;
                                ListMiddleware<State, Object, Payload> listMiddleware3 = listMiddleware2;
                                List<Object> first = pairInvoke.getFirst();
                                Payload second = pairInvoke.getSecond();
                                List<? extends Object> list = (List) function23.invoke(execute.getList(), first);
                                DistinctBoolean distinctBooleanLIZ = listMiddleware3.LIZ(execute, list);
                                if (second == null || (listStateCopy = execute.copy(second, (list = list), new C0DWP(first), execute.loadMore, (distinctBooleanLIZ = distinctBooleanLIZ))) == null) {
                                    C0DWP c0dwp = new C0DWP(first);
                                    P p = execute.payload;
                                    Async<List<Object>> async2 = execute.loadMore;
                                    execute = execute;
                                    listStateCopy = execute.copy(p, list, c0dwp, async2, distinctBooleanLIZ);
                                }
                                if (listStateCopy != null) {
                                    return listStateCopy;
                                }
                            }
                            if (refresh instanceof C0DWN) {
                                return execute.copy(execute.payload, execute.list, new C0DWN(((C0DWN) refresh).LIZ), execute.loadMore, execute.isEmpty);
                            }
                            return execute.copy(execute.payload, execute.list, new C0DWO(), execute.loadMore, execute.isEmpty);
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LIZLLL(int i) {
        withSubstate(new ALambdaS112S0101000_7(i, (int) this, 14));
    }

    @Override // com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher.Fetcher
    public final void tryPrefetch(int i) {
        this.e.getValue().tryPrefetch(i);
    }

    public static void LJFF(ListMiddleware listMiddleware, Function1 function1) {
        listMiddleware.getClass();
        listMiddleware.selectSubscribe(new PropertyReference1Impl() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$subscribe$7$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ListState) obj).getHasMore();
            }
        }, new ALambdaS891S0100000_7(function1, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 499));
    }

    public final void LIZIZ(int i, List<? extends T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        withSubstate(new ALambdaS61S0201000_7(i, (int) data, (ListMiddleware) this, 5));
    }

    @Deprecated(message = "call modify with reducer")
    public final void LIZJ(int i, T t2) {
        withSubstate(new ALambdaS61S0201000_7(i, (int) t2, this, (ListMiddleware<S, ListMiddleware<S, T, P>, P>) 6));
    }

    public final DistinctBoolean LIZ(ListState<T, P> listState, List<? extends T> list) {
        boolean zIsEmpty = list.isEmpty();
        if (zIsEmpty == listState.isEmpty().getValue()) {
            return listState.isEmpty();
        }
        return new DistinctBoolean(zIsEmpty);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ListMiddleware(Function1<? super S, ? extends Observable<Pair<List<T>, P>>> actualRefresh, Function1<? super S, ? extends Observable<Pair<List<T>, P>>> function1, Function2<? super List<? extends T>, ? super List<? extends T>, ? extends List<? extends T>> refreshStrategy, Function2<? super List<? extends T>, ? super List<? extends T>, ? extends List<? extends T>> loadMoreStrategy) {
        Intrinsics.checkNotNullParameter(actualRefresh, "actualRefresh");
        Intrinsics.checkNotNullParameter(refreshStrategy, "refreshStrategy");
        Intrinsics.checkNotNullParameter(loadMoreStrategy, "loadMoreStrategy");
        this.a = actualRefresh;
        this.b = function1;
        this.c = refreshStrategy;
        this.d = loadMoreStrategy;
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<C0DZ6>(this) { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$prefetcher$1
            public final /* synthetic */ ListMiddleware<S, T, P> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0DZ6] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C0DZ6 invoke() {
                final ListMiddleware<S, T, P> listMiddleware = this.this$0;
                return new FetcherDelegate() { // from class: X.0DZ6
                    @Override // com.bytedance.jedi.arch.ext.list.differ.FetcherDelegate
                    public final void LIZ() {
                        listMiddleware.loadMore();
                    }

                    @Override // com.bytedance.jedi.arch.ext.list.differ.FetcherDelegate
                    public final void LIZIZ(final FetcherDelegate.AnonymousClass1 itemCountSupplier) {
                        Intrinsics.checkNotNullParameter(itemCountSupplier, "itemCountSupplier");
                        listMiddleware.withSubstate(new Function1<ListState<Object, Payload>, Unit>() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$prefetcher$1$1$actualPrefetch$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(ListState<Object, Payload> listState) {
                                ListState<Object, Payload> it = listState;
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (it.getHasMore().getValue()) {
                                    itemCountSupplier.invoke(Integer.valueOf(it.getList().size()));
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                };
            }
        });
    }

    public ListMiddleware(int i, Function1 function1, Function1 function12, AFLambdaS420S0000000_7 aFLambdaS420S0000000_7) {
        this(function1, (i & 2) != 0 ? null : function12, (i & 4) != 0 ? AFLambdaS420S0000000_7.get$arr$(33) : null, (i & 8) != 0 ? AFLambdaS420S0000000_7.get$arr$(32) : aFLambdaS420S0000000_7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <RECEIVER extends IReceiver> void subscribe(ISubscriber<? extends RECEIVER> subscriber, DiffableAdapter<T> diffableAdapter, boolean z, boolean z2, final ListListener<T, RECEIVER> listListener, final ListListener<T, RECEIVER> listListener2, final Function2<? super RECEIVER, ? super Boolean, Unit> function2, Function2<? super RECEIVER, ? super Boolean, Unit> function22, Function1<? super RECEIVER, Unit> function1, Function2<? super RECEIVER, ? super P, Unit> function23) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        if (function23 != null) {
            selectSubscribe(subscriber, new PropertyReference1Impl() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$subscribe$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ListState) obj).getPayload();
                }
            }, z2, z, new ALambdaS944S0100000_7(function23, 136));
        }
        if (function2 != null) {
            selectSubscribe((ISubscriber) subscriber, (KProperty1) ListMiddleware$subscribe$2$1.INSTANCE, z2, z, (Function2) new Function2<RECEIVER, DistinctBoolean, Unit>() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$subscribe$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object obj, DistinctBoolean distinctBoolean) {
                    IReceiver selectSubscribe = (IReceiver) obj;
                    DistinctBoolean it = distinctBoolean;
                    Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
                    Intrinsics.checkNotNullParameter(it, "it");
                    function2.invoke(selectSubscribe, Boolean.valueOf(it.getValue()));
                    return Unit.INSTANCE;
                }
            });
        }
        if (function22 != null) {
            selectSubscribe(subscriber, new PropertyReference1Impl() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$subscribe$3$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ListState) obj).isEmpty();
                }
            }, z2, z, new ALambdaS944S0100000_7(function22, 137));
        }
        if (listListener != null) {
            asyncSubscribe(subscriber, ListMiddleware$subscribe$4$1.INSTANCE, z2, z, new Function2<RECEIVER, Throwable, Unit>() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$subscribe$4$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object obj, Throwable th) {
                    IReceiver asyncSubscribe = (IReceiver) obj;
                    Throwable it = th;
                    Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
                    Intrinsics.checkNotNullParameter(it, "it");
                    listListener.getOnError().invoke(asyncSubscribe, it);
                    return Unit.INSTANCE;
                }
            }, new Function1<RECEIVER, Unit>() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$subscribe$4$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                    IReceiver asyncSubscribe = (IReceiver) obj;
                    Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
                    listListener.getOnLoading().invoke(asyncSubscribe);
                    return Unit.INSTANCE;
                }
            }, new Function2<RECEIVER, List<? extends T>, Unit>() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$subscribe$4$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object obj, Object obj2) {
                    IReceiver asyncSubscribe = (IReceiver) obj;
                    List<? extends T> it = (List) obj2;
                    Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
                    Intrinsics.checkNotNullParameter(it, "it");
                    listListener.getOnSuccess().invoke(asyncSubscribe, it);
                    return Unit.INSTANCE;
                }
            });
        }
        if (listListener2 != null) {
            asyncSubscribe(subscriber, ListMiddleware$subscribe$5$1.INSTANCE, z2, z, new Function2<RECEIVER, Throwable, Unit>() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$subscribe$5$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object obj, Throwable th) {
                    IReceiver asyncSubscribe = (IReceiver) obj;
                    Throwable it = th;
                    Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
                    Intrinsics.checkNotNullParameter(it, "it");
                    listListener2.getOnError().invoke(asyncSubscribe, it);
                    return Unit.INSTANCE;
                }
            }, new Function1<RECEIVER, Unit>() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$subscribe$5$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                    IReceiver asyncSubscribe = (IReceiver) obj;
                    Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
                    listListener2.getOnLoading().invoke(asyncSubscribe);
                    return Unit.INSTANCE;
                }
            }, new Function2<RECEIVER, List<? extends T>, Unit>() { // from class: com.bytedance.jedi.arch.ext.list.ListMiddleware$subscribe$5$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object obj, Object obj2) {
                    IReceiver asyncSubscribe = (IReceiver) obj;
                    List<? extends T> it = (List) obj2;
                    Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
                    Intrinsics.checkNotNullParameter(it, "it");
                    listListener2.getOnSuccess().invoke(asyncSubscribe, it);
                    return Unit.INSTANCE;
                }
            });
        }
        if (diffableAdapter != null) {
            selectSubscribe(subscriber, ListMiddleware$subscribe$6$1.INSTANCE, z2, z, new ALambdaS583S0200000_7(diffableAdapter, function1, 20));
        }
    }
}
