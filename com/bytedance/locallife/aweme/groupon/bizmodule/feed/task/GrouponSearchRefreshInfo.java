package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task;

import X.C319970CZk;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GrouponSearchRefreshInfo {
    public static final C319970CZk Companion = new Object() { // from class: X.0CZk
    };

    @SerializedName("refresh_params")
    public Map<Object, ? extends Object> refreshParams;

    @SerializedName("refresh_search_type")
    public final String refreshType;

    public final GrouponSearchRefreshInfo copy(String str, Map<Object, ? extends Object> map) {
        return new GrouponSearchRefreshInfo(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrouponSearchRefreshInfo)) {
            return false;
        }
        GrouponSearchRefreshInfo grouponSearchRefreshInfo = (GrouponSearchRefreshInfo) obj;
        return Intrinsics.areEqual(this.refreshType, grouponSearchRefreshInfo.refreshType) && Intrinsics.areEqual(this.refreshParams, grouponSearchRefreshInfo.refreshParams);
    }

    public int hashCode() {
        String str = this.refreshType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<Object, ? extends Object> map = this.refreshParams;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponSearchRefreshInfo(refreshType=");
        sb.append(this.refreshType);
        sb.append(", refreshParams=");
        sb.append(this.refreshParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Object, Object> getRefreshParams() {
        return this.refreshParams;
    }

    public final String getRefreshType() {
        return this.refreshType;
    }

    public GrouponSearchRefreshInfo() {
        this(null, null);
    }

    public final void setRefreshParams(Map<Object, ? extends Object> map) {
        this.refreshParams = map;
    }

    public GrouponSearchRefreshInfo(String str, Map<Object, ? extends Object> map) {
        this.refreshType = str;
        this.refreshParams = map;
    }
}
