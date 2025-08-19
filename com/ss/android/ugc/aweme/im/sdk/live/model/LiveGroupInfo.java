package com.ss.android.ugc.aweme.im.sdk.live.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveGroupInfo {

    @SerializedName("group_data_map")
    public final Map<String, LiveGroupData> groupInfo;

    public final LiveGroupInfo copy(Map<String, LiveGroupData> map) {
        return new LiveGroupInfo(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LiveGroupInfo) && Intrinsics.areEqual(this.groupInfo, ((LiveGroupInfo) obj).groupInfo);
    }

    public int hashCode() {
        Map<String, LiveGroupData> map = this.groupInfo;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveGroupInfo(groupInfo=");
        sb.append(this.groupInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, LiveGroupData> getGroupInfo() {
        return this.groupInfo;
    }

    public LiveGroupInfo() {
        this(null);
    }

    public LiveGroupInfo(Map<String, LiveGroupData> map) {
        this.groupInfo = map;
    }
}
