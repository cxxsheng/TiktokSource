package com.bytedance.android.livesdkapi.minigame;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class StreamErrorExtra implements Serializable {
    public final int errorCode;
    public final Exception exception;

    public final StreamErrorExtra copy(int i, Exception exc) {
        return new StreamErrorExtra(i, exc);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreamErrorExtra)) {
            return false;
        }
        StreamErrorExtra streamErrorExtra = (StreamErrorExtra) obj;
        return this.errorCode == streamErrorExtra.errorCode && Intrinsics.areEqual(this.exception, streamErrorExtra.exception);
    }

    public int hashCode() {
        int i = this.errorCode * 31;
        Exception exc = this.exception;
        return i + (exc == null ? 0 : exc.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamErrorExtra(errorCode=");
        sb.append(this.errorCode);
        sb.append(", exception=");
        sb.append(this.exception);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final Exception getException() {
        return this.exception;
    }

    public StreamErrorExtra() {
        this(0, null);
    }

    public StreamErrorExtra(int i, Exception exc) {
        this.errorCode = i;
        this.exception = exc;
    }
}
