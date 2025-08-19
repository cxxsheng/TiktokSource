package com.minigame.merge.miniapp.business.udpsocket;

/* loaded from: classes40.dex */
public enum UdpSocketErrorType {
    INTERNAL_ERROR(21101, ""),
    CONNECT_BEFORE_BIND(21102, "connect socket udp not call bind"),
    SEND_BEFORE_BIND(21102, "send socket udp not call bind"),
    SEND_ERROR(21103, "Socket is already connected"),
    BIND_REPEATED(21104, "Cannot bind a socket more than once."),
    CONNECT_REPEATED(21104, "Cannot connect a socket more than once."),
    BIND_OCCUPIED(21105, "Address already in use"),
    ADDRESS_INVALID(21106, "nodename nor servname provided, or not known");

    public final String errMsg;
    public final long errNo;

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final long getErrNo() {
        return this.errNo;
    }

    UdpSocketErrorType(long j, String str) {
        this.errNo = j;
        this.errMsg = str;
    }
}
