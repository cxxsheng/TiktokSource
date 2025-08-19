package com.bytedance.router.net;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes23.dex */
public class NetResponse {
    public int errorCode = -1;
    public String content = "";

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[errorCode: ");
        sb.append(this.errorCode);
        sb.append(", content:");
        sb.append(this.content);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }
}
