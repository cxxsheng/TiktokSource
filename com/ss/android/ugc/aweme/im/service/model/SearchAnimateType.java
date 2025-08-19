package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SearchAnimateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchAnimateType[] $VALUES;
    public static final SearchAnimateType IN_PANEL;
    public static final SearchAnimateType PANEL;
    public final int type;

    public static EnumEntries<SearchAnimateType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SearchAnimateType[] values() {
        return (SearchAnimateType[]) $VALUES.clone();
    }

    static {
        SearchAnimateType searchAnimateType = new SearchAnimateType("PANEL", 0, 0);
        PANEL = searchAnimateType;
        SearchAnimateType searchAnimateType2 = new SearchAnimateType("IN_PANEL", 1, 1);
        IN_PANEL = searchAnimateType2;
        SearchAnimateType[] searchAnimateTypeArr = {searchAnimateType, searchAnimateType2};
        $VALUES = searchAnimateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchAnimateTypeArr);
    }

    public static SearchAnimateType valueOf(String str) {
        return (SearchAnimateType) Enum.valueOf(SearchAnimateType.class, str);
    }

    public SearchAnimateType(String str, int i, int i2) {
        this.type = i2;
    }
}
