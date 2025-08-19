package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class InterestGroupCardEntryCardData {

    @SerializedName("notice_type")
    public final String noticeType;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterestGroupCardEntryCardData) && Intrinsics.areEqual(this.noticeType, ((InterestGroupCardEntryCardData) obj).noticeType);
    }

    public final int hashCode() {
        String str = this.noticeType;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterestGroupCardEntryCardData(noticeType=");
        sb.append(this.noticeType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.noticeType;
    }

    public InterestGroupCardEntryCardData() {
        this(null);
    }

    public InterestGroupCardEntryCardData(String str) {
        this.noticeType = str;
    }
}
