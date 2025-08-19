package com.bytedance.locallife.aweme.groupon.bizmodule.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LiveCardInfoRequest {

    @SerializedName("page_type")
    public final Integer pageType;

    @SerializedName("room_ids")
    public final Long[] roomIds;

    @SerializedName("sale_channel")
    public final String saleChannel;

    @SerializedName("select_city_code")
    public final String selectCityCode;

    public final LiveCardInfoRequest copy(String str, Integer num, String str2, Long[] lArr) {
        return new LiveCardInfoRequest(str, num, str2, lArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveCardInfoRequest)) {
            return false;
        }
        LiveCardInfoRequest liveCardInfoRequest = (LiveCardInfoRequest) obj;
        return Intrinsics.areEqual(this.saleChannel, liveCardInfoRequest.saleChannel) && Intrinsics.areEqual(this.pageType, liveCardInfoRequest.pageType) && Intrinsics.areEqual(this.selectCityCode, liveCardInfoRequest.selectCityCode) && Intrinsics.areEqual(this.roomIds, liveCardInfoRequest.roomIds);
    }

    public int hashCode() {
        String str = this.saleChannel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.pageType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.selectCityCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long[] lArr = this.roomIds;
        return iHashCode3 + (lArr != null ? Arrays.hashCode(lArr) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCardInfoRequest(saleChannel=");
        sb.append(this.saleChannel);
        sb.append(", pageType=");
        sb.append(this.pageType);
        sb.append(", selectCityCode=");
        sb.append(this.selectCityCode);
        sb.append(", roomIds=");
        sb.append(Arrays.toString(this.roomIds));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getPageType() {
        return this.pageType;
    }

    public final Long[] getRoomIds() {
        return this.roomIds;
    }

    public final String getSaleChannel() {
        return this.saleChannel;
    }

    public final String getSelectCityCode() {
        return this.selectCityCode;
    }

    public LiveCardInfoRequest() {
        this(null, null, null, null);
    }

    public LiveCardInfoRequest(String str, Integer num, String str2, Long[] lArr) {
        this.saleChannel = str;
        this.pageType = num;
        this.selectCityCode = str2;
        this.roomIds = lArr;
    }
}
