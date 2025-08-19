package com.ss.android.ugc.aweme.favorites.model;

import X.C05PK;
import X.C0DWW;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiCollectListState implements State {
    public final ListState<C05PK, Payload> listState;

    private Object[] getObjects() {
        return new Object[]{this.listState};
    }

    public final PoiCollectListState copy(ListState<C05PK, Payload> listState) {
        Intrinsics.checkNotNullParameter(listState, "listState");
        return new PoiCollectListState(listState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiCollectListState) {
            return CheckNpe.checkEqual(((PoiCollectListState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiCollectListState:%s", getObjects());
    }

    public final ListState<C05PK, Payload> getListState() {
        return this.listState;
    }

    public PoiCollectListState() {
        this(new ListState(new Payload(true, 0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    public PoiCollectListState(ListState<C05PK, Payload> listState) {
        Intrinsics.checkNotNullParameter(listState, "listState");
        this.listState = listState;
    }
}
