package com.ss.android.ugc.aweme.discover.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DiscoverListData implements Serializable {
    public int cursor;
    public boolean hasMore;
    public boolean isCache;
    public List<DiscoverItemData> itemList;

    public final Object[] LIZ() {
        return new Object[]{this.itemList, Integer.valueOf(this.cursor), Boolean.valueOf(this.hasMore), Boolean.valueOf(this.isCache)};
    }

    public final DiscoverListData copy(List<DiscoverItemData> itemList, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        return new DiscoverListData(itemList, i, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DiscoverListData) {
            return CheckNpe.checkEqual(((DiscoverListData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DiscoverListData:%s,%s,%s,%s", LIZ());
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<DiscoverItemData> getItemList() {
        return this.itemList;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final void setCache(boolean z) {
        this.isCache = z;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setItemList(List<DiscoverItemData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.itemList = list;
    }

    public DiscoverListData(List<DiscoverItemData> itemList, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.itemList = itemList;
        this.cursor = i;
        this.hasMore = z;
        this.isCache = z2;
    }
}
