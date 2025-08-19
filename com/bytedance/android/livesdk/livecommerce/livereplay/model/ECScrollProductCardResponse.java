package com.bytedance.android.livesdk.livecommerce.livereplay.model;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECScrollProductCardResponse extends ECApiData implements Serializable {

    @SerializedName("card_count")
    public final int count;

    @SerializedName("page_timestamp")
    public final List<Long> pageTimestamp;

    @SerializedName("promotions")
    public final List<ECScrollProductCardData> replayCards;

    @SerializedName("server_time")
    public final long serverTime;

    public final ECScrollProductCardResponse copy(List<ECScrollProductCardData> list, List<Long> list2, int i, long j) {
        return new ECScrollProductCardResponse(list, list2, i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECScrollProductCardResponse)) {
            return false;
        }
        ECScrollProductCardResponse eCScrollProductCardResponse = (ECScrollProductCardResponse) obj;
        return Intrinsics.areEqual(this.replayCards, eCScrollProductCardResponse.replayCards) && Intrinsics.areEqual(this.pageTimestamp, eCScrollProductCardResponse.pageTimestamp) && this.count == eCScrollProductCardResponse.count && this.serverTime == eCScrollProductCardResponse.serverTime;
    }

    public int hashCode() {
        List<ECScrollProductCardData> list = this.replayCards;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Long> list2 = this.pageTimestamp;
        int iHashCode2 = (((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.count) * 31;
        long j = this.serverTime;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECScrollProductCardResponse(replayCards=");
        sb.append(this.replayCards);
        sb.append(", pageTimestamp=");
        sb.append(this.pageTimestamp);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", serverTime=");
        sb.append(this.serverTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCount() {
        return this.count;
    }

    public final List<Long> getPageTimestamp() {
        return this.pageTimestamp;
    }

    public final List<ECScrollProductCardData> getReplayCards() {
        return this.replayCards;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public ECScrollProductCardResponse() {
        this(null, null, 0, 0L);
    }

    public ECScrollProductCardResponse(List<ECScrollProductCardData> list, List<Long> list2, int i, long j) {
        this.replayCards = list;
        this.pageTimestamp = list2;
        this.count = i;
        this.serverTime = j;
    }
}
