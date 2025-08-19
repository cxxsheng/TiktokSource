package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SafeInfoNoticeMsgArgs {

    @SerializedName("mobile")
    public final String mobile;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SafeInfoNoticeMsgArgs) && Intrinsics.areEqual(this.mobile, ((SafeInfoNoticeMsgArgs) obj).mobile);
    }

    public final int hashCode() {
        String str = this.mobile;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SafeInfoNoticeMsgArgs(mobile=");
        sb.append(this.mobile);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SafeInfoNoticeMsgArgs(String str) {
        this.mobile = str;
    }
}
