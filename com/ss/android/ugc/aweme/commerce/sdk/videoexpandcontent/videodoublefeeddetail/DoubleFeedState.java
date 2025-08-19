package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class DoubleFeedState implements State {
    public final List<Object> doubleFeedCardList;
    public final boolean hasMore;
    public final boolean isLoadingMore;
    public final boolean showEmpty;
    public final boolean showError;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isLoadingMore), Boolean.valueOf(this.hasMore), Boolean.valueOf(this.showError), Boolean.valueOf(this.showEmpty), this.doubleFeedCardList};
    }

    public final DoubleFeedState copy(boolean z, boolean z2, boolean z3, boolean z4, List<Object> doubleFeedCardList) {
        Intrinsics.checkNotNullParameter(doubleFeedCardList, "doubleFeedCardList");
        return new DoubleFeedState(z, z2, z3, z4, doubleFeedCardList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DoubleFeedState) {
            return CheckNpe.checkEqual(((DoubleFeedState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DoubleFeedState:%s,%s,%s,%s,%s", getObjects());
    }

    public final List<Object> getDoubleFeedCardList() {
        return this.doubleFeedCardList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final boolean getShowEmpty() {
        return this.showEmpty;
    }

    public final boolean getShowError() {
        return this.showError;
    }

    public final boolean isLoadingMore() {
        return this.isLoadingMore;
    }

    public DoubleFeedState() {
        this(false, true, false, false, new ArrayList());
    }

    public DoubleFeedState(boolean z, boolean z2, boolean z3, boolean z4, List<Object> doubleFeedCardList) {
        Intrinsics.checkNotNullParameter(doubleFeedCardList, "doubleFeedCardList");
        this.isLoadingMore = z;
        this.hasMore = z2;
        this.showError = z3;
        this.showEmpty = z4;
        this.doubleFeedCardList = doubleFeedCardList;
    }
}
