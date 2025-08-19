package com.bytedance.locallife.aweme.groupon.bizmodule.homepage.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class UpdateTabData {

    @SerializedName("refresh_countdown")
    public final long refreshCountdown;

    @SerializedName("refresh_tab_ids")
    public final List<Integer> refreshTabIds;

    public final UpdateTabData copy(long j, List<Integer> list) {
        return new UpdateTabData(j, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateTabData)) {
            return false;
        }
        UpdateTabData updateTabData = (UpdateTabData) obj;
        return this.refreshCountdown == updateTabData.refreshCountdown && Intrinsics.areEqual(this.refreshTabIds, updateTabData.refreshTabIds);
    }

    public int hashCode() {
        long j = this.refreshCountdown;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<Integer> list = this.refreshTabIds;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateTabData(refreshCountdown=");
        sb.append(this.refreshCountdown);
        sb.append(", refreshTabIds=");
        sb.append(this.refreshTabIds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getRefreshCountdown() {
        return this.refreshCountdown;
    }

    public final List<Integer> getRefreshTabIds() {
        return this.refreshTabIds;
    }

    public UpdateTabData() {
        this(-1L, null);
    }

    public UpdateTabData(long j, List<Integer> list) {
        this.refreshCountdown = j;
        this.refreshTabIds = list;
    }
}
