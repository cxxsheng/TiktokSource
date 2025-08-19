package com.ss.android.ugc.aweme.im.service.model.incentivechat;

import X.C1855930yHs;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ChatRelation implements Serializable {
    public static final C1855930yHs Companion = new Object() { // from class: X.0yHs
    };
    public transient boolean a;
    public transient boolean b;
    public transient boolean c = true;

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("conversation_short_id")
    public String conversationShortId;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("establish_time")
    public long establishTime;

    @SerializedName("relation_identity_list")
    public List<RelationIdentity> identityList;

    @SerializedName("indicator_info")
    public IndicatorInfo indicatorInfo;

    @SerializedName("invalid_reason")
    public int invalidReason;

    @SerializedName("inviter_id")
    public String inviterIdentityId;

    @SerializedName("last_update_time")
    public long lastUpdateTime;

    @SerializedName("quota")
    public int quota;

    @SerializedName("relation_id")
    public String relationId;

    @SerializedName("relation_status")
    public int relationStatus;

    @SerializedName("used_quota")
    public int usedQuota;

    public final boolean getCheckDiff() {
        return this.c;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getConversationShortId() {
        return this.conversationShortId;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final long getEstablishTime() {
        return this.establishTime;
    }

    public final List<RelationIdentity> getIdentityList() {
        return this.identityList;
    }

    public final IndicatorInfo getIndicatorInfo() {
        return this.indicatorInfo;
    }

    public final int getInvalidReason() {
        return this.invalidReason;
    }

    public final String getInviterIdentityId() {
        return this.inviterIdentityId;
    }

    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public final int getQuota() {
        return this.quota;
    }

    public final String getRelationId() {
        return this.relationId;
    }

    public final int getRelationStatus() {
        return this.relationStatus;
    }

    public final int getUsedQuota() {
        return this.usedQuota;
    }

    public final boolean isColdStart() {
        return this.b;
    }

    public final boolean isGroupChat() {
        return this.a;
    }

    public final boolean canInvite() {
        int i = this.relationStatus;
        if (i != 1 && i != 2) {
            return true;
        }
        return false;
    }

    public final RelationIdentity getSingleReceiver() {
        List<RelationIdentity> list = this.identityList;
        if (list != null) {
            for (RelationIdentity relationIdentity : list) {
                if (!Intrinsics.areEqual(relationIdentity.getIdentityId(), this.inviterIdentityId)) {
                    return relationIdentity;
                }
            }
            return null;
        }
        return null;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        String str = this.relationId;
        int iHashCode6 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.conversationId;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.conversationShortId;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        long j = this.lastUpdateTime;
        int i3 = (((((i2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.relationStatus) * 31;
        String str4 = this.inviterIdentityId;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        long j2 = this.createTime;
        int i4 = (((i3 + iHashCode4) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.establishTime;
        int i5 = (((((i4 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.quota) * 31) + this.usedQuota) * 31;
        List<RelationIdentity> list = this.identityList;
        if (list != null) {
            iHashCode5 = list.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i6 = (i5 + iHashCode5) * 31;
        IndicatorInfo indicatorInfo = this.indicatorInfo;
        if (indicatorInfo != null) {
            iHashCode6 = indicatorInfo.hashCode();
        }
        return i6 + iHashCode6;
    }

    public String toString() {
        return "ChatRelation(checkDiff=" + this.c + ", isColdStart=" + this.b + ", isGroupChat=" + this.a + ", indicatorInfo=" + this.indicatorInfo + ", identityList=" + this.identityList + ", usedQuota=" + this.usedQuota + ", quota=" + this.quota + ", establishTime=" + this.establishTime + ", createTime=" + this.createTime + ", inviterIdentityId=" + this.inviterIdentityId + ", invalidReason=" + this.invalidReason + ", relationStatus=" + this.relationStatus + ", lastUpdateTime=" + this.lastUpdateTime + ", conversationShortId=" + this.conversationShortId + ", conversationId=" + this.conversationId + ", relationId=" + this.relationId + ')';
    }

    public final void setCheckDiff(boolean z) {
        this.c = z;
    }

    public final void setColdStart(boolean z) {
        this.b = z;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationShortId(String str) {
        this.conversationShortId = str;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setEstablishTime(long j) {
        this.establishTime = j;
    }

    public final void setGroupChat(boolean z) {
        this.a = z;
    }

    public final void setIdentityList(List<RelationIdentity> list) {
        this.identityList = list;
    }

    public final void setIndicatorInfo(IndicatorInfo indicatorInfo) {
        this.indicatorInfo = indicatorInfo;
    }

    public final void setInvalidReason(int i) {
        this.invalidReason = i;
    }

    public final void setInviterIdentityId(String str) {
        this.inviterIdentityId = str;
    }

    public final void setLastUpdateTime(long j) {
        this.lastUpdateTime = j;
    }

    public final void setQuota(int i) {
        this.quota = i;
    }

    public final void setRelationId(String str) {
        this.relationId = str;
    }

    public final void setRelationStatus(int i) {
        this.relationStatus = i;
    }

    public final void setUsedQuota(int i) {
        this.usedQuota = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatRelation)) {
            return false;
        }
        ChatRelation chatRelation = (ChatRelation) obj;
        if (Intrinsics.areEqual(this.relationId, chatRelation.relationId) && Intrinsics.areEqual(this.conversationId, chatRelation.conversationId) && Intrinsics.areEqual(this.conversationShortId, chatRelation.conversationShortId) && this.lastUpdateTime == chatRelation.lastUpdateTime && this.relationStatus == chatRelation.relationStatus && Intrinsics.areEqual(this.inviterIdentityId, chatRelation.inviterIdentityId) && this.createTime == chatRelation.createTime && this.establishTime == chatRelation.establishTime && this.quota == chatRelation.quota && this.usedQuota == chatRelation.usedQuota && Intrinsics.areEqual(this.identityList, chatRelation.identityList) && Intrinsics.areEqual(this.indicatorInfo, chatRelation.indicatorInfo)) {
            return true;
        }
        return false;
    }
}
