package com.ss.android.ugc.aweme.shortvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class MidVideoSyncPermissionStruct implements Serializable {

    @SerializedName("claim_origin_permission")
    public Boolean claimOriginPermission;

    @SerializedName("is_video_exclusive")
    public Boolean isVideoExclusive;

    @SerializedName("reward_project_author_benefit")
    public Boolean rewardProjectAuthorBenefit;

    public final Object[] LIZ() {
        return new Object[]{this.claimOriginPermission, this.isVideoExclusive, this.rewardProjectAuthorBenefit};
    }

    public final MidVideoSyncPermissionStruct copy(Boolean bool, Boolean bool2, Boolean bool3) {
        return new MidVideoSyncPermissionStruct(bool, bool2, bool3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MidVideoSyncPermissionStruct) {
            return CheckNpe.checkEqual(((MidVideoSyncPermissionStruct) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MidVideoSyncPermissionStruct:%s,%s,%s", LIZ());
    }

    public final Boolean getClaimOriginPermission() {
        return this.claimOriginPermission;
    }

    public final Boolean getRewardProjectAuthorBenefit() {
        return this.rewardProjectAuthorBenefit;
    }

    public final Boolean isVideoExclusive() {
        return this.isVideoExclusive;
    }

    public MidVideoSyncPermissionStruct() {
        this(null, null, null);
    }

    public final void setClaimOriginPermission(Boolean bool) {
        this.claimOriginPermission = bool;
    }

    public final void setRewardProjectAuthorBenefit(Boolean bool) {
        this.rewardProjectAuthorBenefit = bool;
    }

    public final void setVideoExclusive(Boolean bool) {
        this.isVideoExclusive = bool;
    }

    public MidVideoSyncPermissionStruct(Boolean bool, Boolean bool2, Boolean bool3) {
        this.claimOriginPermission = bool;
        this.isVideoExclusive = bool2;
        this.rewardProjectAuthorBenefit = bool3;
    }
}
