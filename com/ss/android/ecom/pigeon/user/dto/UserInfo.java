package com.ss.android.ecom.pigeon.user.dto;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public final class UserInfo {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;

    public final String getAvatar() {
        return this.LIZIZ;
    }

    public final long getUserId() {
        return this.LIZJ;
    }

    public final String getUserName() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfo(userName=");
        sb.append(this.LIZ);
        sb.append(", avatar=");
        sb.append(this.LIZIZ);
        sb.append(", userId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
