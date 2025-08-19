package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class InternalRTCUser {
    public String metaData;
    public String userId;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InternalRtcUser{userId='");
        sb.append(this.userId);
        sb.append('\'');
        sb.append(", metaData='");
        sb.append(this.metaData);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public InternalRTCUser(String str, String str2) {
        this.userId = str;
        this.metaData = str2;
    }

    public static InternalRTCUser create(String str, String str2) {
        return new InternalRTCUser(str, str2);
    }
}
