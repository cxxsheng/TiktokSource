package com.bytedance.android.shopping.anchorv3.auction.data.remote;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AuctionOfferRecordsResponse extends CommerceBaseResponse {

    @SerializedName("offset")
    public final int offset;

    @SerializedName("records")
    public final List<RecordList> records;

    public final AuctionOfferRecordsResponse copy(List<RecordList> list, int i) {
        return new AuctionOfferRecordsResponse(list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuctionOfferRecordsResponse)) {
            return false;
        }
        AuctionOfferRecordsResponse auctionOfferRecordsResponse = (AuctionOfferRecordsResponse) obj;
        return Intrinsics.areEqual(this.records, auctionOfferRecordsResponse.records) && this.offset == auctionOfferRecordsResponse.offset;
    }

    public int hashCode() {
        List<RecordList> list = this.records;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.offset;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuctionOfferRecordsResponse(records=");
        sb.append(this.records);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getOffset() {
        return this.offset;
    }

    public final List<RecordList> getRecords() {
        return this.records;
    }

    public AuctionOfferRecordsResponse(List<RecordList> list, int i) {
        this.records = list;
        this.offset = i;
    }
}
