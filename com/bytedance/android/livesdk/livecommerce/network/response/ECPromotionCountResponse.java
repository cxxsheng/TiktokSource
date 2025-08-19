package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.android.ec.model.ECApiData;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class ECPromotionCountResponse extends ECApiData implements Serializable {

    @SerializedName("count")
    public final long count;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.count)};
    }

    public final ECPromotionCountResponse copy(long j) {
        return new ECPromotionCountResponse(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECPromotionCountResponse) {
            return CheckNpe.checkEqual(((ECPromotionCountResponse) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECPromotionCountResponse:%s", LIZ());
    }

    public final long getCount() {
        return this.count;
    }

    public ECPromotionCountResponse() {
        this(0L);
    }

    public ECPromotionCountResponse(long j) {
        this.count = j;
    }
}
