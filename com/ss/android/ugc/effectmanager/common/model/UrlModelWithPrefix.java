package com.ss.android.ugc.effectmanager.common.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UrlModelWithPrefix {
    public String uri;
    public final List<String> url_prefix;

    public final UrlModelWithPrefix copy(List<String> url_prefix, String str) {
        Intrinsics.checkNotNullParameter(url_prefix, "url_prefix");
        return new UrlModelWithPrefix(url_prefix, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlModelWithPrefix)) {
            return false;
        }
        UrlModelWithPrefix urlModelWithPrefix = (UrlModelWithPrefix) obj;
        return Intrinsics.areEqual(this.url_prefix, urlModelWithPrefix.url_prefix) && Intrinsics.areEqual(this.uri, urlModelWithPrefix.uri);
    }

    public int hashCode() {
        int iHashCode = this.url_prefix.hashCode() * 31;
        String str = this.uri;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlModelWithPrefix(url_prefix=");
        sb.append(this.url_prefix);
        sb.append(", uri=");
        sb.append((Object) this.uri);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    public UrlModelWithPrefix() {
        this(new ArrayList(), null);
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public UrlModelWithPrefix(List<String> url_prefix, String str) {
        Intrinsics.checkNotNullParameter(url_prefix, "url_prefix");
        this.url_prefix = url_prefix;
        this.uri = str;
    }
}
