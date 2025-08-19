package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.search;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchInfoConfigData {
    public final int keywordLengthLimit;
    public final int keywordSequenceSize;
    public final Set<String> keywordTabs;

    public final SearchInfoConfigData copy(int i, Set<String> set, int i2) {
        return new SearchInfoConfigData(i, set, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchInfoConfigData)) {
            return false;
        }
        SearchInfoConfigData searchInfoConfigData = (SearchInfoConfigData) obj;
        return this.keywordSequenceSize == searchInfoConfigData.keywordSequenceSize && Intrinsics.areEqual(this.keywordTabs, searchInfoConfigData.keywordTabs) && this.keywordLengthLimit == searchInfoConfigData.keywordLengthLimit;
    }

    public int hashCode() {
        int i = this.keywordSequenceSize * 31;
        Set<String> set = this.keywordTabs;
        return ((i + (set == null ? 0 : set.hashCode())) * 31) + this.keywordLengthLimit;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchInfoConfigData(keywordSequenceSize=");
        sb.append(this.keywordSequenceSize);
        sb.append(", keywordTabs=");
        sb.append(this.keywordTabs);
        sb.append(", keywordLengthLimit=");
        sb.append(this.keywordLengthLimit);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getKeywordLengthLimit() {
        return this.keywordLengthLimit;
    }

    public final int getKeywordSequenceSize() {
        return this.keywordSequenceSize;
    }

    public final Set<String> getKeywordTabs() {
        return this.keywordTabs;
    }

    public SearchInfoConfigData() {
        this(50, SetsKt__SetsKt.setOf((Object[]) new String[]{"trending_page", "search_result", "general_search"}), 50);
    }

    public SearchInfoConfigData(int i, Set<String> set, int i2) {
        this.keywordSequenceSize = i;
        this.keywordTabs = set;
        this.keywordLengthLimit = i2;
    }
}
