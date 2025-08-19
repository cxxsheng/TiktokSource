package com.ss.android.ugc.aweme.following.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowingListFilter {

    @SerializedName("display")
    public final boolean display;

    @SerializedName("filter_type")
    public final int filterType;

    @SerializedName("name")
    public final String name;

    @SerializedName("total")
    public final long total;

    public final FollowingListFilter copy(String str, int i, boolean z, long j) {
        return new FollowingListFilter(str, i, z, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowingListFilter)) {
            return false;
        }
        FollowingListFilter followingListFilter = (FollowingListFilter) obj;
        return Intrinsics.areEqual(this.name, followingListFilter.name) && this.filterType == followingListFilter.filterType && this.display == followingListFilter.display && this.total == followingListFilter.total;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.filterType) * 31;
        int i = this.display ? 1231 : 1237;
        long j = this.total;
        return ((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowingListFilter(name=");
        sb.append(this.name);
        sb.append(", filterType=");
        sb.append(this.filterType);
        sb.append(", display=");
        sb.append(this.display);
        sb.append(", total=");
        sb.append(this.total);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getDisplay() {
        return this.display;
    }

    public final int getFilterType() {
        return this.filterType;
    }

    public final String getName() {
        return this.name;
    }

    public final long getTotal() {
        return this.total;
    }

    public FollowingListFilter() {
        this("", FollowingListFilterType.Default.getId(), true, 0L);
    }

    public FollowingListFilter(String str, int i, boolean z, long j) {
        this.name = str;
        this.filterType = i;
        this.display = z;
        this.total = j;
    }
}
