package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SafeInfoNoticeMsgHighlight {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("scheme")
    public final String scheme;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SafeInfoNoticeMsgHighlight)) {
            return false;
        }
        SafeInfoNoticeMsgHighlight safeInfoNoticeMsgHighlight = (SafeInfoNoticeMsgHighlight) obj;
        return Intrinsics.areEqual(this.content, safeInfoNoticeMsgHighlight.content) && Intrinsics.areEqual(this.scheme, safeInfoNoticeMsgHighlight.scheme);
    }

    public final int hashCode() {
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scheme;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SafeInfoNoticeMsgHighlight(content=");
        sb.append(this.content);
        sb.append(", scheme=");
        sb.append(this.scheme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SafeInfoNoticeMsgHighlight(String str, String str2) {
        this.content = str;
        this.scheme = str2;
    }
}
