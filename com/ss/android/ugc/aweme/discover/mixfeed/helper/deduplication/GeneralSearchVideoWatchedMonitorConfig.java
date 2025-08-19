package com.ss.android.ugc.aweme.discover.mixfeed.helper.deduplication;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes15.dex */
public final class GeneralSearchVideoWatchedMonitorConfig implements Serializable {

    @SerializedName("watched_monitor_duration")
    public long watchedMonitorDuration = 5;

    @SerializedName("removed_dynamic_card_type_list")
    public List<String> removedDynamicCardTypeList = CollectionsKt__CollectionsJVMKt.listOf(UGCMonitor.TYPE_VIDEO);

    public final List<String> getRemovedDynamicCardTypeList() {
        return this.removedDynamicCardTypeList;
    }

    public final long getWatchedMonitorDuration() {
        return this.watchedMonitorDuration;
    }

    public final void setRemovedDynamicCardTypeList(List<String> list) {
        this.removedDynamicCardTypeList = list;
    }

    public final void setWatchedMonitorDuration(long j) {
        this.watchedMonitorDuration = j;
    }
}
