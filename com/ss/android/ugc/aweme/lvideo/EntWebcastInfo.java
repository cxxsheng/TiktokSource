package com.ss.android.ugc.aweme.lvideo;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.utils.LiveStringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes16.dex */
public final class EntWebcastInfo {

    @SerializedName("appointment_id")
    public Long appointmentId;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("is_appointment")
    public boolean isAppointment;

    @SerializedName("is_vs")
    public boolean isVs;

    @SerializedName("room_raw_data")
    @JsonAdapter(LiveStringJsonAdapterFactory.class)
    public Room liveRoom;

    @SerializedName("live_start_time")
    public Long liveStartTime;

    @SerializedName("live_status")
    public Long liveStatus;

    @SerializedName("paid_right")
    public Long paidRight;

    @SerializedName("paid_type")
    public long paidType;

    @SerializedName("parent_ticket_id")
    public Long parentTicketId;

    @SerializedName("episode_raw_data")
    @JsonAdapter(LiveStringJsonAdapterFactory.class)
    public Episode replayEpisode;

    @SerializedName("start_time_text")
    public String startTimeText;

    @SerializedName("ticket_id")
    public Long ticketId;

    @SerializedName("ticket_schema")
    public String ticketSchema;

    @SerializedName("ticket_text")
    public String ticketText;

    @SerializedName("user_id")
    public Long userId;

    public final Long getAppointmentId() {
        return this.appointmentId;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final Room getLiveRoom() {
        return this.liveRoom;
    }

    public final Long getLiveStartTime() {
        return this.liveStartTime;
    }

    public final Long getLiveStatus() {
        return this.liveStatus;
    }

    public final Long getPaidRight() {
        return this.paidRight;
    }

    public final long getPaidType() {
        return this.paidType;
    }

    public final Long getParentTicketId() {
        return this.parentTicketId;
    }

    public final Episode getReplayEpisode() {
        return this.replayEpisode;
    }

    public final String getStartTimeText() {
        return this.startTimeText;
    }

    public final Long getTicketId() {
        return this.ticketId;
    }

    public final String getTicketSchema() {
        return this.ticketSchema;
    }

    public final String getTicketText() {
        return this.ticketText;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final boolean isAppointment() {
        return this.isAppointment;
    }

    public final boolean isVs() {
        return this.isVs;
    }

    public final void mockHasRight() {
        this.paidRight = 1L;
    }

    public final boolean checkLiveNotStartStatus() {
        Long l = this.liveStatus;
        if (l != null && l.longValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean checkLivePlayingStatus() {
        Long l = this.liveStatus;
        if (l != null && l.longValue() == 2 && this.liveRoom != null) {
            return true;
        }
        return false;
    }

    public final boolean checkLiveReplayStatus() {
        Long l = this.liveStatus;
        if (l != null && l.longValue() == 3 && this.replayEpisode != null) {
            return true;
        }
        return false;
    }

    public final boolean hasRight() {
        Long l = this.paidRight;
        if (l != null && l.longValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean isPaidLive() {
        if (this.paidType == 1 && !TextUtils.isEmpty(this.ticketSchema)) {
            return true;
        }
        return false;
    }

    public final boolean isAvailable() {
        if (checkLiveNotStartStatus()) {
            if (isPaidLive()) {
                return true;
            }
            Long l = this.appointmentId;
            if (l != null && l.longValue() > 0) {
                return true;
            }
        }
        if (checkLivePlayingStatus() || checkLiveReplayStatus()) {
            return true;
        }
        return false;
    }

    public final void setAppointment(boolean z) {
        this.isAppointment = z;
    }

    public final void setAppointmentId(Long l) {
        this.appointmentId = l;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setLiveRoom(Room room) {
        this.liveRoom = room;
    }

    public final void setLiveStartTime(Long l) {
        this.liveStartTime = l;
    }

    public final void setLiveStatus(Long l) {
        this.liveStatus = l;
    }

    public final void setPaidRight(Long l) {
        this.paidRight = l;
    }

    public final void setPaidType(long j) {
        this.paidType = j;
    }

    public final void setParentTicketId(Long l) {
        this.parentTicketId = l;
    }

    public final void setReplayEpisode(Episode episode) {
        this.replayEpisode = episode;
    }

    public final void setStartTimeText(String str) {
        this.startTimeText = str;
    }

    public final void setTicketId(Long l) {
        this.ticketId = l;
    }

    public final void setTicketSchema(String str) {
        this.ticketSchema = str;
    }

    public final void setTicketText(String str) {
        this.ticketText = str;
    }

    public final void setUserId(Long l) {
        this.userId = l;
    }

    public final void setVs(boolean z) {
        this.isVs = z;
    }
}
