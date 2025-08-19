package com.bytedance.android.shopping.anchorv4.voavhs.offerrecord;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4OfferRecordsBusinessMeta implements Serializable {

    @SerializedName("auction_id")
    public final String auctionId;

    public final AnchorV4OfferRecordsBusinessMeta copy(String str) {
        return new AnchorV4OfferRecordsBusinessMeta(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnchorV4OfferRecordsBusinessMeta) && Intrinsics.areEqual(this.auctionId, ((AnchorV4OfferRecordsBusinessMeta) obj).auctionId);
    }

    public int hashCode() {
        String str = this.auctionId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4OfferRecordsBusinessMeta(auctionId=");
        sb.append(this.auctionId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuctionId() {
        return this.auctionId;
    }

    public AnchorV4OfferRecordsBusinessMeta() {
        this(null);
    }

    public AnchorV4OfferRecordsBusinessMeta(String str) {
        this.auctionId = str;
    }
}
