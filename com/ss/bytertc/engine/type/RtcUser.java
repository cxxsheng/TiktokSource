package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.InternalRTCUser;

/* loaded from: classes8.dex */
public class RtcUser {
    public String metaData;
    public String userId;

    public RtcUser() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RtcUser{uid='");
        sb.append(this.userId);
        sb.append('\'');
        sb.append(", metaData='");
        sb.append(this.metaData);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RtcUser(InternalRTCUser internalRTCUser) {
        this.userId = internalRTCUser.userId;
        this.metaData = internalRTCUser.metaData;
    }
}
