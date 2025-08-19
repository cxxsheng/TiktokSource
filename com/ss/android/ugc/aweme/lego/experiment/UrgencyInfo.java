package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes17.dex */
public final class UrgencyInfo {

    @SerializedName(alternate = {"l"}, value = "label")
    public String label;

    @SerializedName(alternate = {"pl"}, value = "priority_offset_list")
    public List<Integer> priorityOffsetList;

    public final String getLabel() {
        return this.label;
    }

    public final List<Integer> getPriorityOffsetList() {
        return this.priorityOffsetList;
    }

    public String toString() {
        String strJoinToString$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrgencyInfo{label=");
        sb.append(this.label);
        sb.append(", priorityOffsetList=[");
        List<Integer> list = this.priorityOffsetList;
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null)) == null) {
            strJoinToString$default = "";
        }
        sb.append(strJoinToString$default);
        sb.append("]}");
        return StringBuilderCache.release(sb);
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setPriorityOffsetList(List<Integer> list) {
        this.priorityOffsetList = list;
    }
}
