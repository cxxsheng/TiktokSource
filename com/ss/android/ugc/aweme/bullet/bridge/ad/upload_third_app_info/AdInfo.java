package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes26.dex */
public final class AdInfo implements Serializable {

    @SerializedName("ad_id")
    public final long adId;

    @SerializedName("adv_id")
    public final long advId;

    @SerializedName("devide_id")
    public final long devideId;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.adId), Long.valueOf(this.advId), Long.valueOf(this.devideId)};
    }

    public final AdInfo copy(long j, long j2, long j3) {
        return new AdInfo(j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AdInfo) {
            return CheckNpe.checkEqual(((AdInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AdInfo:%s,%s,%s", LIZ());
    }

    public final long getAdId() {
        return this.adId;
    }

    public final long getAdvId() {
        return this.advId;
    }

    public final long getDevideId() {
        return this.devideId;
    }

    public AdInfo(long j, long j2, long j3) {
        this.adId = j;
        this.advId = j2;
        this.devideId = j3;
    }
}
