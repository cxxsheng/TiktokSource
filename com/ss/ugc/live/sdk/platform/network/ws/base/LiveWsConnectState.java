package com.ss.ugc.live.sdk.platform.network.ws.base;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public enum LiveWsConnectState {
    CONNECTION_UNKNOWN(1),
    CONNECTING(2),
    CONNECT_FAILED(4),
    CONNECT_CLOSED(8),
    CONNECTED(16);

    public final int mTypeValue;

    public int getTypeValue() {
        return this.mTypeValue;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConnectionState{State=");
        sb.append(this.mTypeValue);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    LiveWsConnectState(int i) {
        this.mTypeValue = i;
    }
}
