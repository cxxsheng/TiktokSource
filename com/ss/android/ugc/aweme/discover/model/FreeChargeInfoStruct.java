package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class FreeChargeInfoStruct implements Serializable {

    @SerializedName("award_expire_time")
    public final Long awardExpireTime;

    @SerializedName("award_expired_title")
    public final AwardText awardExpiredTitle;

    @SerializedName("award_expiring_des")
    public final List<AwardText> awardExpiringDes;

    @SerializedName("double_atmosphere")
    public final AwardAtmosphere doubleAtmosphere;

    @SerializedName("single_atmosphere")
    public final AwardAtmosphere singleAtmosphere;

    public final Long getAwardExpireTime() {
        return this.awardExpireTime;
    }

    public final AwardText getAwardExpiredTitle() {
        return this.awardExpiredTitle;
    }

    public final List<AwardText> getAwardExpiringDes() {
        return this.awardExpiringDes;
    }

    public final AwardAtmosphere getDoubleAtmosphere() {
        return this.doubleAtmosphere;
    }

    public final AwardAtmosphere getSingleAtmosphere() {
        return this.singleAtmosphere;
    }
}
