package com.ss.android.ugc.aweme.commerce.sdk.collection;

import X.C0DWW;
import X.C20799716Kq;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GoodListState implements State {
    public final ListState<CollectionGood, C20799716Kq> listState;

    private Object[] getObjects() {
        return new Object[]{this.listState};
    }

    public final GoodListState copy(ListState<CollectionGood, C20799716Kq> listState) {
        Intrinsics.checkNotNullParameter(listState, "listState");
        return new GoodListState(listState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GoodListState) {
            return CheckNpe.checkEqual(((GoodListState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GoodListState:%s", getObjects());
    }

    public final ListState<CollectionGood, C20799716Kq> getListState() {
        return this.listState;
    }

    public GoodListState() {
        this(new ListState(new C20799716Kq(false, 0, 0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    public GoodListState(ListState<CollectionGood, C20799716Kq> listState) {
        Intrinsics.checkNotNullParameter(listState, "listState");
        this.listState = listState;
    }
}
