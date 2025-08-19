package com.bytedance.android.shopping.anchorv3.auction.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AuctionOfferRecordsRequest implements Serializable {

    @SerializedName("auction_id")
    public final String auctionId;

    @SerializedName("meta_param")
    public final String metaParam;

    @SerializedName("offset")
    public final int offset;

    public final Object[] LIZ() {
        return new Object[]{this.auctionId, Integer.valueOf(this.offset), this.metaParam};
    }

    public final AuctionOfferRecordsRequest copy(String auctionId, int i, String metaParam) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
        return new AuctionOfferRecordsRequest(auctionId, i, metaParam);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AuctionOfferRecordsRequest) {
            return CheckNpe.checkEqual(((AuctionOfferRecordsRequest) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AuctionOfferRecordsRequest:%s,%s,%s", LIZ());
    }

    public final String getAuctionId() {
        return this.auctionId;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final int getOffset() {
        return this.offset;
    }

    public AuctionOfferRecordsRequest(String auctionId, int i, String metaParam) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
        this.auctionId = auctionId;
        this.offset = i;
        this.metaParam = metaParam;
    }
}
