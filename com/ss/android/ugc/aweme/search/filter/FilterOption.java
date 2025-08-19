package com.ss.android.ugc.aweme.search.filter;

import X.C899910ZBy;
import com.bytedance.common.profilesdk.ProfileManager;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class FilterOption implements Serializable {
    public static final C899910ZBy Companion = new Object() { // from class: X.0ZBy
    };
    public final String filterDurationDefault;
    public boolean isCleaningUpAllFilter;
    public boolean isFilterSearch;
    public final Map<String, String> mFilterSettings;
    public final String publishTimeDefault;
    public final String sortTypeDefault;

    public final Map<String, String> getAllSettings() {
        return this.mFilterSettings;
    }

    public final Map<String, String> getOptions() {
        return this.mFilterSettings;
    }

    public final boolean isCleaningUpAllFilter() {
        return this.isCleaningUpAllFilter;
    }

    public final boolean isFilterSearch() {
        return this.isFilterSearch;
    }

    public final void clear() {
        this.mFilterSettings.clear();
    }

    public FilterOption() {
        this("0", "0", "");
    }

    public final boolean contentTypeSelect() {
        return !Intrinsics.areEqual(getOption("content_type"), "0");
    }

    public final boolean filterDurationSelect() {
        return !Intrinsics.areEqual(getOption("filter_duration"), "");
    }

    public final boolean followedUserSelected() {
        return Intrinsics.areEqual(getOption("search_range"), "3");
    }

    public final JSONObject getFilterSelected() {
        Map<String, String> map = this.mFilterSettings;
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        return new JSONObject(map);
    }

    public final boolean searchRangeSelected() {
        return !Intrinsics.areEqual(getOption("search_range"), "0");
    }

    public final boolean unViewedRangeSelect() {
        return Intrinsics.areEqual(getOption("search_range"), "2");
    }

    public final boolean viewedRangeSelect() {
        return Intrinsics.areEqual(getOption("search_range"), ProfileManager.VERSION);
    }

    public final void reset() {
        clear();
        putOption("sort_type", this.sortTypeDefault);
        putOption("publish_time", this.publishTimeDefault);
        putOption("filter_duration", this.filterDurationDefault);
        this.isFilterSearch = false;
        this.isCleaningUpAllFilter = false;
    }

    public final FilterOption copy() {
        FilterOption filterOption = new FilterOption(this.sortTypeDefault, this.publishTimeDefault, this.filterDurationDefault);
        filterOption.isFilterSearch = this.isFilterSearch;
        filterOption.isCleaningUpAllFilter = this.isCleaningUpAllFilter;
        for (String str : this.mFilterSettings.keySet()) {
            String str2 = this.mFilterSettings.get(str);
            if (str2 != null) {
                filterOption.putOption(str, str2);
            }
        }
        return filterOption;
    }

    public final boolean hasSelection() {
        for (String str : this.mFilterSettings.values()) {
            if (!Intrinsics.areEqual(str, "0") && !Intrinsics.areEqual(str, "")) {
                return true;
            }
        }
        return false;
    }

    public final void setCleaningUpAllFilter(boolean z) {
        this.isCleaningUpAllFilter = z;
    }

    public final void setFilterSearch(boolean z) {
        this.isFilterSearch = z;
    }

    public final String getOption(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = this.mFilterSettings.get(key);
        if (str == null) {
            return "0";
        }
        return str;
    }

    public final void putOption(String key, String option) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(option, "option");
        this.mFilterSettings.put(key, option);
    }

    public final String getOption(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        String str2 = this.mFilterSettings.get(key);
        if (str2 != null) {
            return str2;
        }
        return str;
    }

    public FilterOption(String sortTypeDefault, String publishTimeDefault, String filterDurationDefault) {
        Intrinsics.checkNotNullParameter(sortTypeDefault, "sortTypeDefault");
        Intrinsics.checkNotNullParameter(publishTimeDefault, "publishTimeDefault");
        Intrinsics.checkNotNullParameter(filterDurationDefault, "filterDurationDefault");
        this.sortTypeDefault = sortTypeDefault;
        this.publishTimeDefault = publishTimeDefault;
        this.filterDurationDefault = filterDurationDefault;
        this.mFilterSettings = new LinkedHashMap();
        putOption("sort_type", sortTypeDefault);
        putOption("publish_time", publishTimeDefault);
        putOption("filter_duration", filterDurationDefault);
    }
}
