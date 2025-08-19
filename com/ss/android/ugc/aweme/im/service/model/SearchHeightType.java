package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class SearchHeightType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchHeightType[] $VALUES;
    public static final SearchHeightType EXACT_51;
    public static final SearchHeightType HIGH;
    public static final SearchHeightType SHORT;
    public final int type;

    public static EnumEntries<SearchHeightType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SearchHeightType[] values() {
        return (SearchHeightType[]) $VALUES.clone();
    }

    static {
        SearchHeightType searchHeightType = new SearchHeightType("HIGH", 0, 0);
        HIGH = searchHeightType;
        SearchHeightType searchHeightType2 = new SearchHeightType("SHORT", 1, 1);
        SHORT = searchHeightType2;
        SearchHeightType searchHeightType3 = new SearchHeightType("EXACT_51", 2, 51);
        EXACT_51 = searchHeightType3;
        SearchHeightType[] searchHeightTypeArr = {searchHeightType, searchHeightType2, searchHeightType3};
        $VALUES = searchHeightTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchHeightTypeArr);
    }

    public static SearchHeightType valueOf(String str) {
        return (SearchHeightType) Enum.valueOf(SearchHeightType.class, str);
    }

    public SearchHeightType(String str, int i, int i2) {
        this.type = i2;
    }
}
