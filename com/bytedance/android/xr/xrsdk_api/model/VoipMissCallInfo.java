package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VoipMissCallInfo {

    @SerializedName("biz_type")
    public int bizType;

    @SerializedName("call_time")
    public long callTime;

    @SerializedName("con_short_id")
    public long conversationShortId;

    @SerializedName("count")
    public long count;
    public int intimacy;
    public boolean isOnline;

    @SerializedName("last_activate_time")
    public long lastActiveTime;
    public boolean needCheckIsMemberInConversation;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("sec_uid")
    public String secUid;
    public int source;

    @SerializedName("type")
    public Integer type;

    @SerializedName("user_id")
    public Long uid;

    public final int getBizType() {
        return this.bizType;
    }

    public final long getCallTime() {
        return this.callTime;
    }

    public final long getConversationShortId() {
        return this.conversationShortId;
    }

    public final long getCount() {
        return this.count;
    }

    public final int getIntimacy() {
        return this.intimacy;
    }

    public final long getLastActiveTime() {
        return this.lastActiveTime;
    }

    public final boolean getNeedCheckIsMemberInConversation() {
        return this.needCheckIsMemberInConversation;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final int getSource() {
        return this.source;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Long getUid() {
        return this.uid;
    }

    public final boolean isOnline() {
        return this.isOnline;
    }

    public final boolean isValid() {
        if (this.uid != null && this.secUid != null) {
            return true;
        }
        return false;
    }

    public final boolean needFetchOnlineStatus() {
        if (this.source == MissCallSource.PUSH.getValue()) {
            return true;
        }
        return false;
    }

    public VoipMissCallInfo() {
        this.count = 1L;
        this.type = Integer.valueOf(MissCallType.VIDEO.getValue());
        this.source = MissCallSource.COLD_START.getValue();
    }

    public final boolean isFeed() {
        if (this.uid != null && this.secUid != null && this.bizType == MissCallBizType.FEED.getValue()) {
            return true;
        }
        return false;
    }

    public final boolean isGame() {
        if (this.uid != null && this.secUid != null && this.bizType == MissCallBizType.GAME.getValue()) {
            return true;
        }
        return false;
    }

    public final void setBizType(int i) {
        this.bizType = i;
    }

    public final void setCallTime(long j) {
        this.callTime = j;
    }

    public final void setConversationShortId(long j) {
        this.conversationShortId = j;
    }

    public final void setCount(long j) {
        this.count = j;
    }

    public final void setIntimacy(int i) {
        this.intimacy = i;
    }

    public final void setLastActiveTime(long j) {
        this.lastActiveTime = j;
    }

    public final void setNeedCheckIsMemberInConversation(boolean z) {
        this.needCheckIsMemberInConversation = z;
    }

    public final void setOnline(boolean z) {
        this.isOnline = z;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUid(Long l) {
        this.uid = l;
    }

    public final boolean isEqualType(VoipMissCallInfo other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.bizType == other.bizType) {
            return true;
        }
        return false;
    }

    public VoipMissCallInfo(long j, String secUid, long j2, int i, long j3, long j4, int i2, long j5, long j6, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.count = 1L;
        this.type = Integer.valueOf(MissCallType.VIDEO.getValue());
        this.source = MissCallSource.COLD_START.getValue();
        this.uid = Long.valueOf(j);
        this.secUid = secUid;
        this.count = j2;
        this.type = Integer.valueOf(i);
        this.callTime = j3;
        this.lastActiveTime = j4;
        this.bizType = i2;
        this.roomId = j5;
        this.conversationShortId = j6;
        this.source = i3;
        this.needCheckIsMemberInConversation = z;
    }
}
