package com.ss.android.ugc.flow.api.auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FlowAuthData {

    @SerializedName("flow_auth_access_token")
    public String accessToken;

    @SerializedName("flow_silent_auth_expire_ts")
    public Long authExpireTs;

    @SerializedName("flow_current_user_banned")
    public Boolean banned;

    @SerializedName("flow_user_id")
    public String flowUid;

    @SerializedName("flow_silent_auth")
    public String isSilent;

    @SerializedName("flow_auth_open_id")
    public String openId;

    @SerializedName("flow_sec_user_id")
    public String secUid;

    public final FlowAuthData copy(String str, String str2, String str3, String str4, Boolean bool, String str5, Long l) {
        return new FlowAuthData(str, str2, str3, str4, bool, str5, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlowAuthData)) {
            return false;
        }
        FlowAuthData flowAuthData = (FlowAuthData) obj;
        return Intrinsics.areEqual(this.accessToken, flowAuthData.accessToken) && Intrinsics.areEqual(this.openId, flowAuthData.openId) && Intrinsics.areEqual(this.flowUid, flowAuthData.flowUid) && Intrinsics.areEqual(this.secUid, flowAuthData.secUid) && Intrinsics.areEqual(this.banned, flowAuthData.banned) && Intrinsics.areEqual(this.isSilent, flowAuthData.isSilent) && Intrinsics.areEqual(this.authExpireTs, flowAuthData.authExpireTs);
    }

    public int hashCode() {
        String str = this.accessToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.openId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.flowUid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secUid;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.banned;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.isSilent;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.authExpireTs;
        return iHashCode6 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlowAuthData(accessToken=");
        sb.append(this.accessToken);
        sb.append(", openId=");
        sb.append(this.openId);
        sb.append(", flowUid=");
        sb.append(this.flowUid);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(", banned=");
        sb.append(this.banned);
        sb.append(", isSilent=");
        sb.append(this.isSilent);
        sb.append(", authExpireTs=");
        sb.append(this.authExpireTs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final Long getAuthExpireTs() {
        return this.authExpireTs;
    }

    public final Boolean getBanned() {
        return this.banned;
    }

    public final String getFlowUid() {
        return this.flowUid;
    }

    public final String getOpenId() {
        return this.openId;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String isSilent() {
        return this.isSilent;
    }

    public FlowAuthData() {
        this(null, null, null, null, Boolean.FALSE, null, null);
    }

    public final boolean isExpire() {
        Long l = this.authExpireTs;
        if (l == null) {
            return true;
        }
        long jLongValue = l.longValue();
        if (jLongValue <= 0 || jLongValue - System.currentTimeMillis() <= 0) {
            return true;
        }
        return false;
    }

    public final boolean isValid() {
        String str;
        String str2;
        String str3;
        String str4 = this.accessToken;
        if (str4 != null && str4.length() > 0 && (str = this.openId) != null && str.length() > 0 && (str2 = this.flowUid) != null && str2.length() > 0 && (str3 = this.secUid) != null && str3.length() > 0) {
            return true;
        }
        return false;
    }

    public final void setAccessToken(String str) {
        this.accessToken = str;
    }

    public final void setAuthExpireTs(Long l) {
        this.authExpireTs = l;
    }

    public final void setBanned(Boolean bool) {
        this.banned = bool;
    }

    public final void setFlowUid(String str) {
        this.flowUid = str;
    }

    public final void setOpenId(String str) {
        this.openId = str;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setSilent(String str) {
        this.isSilent = str;
    }

    public FlowAuthData(String str, String str2, String str3, String str4, Boolean bool, String str5, Long l) {
        this.accessToken = str;
        this.openId = str2;
        this.flowUid = str3;
        this.secUid = str4;
        this.banned = bool;
        this.isSilent = str5;
        this.authExpireTs = l;
    }
}
