package com.bytedance.android.livesdk.livecommerce.livereplay.model;

import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECScrollProductCardData implements Serializable {

    @SerializedName("explain_end_time")
    public final long explainEndTime;

    @SerializedName("explain_start_time")
    public final long explainStartTime;

    @SerializedName("is_genera")
    public final boolean isGenera;

    @SerializedName("promotion")
    public final ECPromotion promotion;

    public final ECScrollProductCardData copy(ECPromotion eCPromotion, long j, long j2, boolean z) {
        return new ECScrollProductCardData(eCPromotion, j, j2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECScrollProductCardData)) {
            return false;
        }
        ECScrollProductCardData eCScrollProductCardData = (ECScrollProductCardData) obj;
        return Intrinsics.areEqual(this.promotion, eCScrollProductCardData.promotion) && this.explainStartTime == eCScrollProductCardData.explainStartTime && this.explainEndTime == eCScrollProductCardData.explainEndTime && this.isGenera == eCScrollProductCardData.isGenera;
    }

    public int hashCode() {
        ECPromotion eCPromotion = this.promotion;
        int iHashCode = eCPromotion == null ? 0 : eCPromotion.hashCode();
        long j = this.explainStartTime;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.explainEndTime;
        return ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.isGenera ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECScrollProductCardData(promotion=");
        sb.append(this.promotion);
        sb.append(", explainStartTime=");
        sb.append(this.explainStartTime);
        sb.append(", explainEndTime=");
        sb.append(this.explainEndTime);
        sb.append(", isGenera=");
        sb.append(this.isGenera);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getExplainEndTime() {
        return this.explainEndTime;
    }

    public final long getExplainStartTime() {
        return this.explainStartTime;
    }

    public final ECPromotion getPromotion() {
        return this.promotion;
    }

    public final boolean isGenera() {
        return this.isGenera;
    }

    public ECScrollProductCardData() {
        this(null, 0L, 0L, false);
    }

    public ECScrollProductCardData(ECPromotion eCPromotion, long j, long j2, boolean z) {
        this.promotion = eCPromotion;
        this.explainStartTime = j;
        this.explainEndTime = j2;
        this.isGenera = z;
    }
}
