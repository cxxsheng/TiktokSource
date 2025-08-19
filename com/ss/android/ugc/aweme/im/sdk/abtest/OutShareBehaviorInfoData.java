package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OutShareBehaviorInfoData implements Serializable {

    @SerializedName("behavior_data")
    public final Map<String, OutShareBehaviorInfo> behaviorData;

    @SerializedName("valid_schema_paths")
    public final List<String> schemaList;

    public final OutShareBehaviorInfoData copy(Map<String, OutShareBehaviorInfo> map, List<String> list) {
        return new OutShareBehaviorInfoData(map, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OutShareBehaviorInfoData)) {
            return false;
        }
        OutShareBehaviorInfoData outShareBehaviorInfoData = (OutShareBehaviorInfoData) obj;
        return Intrinsics.areEqual(this.behaviorData, outShareBehaviorInfoData.behaviorData) && Intrinsics.areEqual(this.schemaList, outShareBehaviorInfoData.schemaList);
    }

    public int hashCode() {
        Map<String, OutShareBehaviorInfo> map = this.behaviorData;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<String> list = this.schemaList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OutShareBehaviorInfoData(behaviorData=");
        sb.append(this.behaviorData);
        sb.append(", schemaList=");
        sb.append(this.schemaList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, OutShareBehaviorInfo> getBehaviorData() {
        return this.behaviorData;
    }

    public final List<String> getSchemaList() {
        return this.schemaList;
    }

    public OutShareBehaviorInfoData() {
        this(null, null);
    }

    public OutShareBehaviorInfoData(Map<String, OutShareBehaviorInfo> map, List<String> list) {
        this.behaviorData = map;
        this.schemaList = list;
    }
}
