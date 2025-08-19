package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class UserJoinGroupInfo extends ImSocialBaseData {

    @SerializedName("group_nick_name")
    public String groupNickName;

    @SerializedName("join_group_day")
    public Long joinGroupDays;

    @SerializedName("join_group_time")
    public Long joinGroupTimeSeconds;

    @SerializedName("sec_user_id")
    public String secUid;

    public final UserJoinGroupInfo copy(String str, Long l, Long l2, String str2) {
        return new UserJoinGroupInfo(str, l, l2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserJoinGroupInfo)) {
            return false;
        }
        UserJoinGroupInfo userJoinGroupInfo = (UserJoinGroupInfo) obj;
        return Intrinsics.areEqual(this.secUid, userJoinGroupInfo.secUid) && Intrinsics.areEqual(this.joinGroupTimeSeconds, userJoinGroupInfo.joinGroupTimeSeconds) && Intrinsics.areEqual(this.joinGroupDays, userJoinGroupInfo.joinGroupDays) && Intrinsics.areEqual(this.groupNickName, userJoinGroupInfo.groupNickName);
    }

    public int hashCode() {
        String str = this.secUid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.joinGroupTimeSeconds;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.joinGroupDays;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.groupNickName;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserJoinGroupInfo(secUid=");
        sb.append(this.secUid);
        sb.append(", joinGroupTimeSeconds=");
        sb.append(this.joinGroupTimeSeconds);
        sb.append(", joinGroupDays=");
        sb.append(this.joinGroupDays);
        sb.append(", groupNickName=");
        sb.append(this.groupNickName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGroupNickName() {
        return this.groupNickName;
    }

    public final Long getJoinGroupDays() {
        return this.joinGroupDays;
    }

    public final Long getJoinGroupTimeSeconds() {
        return this.joinGroupTimeSeconds;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public UserJoinGroupInfo() {
        this(null, 0L, 0L, null);
    }

    public final void setGroupNickName(String str) {
        this.groupNickName = str;
    }

    public final void setJoinGroupDays(Long l) {
        this.joinGroupDays = l;
    }

    public final void setJoinGroupTimeSeconds(Long l) {
        this.joinGroupTimeSeconds = l;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public UserJoinGroupInfo(String str, Long l, Long l2, String str2) {
        this.secUid = str;
        this.joinGroupTimeSeconds = l;
        this.joinGroupDays = l2;
        this.groupNickName = str2;
    }
}
