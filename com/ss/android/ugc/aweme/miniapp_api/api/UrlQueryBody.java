package com.ss.android.ugc.aweme.miniapp_api.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UrlQueryBody {

    @SerializedName("url")
    public String url;

    public final UrlQueryBody copy(String str) {
        return new UrlQueryBody(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UrlQueryBody) && Intrinsics.areEqual(this.url, ((UrlQueryBody) obj).url);
    }

    public int hashCode() {
        String str = this.url;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlQueryBody(url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getUrl() {
        return this.url;
    }

    public UrlQueryBody() {
        this("");
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public UrlQueryBody(String str) {
        this.url = str;
    }
}
