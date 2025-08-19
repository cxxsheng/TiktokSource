package com.ss.android.ugc.aweme.detail.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VerificationFilter {

    @SerializedName("aweme_id")
    public final String awemeId;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final int reason;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerificationFilter)) {
            return false;
        }
        VerificationFilter verificationFilter = (VerificationFilter) obj;
        return Intrinsics.areEqual(this.awemeId, verificationFilter.awemeId) && this.reason == verificationFilter.reason;
    }

    public final int hashCode() {
        String str = this.awemeId;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.reason;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerificationFilter(awemeId=");
        sb.append(this.awemeId);
        sb.append(", reason=");
        sb.append(this.reason);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.awemeId;
    }

    public final int LIZIZ() {
        return this.reason;
    }

    public VerificationFilter() {
        this(null, 0);
    }

    public VerificationFilter(String str, int i) {
        this.awemeId = str;
        this.reason = i;
    }
}
