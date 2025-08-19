package com.bytedance.ies.ugc.aweme.learning.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LearnFeedCommonCardStruct extends CommonResponse implements Serializable {

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("server_data")
    public final String lynxData;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("start_time")
    public final Long startTime;

    @SerializedName("type")
    public final Integer type;

    public final LearnFeedCommonCardStruct copy(String str, Integer num, Long l, Long l2, String str2) {
        return new LearnFeedCommonCardStruct(str, num, l, l2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LearnFeedCommonCardStruct)) {
            return false;
        }
        LearnFeedCommonCardStruct learnFeedCommonCardStruct = (LearnFeedCommonCardStruct) obj;
        return Intrinsics.areEqual(this.schema, learnFeedCommonCardStruct.schema) && Intrinsics.areEqual(this.type, learnFeedCommonCardStruct.type) && Intrinsics.areEqual(this.startTime, learnFeedCommonCardStruct.startTime) && Intrinsics.areEqual(this.endTime, learnFeedCommonCardStruct.endTime) && Intrinsics.areEqual(this.lynxData, learnFeedCommonCardStruct.lynxData);
    }

    public int hashCode() {
        String str = this.schema;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.type;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.startTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.endTime;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.lynxData;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LearnFeedCommonCardStruct(schema=");
        sb.append(this.schema);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", lynxData=");
        sb.append(this.lynxData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final String getLynxData() {
        return this.lynxData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final Integer getType() {
        return this.type;
    }

    public LearnFeedCommonCardStruct() {
        this(null, null, null, null, null);
    }

    public LearnFeedCommonCardStruct(String str, Integer num, Long l, Long l2, String str2) {
        this.schema = str;
        this.type = num;
        this.startTime = l;
        this.endTime = l2;
        this.lynxData = str2;
    }
}
