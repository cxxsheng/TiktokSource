package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes17.dex */
public final class PriorityInfo {

    @SerializedName(alternate = {"p"}, value = "priority_offset")
    public int priorityOffset;

    @SerializedName(alternate = {"ul"}, value = "urgency_info_list")
    public List<UrgencyInfo> urgencyInfoList;

    public final int getPriorityOffset() {
        return this.priorityOffset;
    }

    public final List<UrgencyInfo> getUrgencyInfoList() {
        return this.urgencyInfoList;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriorityInfo{urgencyInfoList=");
        sb.append(this.urgencyInfoList);
        sb.append(", priorityOffset=");
        sb.append(this.priorityOffset);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setPriorityOffset(int i) {
        this.priorityOffset = i;
    }

    public final void setUrgencyInfoList(List<UrgencyInfo> list) {
        this.urgencyInfoList = list;
    }
}
