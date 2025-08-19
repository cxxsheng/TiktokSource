package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class UserMutualFollowInfo extends ImSocialBaseData {

    @SerializedName("is_mutual")
    public Boolean isMutual;

    @SerializedName("mutual_follow_day")
    public Long mutualFollowDays;

    @SerializedName("mutual_follow_time")
    public Long mutualFollowTimeSeconds;

    @SerializedName("sec_user_id")
    public String secUid;

    public final UserMutualFollowInfo copy(String str, Boolean bool, Long l, Long l2) {
        return new UserMutualFollowInfo(str, bool, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserMutualFollowInfo)) {
            return false;
        }
        UserMutualFollowInfo userMutualFollowInfo = (UserMutualFollowInfo) obj;
        return Intrinsics.areEqual(this.secUid, userMutualFollowInfo.secUid) && Intrinsics.areEqual(this.isMutual, userMutualFollowInfo.isMutual) && Intrinsics.areEqual(this.mutualFollowTimeSeconds, userMutualFollowInfo.mutualFollowTimeSeconds) && Intrinsics.areEqual(this.mutualFollowDays, userMutualFollowInfo.mutualFollowDays);
    }

    public int hashCode() {
        String str = this.secUid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isMutual;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.mutualFollowTimeSeconds;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.mutualFollowDays;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserMutualFollowInfo(secUid=");
        sb.append(this.secUid);
        sb.append(", isMutual=");
        sb.append(this.isMutual);
        sb.append(", mutualFollowTimeSeconds=");
        sb.append(this.mutualFollowTimeSeconds);
        sb.append(", mutualFollowDays=");
        sb.append(this.mutualFollowDays);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getMutualFollowDays() {
        return this.mutualFollowDays;
    }

    public final Long getMutualFollowTimeSeconds() {
        return this.mutualFollowTimeSeconds;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final Boolean isMutual() {
        return this.isMutual;
    }

    public UserMutualFollowInfo() {
        this(null, Boolean.FALSE, 0L, 0L);
    }

    public final void setMutual(Boolean bool) {
        this.isMutual = bool;
    }

    public final void setMutualFollowDays(Long l) {
        this.mutualFollowDays = l;
    }

    public final void setMutualFollowTimeSeconds(Long l) {
        this.mutualFollowTimeSeconds = l;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public UserMutualFollowInfo(String str, Boolean bool, Long l, Long l2) {
        this.secUid = str;
        this.isMutual = bool;
        this.mutualFollowTimeSeconds = l;
        this.mutualFollowDays = l2;
    }
}
