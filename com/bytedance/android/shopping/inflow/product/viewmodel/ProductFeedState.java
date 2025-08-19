package com.bytedance.android.shopping.inflow.product.viewmodel;

import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductFeedState implements State {
    public final boolean hasMore;
    public final List<FeedCard> inflowList;
    public final boolean loadingMore;

    private Object[] getObjects() {
        return new Object[]{this.inflowList, Boolean.valueOf(this.loadingMore), Boolean.valueOf(this.hasMore)};
    }

    public final ProductFeedState copy(List<FeedCard> inflowList, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(inflowList, "inflowList");
        return new ProductFeedState(inflowList, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProductFeedState) {
            return CheckNpe.checkEqual(((ProductFeedState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ProductFeedState:%s,%s,%s", getObjects());
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<FeedCard> getInflowList() {
        return this.inflowList;
    }

    public final boolean getLoadingMore() {
        return this.loadingMore;
    }

    public ProductFeedState() {
        this(CollectionsKt__CollectionsKt.emptyList(), false, true);
    }

    public ProductFeedState(List<FeedCard> inflowList, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(inflowList, "inflowList");
        this.inflowList = inflowList;
        this.loadingMore = z;
        this.hasMore = z2;
    }
}
