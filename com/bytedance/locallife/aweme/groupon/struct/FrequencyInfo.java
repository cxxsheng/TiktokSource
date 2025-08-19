package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FrequencyInfo {

    @SerializedName("actions")
    public final List<String> actions;

    @SerializedName("object_index")
    public final String objectIndex;

    @SerializedName("object_svr_data")
    public final String objectSvrData;

    @SerializedName("object_type")
    public final String objectType;

    public final FrequencyInfo copy(List<String> list, String str, String str2, String str3) {
        return new FrequencyInfo(list, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrequencyInfo)) {
            return false;
        }
        FrequencyInfo frequencyInfo = (FrequencyInfo) obj;
        return Intrinsics.areEqual(this.actions, frequencyInfo.actions) && Intrinsics.areEqual(this.objectType, frequencyInfo.objectType) && Intrinsics.areEqual(this.objectIndex, frequencyInfo.objectIndex) && Intrinsics.areEqual(this.objectSvrData, frequencyInfo.objectSvrData);
    }

    public int hashCode() {
        List<String> list = this.actions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.objectType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.objectIndex;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.objectSvrData;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrequencyInfo(actions=");
        sb.append(this.actions);
        sb.append(", objectType=");
        sb.append(this.objectType);
        sb.append(", objectIndex=");
        sb.append(this.objectIndex);
        sb.append(", objectSvrData=");
        sb.append(this.objectSvrData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getActions() {
        return this.actions;
    }

    public final String getObjectIndex() {
        return this.objectIndex;
    }

    public final String getObjectSvrData() {
        return this.objectSvrData;
    }

    public final String getObjectType() {
        return this.objectType;
    }

    public FrequencyInfo() {
        this(null, null, null, null);
    }

    public FrequencyInfo(List<String> list, String str, String str2, String str3) {
        this.actions = list;
        this.objectType = str;
        this.objectIndex = str2;
        this.objectSvrData = str3;
    }
}
