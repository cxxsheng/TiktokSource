package com.ss.android.ugc.aweme.feed.anchor.base;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes16.dex */
public final class LiveReverseExtra implements Serializable {

    @SerializedName("appointment_id")
    public final long appointmentId;

    @SerializedName("live_start_time")
    public final long liveStartTime;

    @SerializedName("live_start_time_str")
    public final String liveStartTimeStr = "";

    @SerializedName("room_id")
    public final long roomId;

    @SerializedName("status")
    public final int status;

    @SerializedName("sticker_owner_uid")
    public final long stickerOwnerId;

    @SerializedName("subscribe")
    public boolean subscribe;

    @SerializedName("subscribe_total")
    public long subscribrTotle;

    public final long getAppointmentId() {
        return this.appointmentId;
    }

    public final long getLiveStartTime() {
        return this.liveStartTime;
    }

    public final String getLiveStartTimeStr() {
        return this.liveStartTimeStr;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getStickerOwnerId() {
        return this.stickerOwnerId;
    }

    public final boolean getSubscribe() {
        return this.subscribe;
    }

    public final long getSubscribrTotle() {
        return this.subscribrTotle;
    }

    public final void setSubscribe(boolean z) {
        this.subscribe = z;
    }

    public final void setSubscribrTotle(long j) {
        this.subscribrTotle = j;
    }
}
