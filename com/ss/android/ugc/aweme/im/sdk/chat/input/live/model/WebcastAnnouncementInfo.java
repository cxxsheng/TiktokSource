package com.ss.android.ugc.aweme.im.sdk.chat.input.live.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class WebcastAnnouncementInfo implements Serializable {
    public transient long a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("remind_info")
    public final RemindInfo remindInfo;

    @SerializedName("subscribe_info")
    public SubscribeInfo subscribeInfo;

    @SerializedName("announcement_id")
    public Long announcementId = 0L;

    @SerializedName("schedule_time")
    public Long scheduleTime = 0L;

    @SerializedName("can_send")
    public final Integer canSend = 0;

    public final Long getAnnouncementId() {
        return this.announcementId;
    }

    public final Integer getCanSend() {
        return this.canSend;
    }

    public final String getContent() {
        return this.content;
    }

    public final long getMsgId() {
        return this.a;
    }

    public final RemindInfo getRemindInfo() {
        return this.remindInfo;
    }

    public final SubscribeInfo getSubscribeInfo() {
        return this.subscribeInfo;
    }

    public final Long getScheduleTime() {
        Long l = this.scheduleTime;
        if (l == null || Long.valueOf(l.longValue()) == null) {
            return null;
        }
        return Long.valueOf(l.longValue() * 1000);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{announcement_id:");
        sb.append(this.announcementId);
        sb.append(", content:");
        sb.append(this.content);
        sb.append(", schedule_time:");
        sb.append(getScheduleTime());
        sb.append(", subscribe_info:");
        sb.append(this.subscribeInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setAnnouncementId(Long l) {
        this.announcementId = l;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setMsgId(long j) {
        this.a = j;
    }

    public final void setSubscribeInfo(SubscribeInfo subscribeInfo) {
        this.subscribeInfo = subscribeInfo;
    }

    public final void setScheduleTime(Long l) {
        Long lValueOf = null;
        if (l != null && Long.valueOf(l.longValue()) != null) {
            lValueOf = Long.valueOf(l.longValue() / 1000);
        }
        this.scheduleTime = lValueOf;
    }
}
