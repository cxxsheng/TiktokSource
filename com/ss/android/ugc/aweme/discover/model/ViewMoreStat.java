package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ViewMoreStat {

    @SerializedName("schema")
    public String scheme;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewMoreStat)) {
            return false;
        }
        ViewMoreStat viewMoreStat = (ViewMoreStat) obj;
        return Intrinsics.areEqual(this.title, viewMoreStat.title) && Intrinsics.areEqual(this.scheme, viewMoreStat.scheme);
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scheme;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewMoreStat(title=");
        sb.append(this.title);
        sb.append(", scheme=");
        sb.append(this.scheme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ViewMoreStat() {
        this("", "");
    }

    public ViewMoreStat(String str, String str2) {
        this.title = str;
        this.scheme = str2;
    }
}
