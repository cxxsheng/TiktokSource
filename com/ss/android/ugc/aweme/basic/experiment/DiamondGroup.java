package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DiamondGroup {

    @SerializedName("group_id")
    public final String groupId;

    @SerializedName("view_ids")
    public final List<String> viewId;

    public final DiamondGroup copy(String str, List<String> list) {
        return new DiamondGroup(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiamondGroup)) {
            return false;
        }
        DiamondGroup diamondGroup = (DiamondGroup) obj;
        return Intrinsics.areEqual(this.groupId, diamondGroup.groupId) && Intrinsics.areEqual(this.viewId, diamondGroup.viewId);
    }

    public int hashCode() {
        String str = this.groupId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.viewId;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiamondGroup(groupId=");
        sb.append(this.groupId);
        sb.append(", viewId=");
        sb.append(this.viewId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final List<String> getViewId() {
        return this.viewId;
    }

    public DiamondGroup() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public DiamondGroup(String str, List<String> list) {
        this.groupId = str;
        this.viewId = list;
    }
}
