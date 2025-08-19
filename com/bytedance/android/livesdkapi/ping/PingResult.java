package com.bytedance.android.livesdkapi.ping;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class PingResult {

    @SerializedName("mosaic_status")
    public int mosaicStatus;

    @SerializedName("next_ping")
    public long nextPingInterval;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("room_status")
    public int roomStatus;

    public int getMosaicStatus() {
        return this.mosaicStatus;
    }

    public long getNextPingInterval() {
        return this.nextPingInterval;
    }

    public long getRoomId() {
        return this.roomId;
    }

    public int getRoomStatus() {
        return this.roomStatus;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PingResult{roomStatus=");
        sb.append(this.roomStatus);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", mosaicStatus=");
        sb.append(this.mosaicStatus);
        sb.append(", nextPingInterval=");
        sb.append(this.nextPingInterval);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setMosaicStatus(int i) {
        this.mosaicStatus = i;
    }

    public void setRoomId(long j) {
        this.roomId = j;
    }

    public void setRoomStatus(int i) {
        this.roomStatus = i;
    }
}
