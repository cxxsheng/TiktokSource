package com.ss.android.ugc.aweme.social.camera.exp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecordTabConfig implements Serializable {

    @SerializedName("default_parent_landing_mode")
    public final String defaultParentLandingMode;

    @SerializedName("default_sub_landing_mode")
    public final String defaultSubLandingMode;

    @SerializedName("parent_mode_sorted_list")
    public final List<String> parentModeSortedList;

    @SerializedName("sub_mode_sorted_map")
    public final Map<String, List<String>> subModeSortedMap;

    public final RecordTabConfig copy(List<String> list, Map<String, ? extends List<String>> map, String str, String str2) {
        return new RecordTabConfig(list, map, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordTabConfig)) {
            return false;
        }
        RecordTabConfig recordTabConfig = (RecordTabConfig) obj;
        return Intrinsics.areEqual(this.parentModeSortedList, recordTabConfig.parentModeSortedList) && Intrinsics.areEqual(this.subModeSortedMap, recordTabConfig.subModeSortedMap) && Intrinsics.areEqual(this.defaultSubLandingMode, recordTabConfig.defaultSubLandingMode) && Intrinsics.areEqual(this.defaultParentLandingMode, recordTabConfig.defaultParentLandingMode);
    }

    public int hashCode() {
        List<String> list = this.parentModeSortedList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, List<String>> map = this.subModeSortedMap;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.defaultSubLandingMode;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.defaultParentLandingMode;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordTabConfig(parentModeSortedList=");
        sb.append(this.parentModeSortedList);
        sb.append(", subModeSortedMap=");
        sb.append(this.subModeSortedMap);
        sb.append(", defaultSubLandingMode=");
        sb.append(this.defaultSubLandingMode);
        sb.append(", defaultParentLandingMode=");
        sb.append(this.defaultParentLandingMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDefaultParentLandingMode() {
        return this.defaultParentLandingMode;
    }

    public final String getDefaultSubLandingMode() {
        return this.defaultSubLandingMode;
    }

    public final List<String> getParentModeSortedList() {
        return this.parentModeSortedList;
    }

    public final Map<String, List<String>> getSubModeSortedMap() {
        return this.subModeSortedMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecordTabConfig(List<String> list, Map<String, ? extends List<String>> map, String str, String str2) {
        this.parentModeSortedList = list;
        this.subModeSortedMap = map;
        this.defaultSubLandingMode = str;
        this.defaultParentLandingMode = str2;
    }
}
