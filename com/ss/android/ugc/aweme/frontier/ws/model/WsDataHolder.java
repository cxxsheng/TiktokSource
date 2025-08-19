package com.ss.android.ugc.aweme.frontier.ws.model;

import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class WsDataHolder {
    public final long receiveDataFromIpcTs;
    public final long startDispatchTs;
    public final WsChannelMsg wsChannelMsg;

    private Object[] getObjects() {
        return new Object[]{this.wsChannelMsg, Long.valueOf(this.startDispatchTs), Long.valueOf(this.receiveDataFromIpcTs)};
    }

    public final WsDataHolder copy(WsChannelMsg wsChannelMsg, long j, long j2) {
        Intrinsics.checkNotNullParameter(wsChannelMsg, "wsChannelMsg");
        return new WsDataHolder(wsChannelMsg, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WsDataHolder) {
            return CheckNpe.checkEqual(((WsDataHolder) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("WsDataHolder:%s,%s,%s", getObjects());
    }

    public final long getReceiveDataFromIpcTs() {
        return this.receiveDataFromIpcTs;
    }

    public final long getStartDispatchTs() {
        return this.startDispatchTs;
    }

    public final WsChannelMsg getWsChannelMsg() {
        return this.wsChannelMsg;
    }

    public WsDataHolder(WsChannelMsg wsChannelMsg, long j, long j2) {
        Intrinsics.checkNotNullParameter(wsChannelMsg, "wsChannelMsg");
        this.wsChannelMsg = wsChannelMsg;
        this.startDispatchTs = j;
        this.receiveDataFromIpcTs = j2;
    }
}
