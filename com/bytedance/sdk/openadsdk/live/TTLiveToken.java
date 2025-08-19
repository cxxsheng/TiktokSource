package com.bytedance.sdk.openadsdk.live;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes3.dex */
public class TTLiveToken implements Serializable {
    public String accessToken;
    public long expireAt;
    public String name;
    public String openId;
    public String refreshToken;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTLiveToken{accessToken='");
        sb.append(this.accessToken);
        sb.append('\'');
        sb.append(", openId='");
        sb.append(this.openId);
        sb.append('\'');
        sb.append(", expireAt=");
        sb.append(this.expireAt);
        sb.append(", refreshToken='");
        sb.append(this.refreshToken);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public TTLiveToken(String str, String str2, String str3, long j, String str4) {
        this.name = str;
        this.accessToken = str2;
        this.openId = str3;
        this.expireAt = j;
        this.refreshToken = str4;
    }
}
