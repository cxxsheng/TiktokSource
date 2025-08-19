package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.monitor;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SequenceStatisticConfig {

    @SerializedName("path_sample_ratio")
    public HashMap<String, Float> pathSampleRatio;

    @SerializedName("report_filter")
    public HashMap<String, List<String>> reportFilter;

    @SerializedName("report_timestamp_path")
    public List<String> reportTimestampPath;

    public final SequenceStatisticConfig copy(HashMap<String, Float> map, HashMap<String, List<String>> map2, List<String> list) {
        return new SequenceStatisticConfig(map, map2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SequenceStatisticConfig)) {
            return false;
        }
        SequenceStatisticConfig sequenceStatisticConfig = (SequenceStatisticConfig) obj;
        return Intrinsics.areEqual(this.pathSampleRatio, sequenceStatisticConfig.pathSampleRatio) && Intrinsics.areEqual(this.reportFilter, sequenceStatisticConfig.reportFilter) && Intrinsics.areEqual(this.reportTimestampPath, sequenceStatisticConfig.reportTimestampPath);
    }

    public int hashCode() {
        HashMap<String, Float> map = this.pathSampleRatio;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        HashMap<String, List<String>> map2 = this.reportFilter;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        List<String> list = this.reportTimestampPath;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SequenceStatisticConfig(pathSampleRatio=");
        sb.append(this.pathSampleRatio);
        sb.append(", reportFilter=");
        sb.append(this.reportFilter);
        sb.append(", reportTimestampPath=");
        sb.append(this.reportTimestampPath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, Float> getPathSampleRatio() {
        return this.pathSampleRatio;
    }

    public final HashMap<String, List<String>> getReportFilter() {
        return this.reportFilter;
    }

    public final List<String> getReportTimestampPath() {
        return this.reportTimestampPath;
    }

    public SequenceStatisticConfig() {
        this(null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public final void setPathSampleRatio(HashMap<String, Float> map) {
        this.pathSampleRatio = map;
    }

    public final void setReportFilter(HashMap<String, List<String>> map) {
        this.reportFilter = map;
    }

    public final void setReportTimestampPath(List<String> list) {
        this.reportTimestampPath = list;
    }

    public SequenceStatisticConfig(HashMap<String, Float> map, HashMap<String, List<String>> map2, List<String> list) {
        this.pathSampleRatio = map;
        this.reportFilter = map2;
        this.reportTimestampPath = list;
    }
}
