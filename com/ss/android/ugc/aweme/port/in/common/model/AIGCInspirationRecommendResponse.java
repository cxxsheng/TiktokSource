package com.ss.android.ugc.aweme.port.in.common.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCInspirationRecommendResponse implements Serializable {

    @SerializedName("has_more")
    public final Boolean hasMore;

    @SerializedName("inspiration_list")
    public final List<AigcInspirationStruct> inspirationList;

    @SerializedName("next_cursor")
    public final Integer nextCursor;

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final AIGCInspirationRecommendResponse copy(Integer num, String str, List<AigcInspirationStruct> list, Integer num2, Boolean bool) {
        return new AIGCInspirationRecommendResponse(num, str, list, num2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCInspirationRecommendResponse)) {
            return false;
        }
        AIGCInspirationRecommendResponse aIGCInspirationRecommendResponse = (AIGCInspirationRecommendResponse) obj;
        return Intrinsics.areEqual(this.statusCode, aIGCInspirationRecommendResponse.statusCode) && Intrinsics.areEqual(this.statusMsg, aIGCInspirationRecommendResponse.statusMsg) && Intrinsics.areEqual(this.inspirationList, aIGCInspirationRecommendResponse.inspirationList) && Intrinsics.areEqual(this.nextCursor, aIGCInspirationRecommendResponse.nextCursor) && Intrinsics.areEqual(this.hasMore, aIGCInspirationRecommendResponse.hasMore);
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.statusMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<AigcInspirationStruct> list = this.inspirationList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.nextCursor;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.hasMore;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCInspirationRecommendResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", inspirationList=");
        sb.append(this.inspirationList);
        sb.append(", nextCursor=");
        sb.append(this.nextCursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final List<AigcInspirationStruct> getInspirationList() {
        return this.inspirationList;
    }

    public final Integer getNextCursor() {
        return this.nextCursor;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public AIGCInspirationRecommendResponse() {
        this(-1, null, null, -1, Boolean.TRUE);
    }

    public AIGCInspirationRecommendResponse(Integer num, String str, List<AigcInspirationStruct> list, Integer num2, Boolean bool) {
        this.statusCode = num;
        this.statusMsg = str;
        this.inspirationList = list;
        this.nextCursor = num2;
        this.hasMore = bool;
    }
}
