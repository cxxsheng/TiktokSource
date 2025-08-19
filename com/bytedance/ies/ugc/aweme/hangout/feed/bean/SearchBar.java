package com.bytedance.ies.ugc.aweme.hangout.feed.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchBar implements Serializable {

    @SerializedName("show_text")
    public final String showText;

    public final SearchBar copy(String str) {
        return new SearchBar(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchBar) && Intrinsics.areEqual(this.showText, ((SearchBar) obj).showText);
    }

    public int hashCode() {
        String str = this.showText;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchBar(showText=");
        sb.append(this.showText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getShowText() {
        return this.showText;
    }

    public SearchBar() {
        this(null);
    }

    public SearchBar(String str) {
        this.showText = str;
    }
}
