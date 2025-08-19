package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.shopping.store.repository.dto.StoreFollowGiftConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FansClubInfo implements Serializable {

    @SerializedName("fans_config")
    public FansClubBubbleConfig fansClubBubbleConfig;

    @SerializedName("fans_club_coupon_config")
    public StoreFollowGiftConfig fansClubCouponConfig;

    @SerializedName("fans_club_level")
    public Integer fansClubLevel;

    @SerializedName("fans_club_url")
    public String fansClubUrl;

    @SerializedName("join_status")
    public boolean joinStatus;

    @SerializedName("open_fans_club")
    public boolean openFansClub;

    public final FansClubInfo copy(boolean z, boolean z2, Integer num, String str, FansClubBubbleConfig fansClubBubbleConfig, StoreFollowGiftConfig storeFollowGiftConfig) {
        return new FansClubInfo(z, z2, num, str, fansClubBubbleConfig, storeFollowGiftConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FansClubInfo)) {
            return false;
        }
        FansClubInfo fansClubInfo = (FansClubInfo) obj;
        return this.openFansClub == fansClubInfo.openFansClub && this.joinStatus == fansClubInfo.joinStatus && Intrinsics.areEqual(this.fansClubLevel, fansClubInfo.fansClubLevel) && Intrinsics.areEqual(this.fansClubUrl, fansClubInfo.fansClubUrl) && Intrinsics.areEqual(this.fansClubBubbleConfig, fansClubInfo.fansClubBubbleConfig) && Intrinsics.areEqual(this.fansClubCouponConfig, fansClubInfo.fansClubCouponConfig);
    }

    public int hashCode() {
        int i = (((this.openFansClub ? 1231 : 1237) * 31) + (this.joinStatus ? 1231 : 1237)) * 31;
        Integer num = this.fansClubLevel;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.fansClubUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        FansClubBubbleConfig fansClubBubbleConfig = this.fansClubBubbleConfig;
        int iHashCode3 = (iHashCode2 + (fansClubBubbleConfig == null ? 0 : fansClubBubbleConfig.hashCode())) * 31;
        StoreFollowGiftConfig storeFollowGiftConfig = this.fansClubCouponConfig;
        return iHashCode3 + (storeFollowGiftConfig != null ? storeFollowGiftConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansClubInfo(openFansClub=");
        sb.append(this.openFansClub);
        sb.append(", joinStatus=");
        sb.append(this.joinStatus);
        sb.append(", fansClubLevel=");
        sb.append(this.fansClubLevel);
        sb.append(", fansClubUrl=");
        sb.append(this.fansClubUrl);
        sb.append(", fansClubBubbleConfig=");
        sb.append(this.fansClubBubbleConfig);
        sb.append(", fansClubCouponConfig=");
        sb.append(this.fansClubCouponConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FansClubBubbleConfig getFansClubBubbleConfig() {
        return this.fansClubBubbleConfig;
    }

    public final StoreFollowGiftConfig getFansClubCouponConfig() {
        return this.fansClubCouponConfig;
    }

    public final Integer getFansClubLevel() {
        return this.fansClubLevel;
    }

    public final String getFansClubUrl() {
        return this.fansClubUrl;
    }

    public final boolean getJoinStatus() {
        return this.joinStatus;
    }

    public final boolean getOpenFansClub() {
        return this.openFansClub;
    }

    public FansClubInfo() {
        this(false, false, null, null, null, null);
    }

    public final void setFansClubBubbleConfig(FansClubBubbleConfig fansClubBubbleConfig) {
        this.fansClubBubbleConfig = fansClubBubbleConfig;
    }

    public final void setFansClubCouponConfig(StoreFollowGiftConfig storeFollowGiftConfig) {
        this.fansClubCouponConfig = storeFollowGiftConfig;
    }

    public final void setFansClubLevel(Integer num) {
        this.fansClubLevel = num;
    }

    public final void setFansClubUrl(String str) {
        this.fansClubUrl = str;
    }

    public final void setJoinStatus(boolean z) {
        this.joinStatus = z;
    }

    public final void setOpenFansClub(boolean z) {
        this.openFansClub = z;
    }

    public FansClubInfo(boolean z, boolean z2, Integer num, String str, FansClubBubbleConfig fansClubBubbleConfig, StoreFollowGiftConfig storeFollowGiftConfig) {
        this.openFansClub = z;
        this.joinStatus = z2;
        this.fansClubLevel = num;
        this.fansClubUrl = str;
        this.fansClubBubbleConfig = fansClubBubbleConfig;
        this.fansClubCouponConfig = storeFollowGiftConfig;
    }
}
