package com.bytedance.ies.ugc.aweme.hangout.feed.bean;

import X.C03UG;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TopResource implements Serializable {
    public static final C03UG Companion = new Object() { // from class: X.03UG
    };
    public static final TopResource EMPTY = new TopResource(null);

    @SerializedName("search_bar")
    public final SearchBar searchBar;

    public final TopResource copy(SearchBar searchBar) {
        return new TopResource(searchBar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TopResource) && Intrinsics.areEqual(this.searchBar, ((TopResource) obj).searchBar);
    }

    public int hashCode() {
        SearchBar searchBar = this.searchBar;
        if (searchBar == null) {
            return 0;
        }
        return searchBar.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopResource(searchBar=");
        sb.append(this.searchBar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SearchBar getSearchBar() {
        return this.searchBar;
    }

    public TopResource() {
        this(null);
    }

    public TopResource(SearchBar searchBar) {
        this.searchBar = searchBar;
    }
}
