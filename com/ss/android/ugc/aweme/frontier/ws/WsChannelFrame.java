package com.ss.android.ugc.aweme.frontier.ws;

import X.C155W;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class WsChannelFrame implements C155W {
    public final WsChannelMsg wsChannelMsg;

    public final WsChannelMsg getWsChannelMsg() {
        return this.wsChannelMsg;
    }

    @Override // X.C155W
    public int getMethod() {
        return this.wsChannelMsg.getMethod();
    }

    public long getSeqId() {
        return this.wsChannelMsg.getSeqId();
    }

    @Override // X.C155W
    public int getService() {
        return this.wsChannelMsg.getService();
    }

    @Override // X.C155W
    public byte[] getPayload() {
        byte[] payload = this.wsChannelMsg.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        return payload;
    }

    @Override // X.C155W
    public String getPayloadEncoding() {
        String payloadEncoding = this.wsChannelMsg.getPayloadEncoding();
        Intrinsics.checkNotNullExpressionValue(payloadEncoding, "getPayloadEncoding(...)");
        return payloadEncoding;
    }

    @Override // X.C155W
    public String getPayloadType() {
        String payloadType = this.wsChannelMsg.getPayloadType();
        Intrinsics.checkNotNullExpressionValue(payloadType, "getPayloadType(...)");
        return payloadType;
    }

    public Map<String, String> getMsgHeaders() {
        HashMap map = new HashMap();
        List<WsChannelMsg.MsgHeader> msgHeaders = this.wsChannelMsg.getMsgHeaders();
        if (msgHeaders != null) {
            for (WsChannelMsg.MsgHeader msgHeader : msgHeaders) {
                map.put(msgHeader.getKey(), msgHeader.getValue());
            }
        }
        return map;
    }

    public WsChannelFrame(WsChannelMsg wsChannelMsg) {
        Intrinsics.checkNotNullParameter(wsChannelMsg, "wsChannelMsg");
        this.wsChannelMsg = wsChannelMsg;
    }
}
