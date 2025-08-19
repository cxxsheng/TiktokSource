package com.ss.android.ugc.aweme.applet.publish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class AuthorPermission implements Serializable {

    @SerializedName("is_government_org")
    public final boolean IsGovernmentOrg;

    @SerializedName("aweme_certing")
    public final int awemeCerting;

    @SerializedName("claim_origin_permission")
    public final boolean claimOriginPermission;

    @SerializedName("disable_publish")
    public final boolean disablePublish;

    @SerializedName("is_aweme_account_punish")
    public final boolean isAwemeAccountPunishBan;

    @SerializedName("is_aweme_government_org")
    public final boolean isGovernmentOrg;

    @SerializedName("is_reward_project")
    public final boolean isRewardProject;

    @SerializedName("is_userBan")
    public final boolean isUserBan;

    @SerializedName("is_video_exclusive")
    public final boolean isVideoExclusive;

    @SerializedName("sync_aweme_permission")
    public final boolean syncAwemePermission;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.disablePublish), Boolean.valueOf(this.claimOriginPermission), Boolean.valueOf(this.syncAwemePermission), Boolean.valueOf(this.IsGovernmentOrg), Boolean.valueOf(this.isGovernmentOrg), Boolean.valueOf(this.isAwemeAccountPunishBan), Integer.valueOf(this.awemeCerting), Boolean.valueOf(this.isRewardProject), Boolean.valueOf(this.isVideoExclusive), Boolean.valueOf(this.isUserBan)};
    }

    public final AuthorPermission copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, boolean z7, boolean z8, boolean z9) {
        return new AuthorPermission(z, z2, z3, z4, z5, z6, i, z7, z8, z9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AuthorPermission) {
            return CheckNpe.checkEqual(((AuthorPermission) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AuthorPermission:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final int getAwemeCerting() {
        return this.awemeCerting;
    }

    public final boolean getClaimOriginPermission() {
        return this.claimOriginPermission;
    }

    public final boolean getDisablePublish() {
        return this.disablePublish;
    }

    public final boolean getIsGovernmentOrg() {
        return this.IsGovernmentOrg;
    }

    public final boolean getSyncAwemePermission() {
        return this.syncAwemePermission;
    }

    public final boolean isAwemeAccountPunishBan() {
        return this.isAwemeAccountPunishBan;
    }

    public final boolean isGovernmentOrg() {
        return this.isGovernmentOrg;
    }

    public final boolean isRewardProject() {
        return this.isRewardProject;
    }

    public final boolean isUserBan() {
        return this.isUserBan;
    }

    public final boolean isVideoExclusive() {
        return this.isVideoExclusive;
    }

    public AuthorPermission() {
        this(false, true, false, false, false, false, 0, false, false, false);
    }

    public AuthorPermission(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, boolean z7, boolean z8, boolean z9) {
        this.disablePublish = z;
        this.claimOriginPermission = z2;
        this.syncAwemePermission = z3;
        this.IsGovernmentOrg = z4;
        this.isGovernmentOrg = z5;
        this.isAwemeAccountPunishBan = z6;
        this.awemeCerting = i;
        this.isRewardProject = z7;
        this.isVideoExclusive = z8;
        this.isUserBan = z9;
    }
}
