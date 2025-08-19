package com.ss.android.ugc.aweme.frontier.ws.model;

import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class WsConnectState {
    public final ConnectEvent connectEvent;
    public final JSONObject connectJson;

    public final WsConnectState copy(ConnectEvent connectEvent, JSONObject jSONObject) {
        return new WsConnectState(connectEvent, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WsConnectState)) {
            return false;
        }
        WsConnectState wsConnectState = (WsConnectState) obj;
        return Intrinsics.areEqual(this.connectEvent, wsConnectState.connectEvent) && Intrinsics.areEqual(this.connectJson, wsConnectState.connectJson);
    }

    public int hashCode() {
        ConnectEvent connectEvent = this.connectEvent;
        int iHashCode = (connectEvent == null ? 0 : connectEvent.hashCode()) * 31;
        JSONObject jSONObject = this.connectJson;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WsConnectState(connectEvent=");
        sb.append(this.connectEvent);
        sb.append(", connectJson=");
        sb.append(this.connectJson);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ConnectEvent getConnectEvent() {
        return this.connectEvent;
    }

    public final JSONObject getConnectJson() {
        return this.connectJson;
    }

    public WsConnectState(ConnectEvent connectEvent, JSONObject jSONObject) {
        this.connectEvent = connectEvent;
        this.connectJson = jSONObject;
    }
}
