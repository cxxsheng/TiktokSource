package com.bytedance.android.service.manager.permission.boot;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class PushPermissionBootShowResult {
    public int resultCode;
    public String resultMsg;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resultCode:");
        sb.append(this.resultCode);
        sb.append(" resultMsg:");
        sb.append(this.resultMsg);
        return StringBuilderCache.release(sb);
    }
}
