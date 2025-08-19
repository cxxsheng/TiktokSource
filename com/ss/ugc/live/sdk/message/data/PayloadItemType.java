package com.ss.ugc.live.sdk.message.data;

/* loaded from: classes44.dex */
public enum PayloadItemType {
    PAYLOAD_TYPE_CLOSE("close"),
    PAYLOAD_TYPE_ACK("ack"),
    PAYLOAD_TYPE_MSG("msg"),
    PAYLOAD_TYPE_HEARTBEAT("hb"),
    PAYLOAD_TYPE_HOST_ACK("frontier_ack"),
    PAYLOAD_TYPE_UPLINK("uplink_im_gateway"),
    PAYLOAD_TYPE_UMGW("umgw"),
    PAYLOAD_TYPE_RECONNECT("reconnect"),
    PAYLOAD_TYPE_UNKNOW("unknow");

    public final String type;

    public final String getType() {
        return this.type;
    }

    PayloadItemType(String str) {
        this.type = str;
    }
}
