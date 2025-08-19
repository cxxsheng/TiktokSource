package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiClaimer implements Serializable {

    @SerializedName("can_claim")
    public final Boolean canClaim;

    @SerializedName("sec_claimer_id")
    public final String claimerId;

    @SerializedName("claimer_name")
    public final String claimerName;

    @SerializedName("enterprise_user")
    public final Integer isEnterPriseUser;

    public final PoiClaimer copy(String str, String str2, Integer num, Boolean bool) {
        return new PoiClaimer(str, str2, num, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiClaimer)) {
            return false;
        }
        PoiClaimer poiClaimer = (PoiClaimer) obj;
        return Intrinsics.areEqual(this.claimerId, poiClaimer.claimerId) && Intrinsics.areEqual(this.claimerName, poiClaimer.claimerName) && Intrinsics.areEqual(this.isEnterPriseUser, poiClaimer.isEnterPriseUser) && Intrinsics.areEqual(this.canClaim, poiClaimer.canClaim);
    }

    public int hashCode() {
        String str = this.claimerId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.claimerName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.isEnterPriseUser;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.canClaim;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiClaimer(claimerId=");
        sb.append(this.claimerId);
        sb.append(", claimerName=");
        sb.append(this.claimerName);
        sb.append(", isEnterPriseUser=");
        sb.append(this.isEnterPriseUser);
        sb.append(", canClaim=");
        sb.append(this.canClaim);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getCanClaim() {
        return this.canClaim;
    }

    public final String getClaimerId() {
        return this.claimerId;
    }

    public final String getClaimerName() {
        return this.claimerName;
    }

    public final Integer isEnterPriseUser() {
        return this.isEnterPriseUser;
    }

    public PoiClaimer() {
        this(null, null, null, null);
    }

    public PoiClaimer(String str, String str2, Integer num, Boolean bool) {
        this.claimerId = str;
        this.claimerName = str2;
        this.isEnterPriseUser = num;
        this.canClaim = bool;
    }
}
