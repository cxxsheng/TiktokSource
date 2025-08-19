package com.ss.android.ugc.aweme.live.goodsshelves.manager;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LiveLocalLifeApiException extends RuntimeException {
    public final int statusCode;
    public final String statusMsg;

    public final LiveLocalLifeApiException copy(int i, String str) {
        return new LiveLocalLifeApiException(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveLocalLifeApiException)) {
            return false;
        }
        LiveLocalLifeApiException liveLocalLifeApiException = (LiveLocalLifeApiException) obj;
        return this.statusCode == liveLocalLifeApiException.statusCode && Intrinsics.areEqual(this.statusMsg, liveLocalLifeApiException.statusMsg);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        return i + (str == null ? 0 : str.hashCode());
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveLocalLifeApiException(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public LiveLocalLifeApiException(int i, String str) {
        this.statusCode = i;
        this.statusMsg = str;
    }
}
