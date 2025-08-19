package com.ss.android.ugc.aweme.im.service.rips;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RecommendCellInfo implements Serializable {

    @SerializedName("cut_icon_type")
    public Integer cutIconType;

    @SerializedName("recommend_icon_user_ids")
    public List<Long> recommendIconUserIds;

    @SerializedName("recommend_type")
    public Integer recommendType;

    public final RecommendCellInfo copy(Integer num, Integer num2, List<Long> list) {
        return new RecommendCellInfo(num, num2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendCellInfo)) {
            return false;
        }
        RecommendCellInfo recommendCellInfo = (RecommendCellInfo) obj;
        return Intrinsics.areEqual(this.recommendType, recommendCellInfo.recommendType) && Intrinsics.areEqual(this.cutIconType, recommendCellInfo.cutIconType) && Intrinsics.areEqual(this.recommendIconUserIds, recommendCellInfo.recommendIconUserIds);
    }

    public int hashCode() {
        Integer num = this.recommendType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.cutIconType;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<Long> list = this.recommendIconUserIds;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendCellInfo(recommendType=");
        sb.append(this.recommendType);
        sb.append(", cutIconType=");
        sb.append(this.cutIconType);
        sb.append(", recommendIconUserIds=");
        sb.append(this.recommendIconUserIds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCutIconType() {
        return this.cutIconType;
    }

    public final List<Long> getRecommendIconUserIds() {
        return this.recommendIconUserIds;
    }

    public final Integer getRecommendType() {
        return this.recommendType;
    }

    public RecommendCellInfo() {
        this(null, null, null);
    }

    public final void setCutIconType(Integer num) {
        this.cutIconType = num;
    }

    public final void setRecommendIconUserIds(List<Long> list) {
        this.recommendIconUserIds = list;
    }

    public final void setRecommendType(Integer num) {
        this.recommendType = num;
    }

    public RecommendCellInfo(Integer num, Integer num2, List<Long> list) {
        this.recommendType = num;
        this.cutIconType = num2;
        this.recommendIconUserIds = list;
    }
}
