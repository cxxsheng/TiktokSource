package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GroupDataWrapper {

    @SerializedName("cache_datas")
    public List<DiamondPropsCacheData> cacheDatas;

    @SerializedName("group_id")
    public final String groupId;

    public final GroupDataWrapper copy(String str, List<DiamondPropsCacheData> list) {
        return new GroupDataWrapper(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupDataWrapper)) {
            return false;
        }
        GroupDataWrapper groupDataWrapper = (GroupDataWrapper) obj;
        return Intrinsics.areEqual(this.groupId, groupDataWrapper.groupId) && Intrinsics.areEqual(this.cacheDatas, groupDataWrapper.cacheDatas);
    }

    public int hashCode() {
        String str = this.groupId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<DiamondPropsCacheData> list = this.cacheDatas;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupDataWrapper(groupId=");
        sb.append(this.groupId);
        sb.append(", cacheDatas=");
        sb.append(this.cacheDatas);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<DiamondPropsCacheData> getCacheDatas() {
        return this.cacheDatas;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public GroupDataWrapper() {
        this("", null);
    }

    public final void setCacheDatas(List<DiamondPropsCacheData> list) {
        this.cacheDatas = list;
    }

    public GroupDataWrapper(String str, List<DiamondPropsCacheData> list) {
        this.groupId = str;
        this.cacheDatas = list;
    }
}
