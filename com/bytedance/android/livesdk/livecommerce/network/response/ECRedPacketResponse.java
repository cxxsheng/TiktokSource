package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.android.ec.model.ECApiData;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes13.dex */
public final class ECRedPacketResponse extends ECApiData implements Serializable {

    @SerializedName("expire_duration")
    public Long expireDuration;

    @SerializedName("redpack")
    public RedPacket redPacket;

    @SerializedName("redpack_overlap")
    public int redPacketOverlap;

    @SerializedName("server_time")
    public Long serverTime;

    public final Long getExpireDuration() {
        return this.expireDuration;
    }

    public final RedPacket getRedPacket() {
        return this.redPacket;
    }

    public final int getRedPacketOverlap() {
        return this.redPacketOverlap;
    }

    public final Long getServerTime() {
        return this.serverTime;
    }

    public final void setExpireDuration(Long l) {
        this.expireDuration = l;
    }

    public final void setRedPacket(RedPacket redPacket) {
        this.redPacket = redPacket;
    }

    public final void setRedPacketOverlap(int i) {
        this.redPacketOverlap = i;
    }

    public final void setServerTime(Long l) {
        this.serverTime = l;
    }
}
