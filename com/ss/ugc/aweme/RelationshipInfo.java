package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RelationshipInfo extends ImSocialBaseData {

    @SerializedName("continue_days")
    public Long continueDays;

    @SerializedName("is_group_chat")
    public boolean isGroupChat;

    @SerializedName("is_mutual")
    public Boolean isMutual;

    @SerializedName("sec_user_id")
    public String secUid;

    @SerializedName("start_time")
    public Long startTime;

    public final RelationshipInfo copy(boolean z, Boolean bool, String str, Long l, Long l2) {
        return new RelationshipInfo(z, bool, str, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RelationshipInfo)) {
            return false;
        }
        RelationshipInfo relationshipInfo = (RelationshipInfo) obj;
        return this.isGroupChat == relationshipInfo.isGroupChat && Intrinsics.areEqual(this.isMutual, relationshipInfo.isMutual) && Intrinsics.areEqual(this.secUid, relationshipInfo.secUid) && Intrinsics.areEqual(this.startTime, relationshipInfo.startTime) && Intrinsics.areEqual(this.continueDays, relationshipInfo.continueDays);
    }

    public int hashCode() {
        int i = (this.isGroupChat ? 1231 : 1237) * 31;
        Boolean bool = this.isMutual;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.secUid;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.startTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.continueDays;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelationshipInfo(isGroupChat=");
        sb.append(this.isGroupChat);
        sb.append(", isMutual=");
        sb.append(this.isMutual);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", continueDays=");
        sb.append(this.continueDays);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getContinueDays() {
        return this.continueDays;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final boolean isGroupChat() {
        return this.isGroupChat;
    }

    public final Boolean isMutual() {
        return this.isMutual;
    }

    public RelationshipInfo() {
        this(false, Boolean.FALSE, null, 0L, 0L);
    }

    public final void setContinueDays(Long l) {
        this.continueDays = l;
    }

    public final void setGroupChat(boolean z) {
        this.isGroupChat = z;
    }

    public final void setMutual(Boolean bool) {
        this.isMutual = bool;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }

    public RelationshipInfo(boolean z, Boolean bool, String str, Long l, Long l2) {
        this.isGroupChat = z;
        this.isMutual = bool;
        this.secUid = str;
        this.startTime = l;
        this.continueDays = l2;
    }
}
