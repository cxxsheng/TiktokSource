package com.ss.android.ugc.aweme.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SearchABTabSwitchConfig {

    @SerializedName("search_ab_tab_white")
    public final List<String> ecSearchHasTabOpen;

    @SerializedName("search_ab_tab_enable")
    public final boolean enable;

    public final SearchABTabSwitchConfig copy(boolean z, List<String> list) {
        return new SearchABTabSwitchConfig(z, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchABTabSwitchConfig)) {
            return false;
        }
        SearchABTabSwitchConfig searchABTabSwitchConfig = (SearchABTabSwitchConfig) obj;
        return this.enable == searchABTabSwitchConfig.enable && Intrinsics.areEqual(this.ecSearchHasTabOpen, searchABTabSwitchConfig.ecSearchHasTabOpen);
    }

    public int hashCode() {
        int i = (this.enable ? 1231 : 1237) * 31;
        List<String> list = this.ecSearchHasTabOpen;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchABTabSwitchConfig(enable=");
        sb.append(this.enable);
        sb.append(", ecSearchHasTabOpen=");
        sb.append(this.ecSearchHasTabOpen);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getEcSearchHasTabOpen() {
        return this.ecSearchHasTabOpen;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public SearchABTabSwitchConfig() {
        this(true, CollectionsKt__CollectionsKt.mutableListOf("xtab_homepage__homepage_top_tab.video_search_product_card__mallpage_search"));
    }

    public SearchABTabSwitchConfig(boolean z, List<String> list) {
        this.enable = z;
        this.ecSearchHasTabOpen = list;
    }
}
