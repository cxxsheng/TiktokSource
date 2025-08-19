package com.ss.android.ugc.aweme.c2recommend.experiment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class FilterPolicy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterPolicy[] $VALUES;
    public static final FilterPolicy FILTER_POLICY_IGNORE_FIRST;
    public static final FilterPolicy FILTER_POLICY_IMMEDIATE;
    public static final FilterPolicy FILTER_POLICY_MAX;
    public static final FilterPolicy FILTER_POLICY_NONE;
    public final int policy;

    public static EnumEntries<FilterPolicy> getEntries() {
        return $ENTRIES;
    }

    public final int getPolicy() {
        return this.policy;
    }

    public static FilterPolicy[] values() {
        return (FilterPolicy[]) $VALUES.clone();
    }

    static {
        FilterPolicy filterPolicy = new FilterPolicy("FILTER_POLICY_NONE", 0, 0);
        FILTER_POLICY_NONE = filterPolicy;
        FilterPolicy filterPolicy2 = new FilterPolicy("FILTER_POLICY_IMMEDIATE", 1, 1);
        FILTER_POLICY_IMMEDIATE = filterPolicy2;
        FilterPolicy filterPolicy3 = new FilterPolicy("FILTER_POLICY_IGNORE_FIRST", 2, 2);
        FILTER_POLICY_IGNORE_FIRST = filterPolicy3;
        FilterPolicy filterPolicy4 = new FilterPolicy("FILTER_POLICY_MAX", 3, 3);
        FILTER_POLICY_MAX = filterPolicy4;
        FilterPolicy[] filterPolicyArr = {filterPolicy, filterPolicy2, filterPolicy3, filterPolicy4};
        $VALUES = filterPolicyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterPolicyArr);
    }

    public static FilterPolicy valueOf(String str) {
        return (FilterPolicy) Enum.valueOf(FilterPolicy.class, str);
    }

    public FilterPolicy(String str, int i, int i2) {
        this.policy = i2;
    }
}
