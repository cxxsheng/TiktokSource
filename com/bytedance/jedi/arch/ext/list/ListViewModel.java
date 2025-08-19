package com.bytedance.jedi.arch.ext.list;

import X.C0DZ7;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.NestedState;
import com.bytedance.jedi.arch.ext.list.IListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS112S0101000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.ALambdaS61S0201000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes53.dex */
public abstract class ListViewModel<T, P extends Payload, S extends IListState<T, P>> extends JediViewModel<S> implements JediListPrefetcher.Fetcher {
    public final Function1<S, Observable<Pair<List<T>, P>>> actualLoadMore;
    public final Function2<List<? extends T>, List<? extends T>, List<T>> refreshStrategy = AFLambdaS420S0000000_7.get$arr$(33);
    public final Function2<List<? extends T>, List<? extends T>, List<T>> loadMoreStrategy = AFLambdaS420S0000000_7.get$arr$(32);
    public final Lazy<C0DZ7> prefetcher = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((ListViewModel) this, 1056));

    public abstract Function1<S, Observable<Pair<List<T>, P>>> getActualRefresh();

    public Function1<S, Observable<Pair<List<T>, P>>> getActualLoadMore() {
        return this.actualLoadMore;
    }

    public Function2<List<? extends T>, List<? extends T>, List<T>> getLoadMoreStrategy() {
        return this.loadMoreStrategy;
    }

    public Function2<List<? extends T>, List<? extends T>, List<T>> getRefreshStrategy() {
        return this.refreshStrategy;
    }

    public final void loadMore() {
        Function1<S, Observable<Pair<List<T>, P>>> actualLoadMore = getActualLoadMore();
        if (actualLoadMore != null) {
            manualLoadMore(getLoadMoreStrategy(), actualLoadMore);
        }
    }

    public final void refresh() {
        manualRefresh(getRefreshStrategy(), getActualRefresh());
    }

    private final void updateListInternal(Function1<? super List<? extends T>, ? extends List<? extends T>> function1) {
        setState(new ALambdaS480S0200000_7(function1, this, 185));
    }

    public final void modifyAll(Function2<? super Integer, ? super T, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        setState(new ALambdaS480S0200000_7(this, mapper, 180));
    }

    public final void modifyMultiple(List<? extends Pair<Integer, ? extends T>> pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        setState(new ALambdaS480S0200000_7(this, pairs, 181));
    }

    public final void remove(int i) {
        setState(new ALambdaS112S0101000_7(this, i, 15));
    }

    public final void removeAll(Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        setState(new ALambdaS480S0200000_7(this, predicate, 182));
    }

    public final void removeFirst(Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        withState(new ALambdaS480S0200000_7(predicate, this, 183));
    }

    @Override // com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher.Fetcher
    public final void tryPrefetch(int i) {
        this.prefetcher.getValue().tryPrefetch(i);
    }

    public final void updateList(Function1<? super List<? extends T>, ? extends List<? extends T>> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        setState(new ALambdaS480S0200000_7(reducer, this, 185));
    }

    public final void updateList(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        setState(new ALambdaS480S0200000_7(this, list, 184));
    }

    public final void insert(int i, T t2) {
        setState(new ALambdaS61S0201000_7(this, i, t2, 7));
    }

    public final void insertMultiple(int i, List<? extends T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        setState(new ALambdaS61S0201000_7((ListViewModel) this, i, (List) data, 8));
    }

    public final void modify(int i, Function1<? super T, ? extends T> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        setState(new ALambdaS61S0201000_7((ListViewModel) this, i, (Function1) reducer, 10));
    }

    public final void modifyFirst(Function1<? super T, Boolean> predicate, T t2) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        withState(new ALambdaS230S0300000_7(predicate, (Function1<? super ListViewModel<T, P, S>, Boolean>) t2, this, (ListViewModel<ListViewModel<T, P, S>, P, S>) 43));
    }

    public final void removeMultiple(final int i, final int i2) {
        setState(new Function1<S, S>() { // from class: com.bytedance.jedi.arch.ext.list.ListViewModel$removeMultiple$$inlined$updateListInternal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                IListState setState = (IListState) obj;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                List list = setState.getSubstate().getList();
                int i3 = 1;
                if (i2 > 0 && i >= 0) {
                    list.size();
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                if (1 <= i2) {
                    while (i < mutableList.size()) {
                        mutableList.remove(i);
                        if (i3 == i2) {
                            break;
                        }
                        i3++;
                    }
                }
                ListState substate = setState.getSubstate();
                Object objNewSubstate = setState.newSubstate(substate.copy(substate.payload, mutableList, substate.refresh, substate.loadMore, this.this$0.createEmpty(setState.getSubstate(), mutableList)));
                Intrinsics.checkNotNull(objNewSubstate, "null cannot be cast to non-null type S of com.bytedance.jedi.arch.ext.list.ListViewModel");
                return (IListState) objNewSubstate;
            }
        });
    }

    public final DistinctBoolean createEmpty(ListState<T, P> listState, List<? extends T> list) {
        boolean zIsEmpty = list.isEmpty();
        if (zIsEmpty == listState.isEmpty().getValue()) {
            return listState.isEmpty();
        }
        return new DistinctBoolean(zIsEmpty);
    }

    public final void manualLoadMore(Function2<? super List<? extends T>, ? super List<? extends T>, ? extends List<? extends T>> loadMoreStrategy, Function1<? super S, ? extends Observable<Pair<List<T>, P>>> loadMoreCall) {
        Intrinsics.checkNotNullParameter(loadMoreStrategy, "loadMoreStrategy");
        Intrinsics.checkNotNullParameter(loadMoreCall, "loadMoreCall");
        withState(new ALambdaS230S0300000_7(this, loadMoreCall, loadMoreStrategy, 41));
    }

    public final void manualRefresh(Function2<? super List<? extends T>, ? super List<? extends T>, ? extends List<? extends T>> refreshStrategy, Function1<? super S, ? extends Observable<Pair<List<T>, P>>> refreshCall) {
        Intrinsics.checkNotNullParameter(refreshStrategy, "refreshStrategy");
        Intrinsics.checkNotNullParameter(refreshCall, "refreshCall");
        withState(new ALambdaS230S0300000_7(this, refreshCall, refreshStrategy, 42));
    }

    public final void modify(int i, T t2) {
        setState(new ALambdaS61S0201000_7(this, i, t2, 9));
    }

    public final void modifyFirst(Function1<? super T, Boolean> predicate, Function1<? super T, ? extends T> reducer) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        withState(new ALambdaS230S0300000_7((Function1) predicate, (Function1) reducer, (ListViewModel) this, 44));
    }

    public final void doOnLoadNextResult(int i, Throwable th) {
        Lazy<C0DZ7> lazy = this.prefetcher;
        if (lazy.isInitialized()) {
            C0DZ7 value = lazy.getValue();
            if (value.b) {
                value.a = false;
                if (th == null && i != 0) {
                    int i2 = value.c - i;
                    value.c = i2;
                    if (i2 > 0) {
                        value.a = true;
                        value.LIZ();
                    }
                }
            }
        }
    }

    public final <RECEIVER extends IReceiver> void listSubscribe(ISubscriber<? extends RECEIVER> subscriber, DiffableAdapter<T> diffableAdapter, ListListener<T, RECEIVER> listListener, ListListener<T, RECEIVER> listListener2, Function2<? super RECEIVER, ? super Boolean, Unit> function2, Function2<? super RECEIVER, ? super Boolean, Unit> function22, Function1<? super RECEIVER, Unit> function1, Function2<? super RECEIVER, ? super P, Unit> function23) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.jedi.arch.ext.list.ListViewModel<T of com.bytedance.jedi.arch.ext.list.ListViewModel, P of com.bytedance.jedi.arch.ext.list.ListViewModel, com.bytedance.jedi.arch.ext.list.IListState<T of com.bytedance.jedi.arch.ext.list.ListViewModel, P of com.bytedance.jedi.arch.ext.list.ListViewModel>>");
        if (function23 != null) {
            ISubscriber.DefaultImpls.selectSubscribe$default(subscriber, this, new PropertyReference1Impl() { // from class: com.bytedance.jedi.arch.ext.list.ListViewModelKt$doListSubscribe$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ListState) ((NestedState) obj).getSubstate()).getPayload();
                }
            }, null, new ALambdaS944S0100000_7(function23, 138), 2, null);
        }
        if (function2 != null) {
            ISubscriber.DefaultImpls.selectSubscribe$default(subscriber, this, new PropertyReference1Impl() { // from class: com.bytedance.jedi.arch.ext.list.ListViewModelKt$doListSubscribe$2$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ListState) ((NestedState) obj).getSubstate()).getHasMore();
                }
            }, null, new ALambdaS944S0100000_7(function2, 139), 2, null);
        }
        if (function22 != null) {
            ISubscriber.DefaultImpls.selectSubscribe$default(subscriber, this, new PropertyReference1Impl() { // from class: com.bytedance.jedi.arch.ext.list.ListViewModelKt$doListSubscribe$3$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ListState) ((NestedState) obj).getSubstate()).isEmpty();
                }
            }, null, new ALambdaS944S0100000_7(function22, 140), 2, null);
        }
        if (listListener != null) {
            ISubscriber.DefaultImpls.asyncSubscribe$default(subscriber, this, new PropertyReference1Impl() { // from class: com.bytedance.jedi.arch.ext.list.ListViewModelKt$doListSubscribe$4$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ListState) ((NestedState) obj).getSubstate()).getRefresh();
                }
            }, null, new ALambdaS944S0100000_7(listListener, (ListListener<Object, Object>) 141), new ALambdaS891S0100000_7(listListener, (ListListener<Object, Object>) 501), new ALambdaS944S0100000_7(listListener, (ListListener<Object, Object>) 142), 2, null);
        }
        if (listListener2 != null) {
            ISubscriber.DefaultImpls.asyncSubscribe$default(subscriber, this, new PropertyReference1Impl() { // from class: com.bytedance.jedi.arch.ext.list.ListViewModelKt$doListSubscribe$5$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ListState) ((NestedState) obj).getSubstate()).getLoadMore();
                }
            }, null, new ALambdaS944S0100000_7(listListener2, (ListListener<Object, Object>) 143), new ALambdaS891S0100000_7(listListener2, (ListListener<Object, Object>) 502), new ALambdaS944S0100000_7(listListener2, (ListListener<Object, Object>) 144), 2, null);
        }
        if (diffableAdapter != null) {
            ISubscriber.DefaultImpls.selectSubscribe$default(subscriber, this, new PropertyReference1Impl() { // from class: com.bytedance.jedi.arch.ext.list.ListViewModelKt$doListSubscribe$6$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ListState) ((NestedState) obj).getSubstate()).getList();
                }
            }, null, new ALambdaS583S0200000_7(diffableAdapter, function1, 23), 2, null);
        }
    }
}
