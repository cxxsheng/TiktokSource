package com.bytedance.jedi.arch.ext.list;

import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ListState<T, P extends Payload> implements State {
    public final DistinctBoolean isEmpty;
    public final List<T> list;
    public final Async<List<T>> loadMore;
    public final P payload;
    public final Async<List<T>> refresh;

    private Object[] getObjects() {
        return new Object[]{this.payload, this.list, this.refresh, this.loadMore, this.isEmpty};
    }

    public final ListState<T, P> copy(P payload, List<? extends T> list, Async<? extends List<? extends T>> refresh, Async<? extends List<? extends T>> loadMore, DistinctBoolean isEmpty) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(loadMore, "loadMore");
        Intrinsics.checkNotNullParameter(isEmpty, "isEmpty");
        return new ListState<>(payload, list, refresh, loadMore, isEmpty);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ListState) {
            return CheckNpe.checkEqual(((ListState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ListState:%s,%s,%s,%s,%s", getObjects());
    }

    public final List<T> getList() {
        return this.list;
    }

    public final Async<List<T>> getLoadMore() {
        return this.loadMore;
    }

    public final P getPayload() {
        return this.payload;
    }

    public final Async<List<T>> getRefresh() {
        return this.refresh;
    }

    public final DistinctBoolean isEmpty() {
        return this.isEmpty;
    }

    public final DistinctBoolean getHasMore() {
        return this.payload.getHasMore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ListState(P payload, List<? extends T> list, Async<? extends List<? extends T>> refresh, Async<? extends List<? extends T>> loadMore, DistinctBoolean isEmpty) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(loadMore, "loadMore");
        Intrinsics.checkNotNullParameter(isEmpty, "isEmpty");
        this.payload = payload;
        this.list = list;
        this.refresh = refresh;
        this.loadMore = loadMore;
        this.isEmpty = isEmpty;
    }
}
