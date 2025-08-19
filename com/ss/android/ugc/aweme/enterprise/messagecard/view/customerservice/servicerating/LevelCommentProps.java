package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.servicerating;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LevelCommentProps implements Serializable {

    @SerializedName("timeout")
    public final Long timeout;

    @SerializedName("timeout_toast")
    public final String timeoutToast;

    public final LevelCommentProps copy(Long l, String str) {
        return new LevelCommentProps(l, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LevelCommentProps)) {
            return false;
        }
        LevelCommentProps levelCommentProps = (LevelCommentProps) obj;
        return Intrinsics.areEqual(this.timeout, levelCommentProps.timeout) && Intrinsics.areEqual(this.timeoutToast, levelCommentProps.timeoutToast);
    }

    public int hashCode() {
        Long l = this.timeout;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.timeoutToast;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LevelCommentProps(timeout=");
        sb.append(this.timeout);
        sb.append(", timeoutToast=");
        sb.append(this.timeoutToast);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getTimeout() {
        return this.timeout;
    }

    public final String getTimeoutToast() {
        return this.timeoutToast;
    }

    public LevelCommentProps() {
        this(null, null);
    }

    public LevelCommentProps(Long l, String str) {
        this.timeout = l;
        this.timeoutToast = str;
    }
}
