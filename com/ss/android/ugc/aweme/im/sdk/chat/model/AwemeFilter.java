package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AwemeFilter {

    @SerializedName("aweme_id")
    public final String awemeId;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final int reason;

    public static final class Reason {
        public static final Reason INSTANCE = new Reason();
    }

    public final AwemeFilter copy(String str, int i) {
        return new AwemeFilter(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeFilter)) {
            return false;
        }
        AwemeFilter awemeFilter = (AwemeFilter) obj;
        return Intrinsics.areEqual(this.awemeId, awemeFilter.awemeId) && this.reason == awemeFilter.reason;
    }

    public int hashCode() {
        String str = this.awemeId;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.reason;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeFilter(awemeId=");
        sb.append(this.awemeId);
        sb.append(", reason=");
        sb.append(this.reason);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final int getReason() {
        return this.reason;
    }

    public AwemeFilter(String str, int i) {
        this.awemeId = str;
        this.reason = i;
    }
}
