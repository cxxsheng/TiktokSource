package com.bytedance.salamander.endlive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class ShowRecommendHeight {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowRecommendHeight[] $VALUES;
    public static final ShowRecommendHeight None;
    public static final ShowRecommendHeight OneLine;
    public static final ShowRecommendHeight TwoLine;
    public final long value;

    public static EnumEntries<ShowRecommendHeight> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static ShowRecommendHeight[] values() {
        return (ShowRecommendHeight[]) $VALUES.clone();
    }

    static {
        ShowRecommendHeight showRecommendHeight = new ShowRecommendHeight("None", 0, 0L);
        None = showRecommendHeight;
        ShowRecommendHeight showRecommendHeight2 = new ShowRecommendHeight("OneLine", 1, 1L);
        OneLine = showRecommendHeight2;
        ShowRecommendHeight showRecommendHeight3 = new ShowRecommendHeight("TwoLine", 2, 2L);
        TwoLine = showRecommendHeight3;
        ShowRecommendHeight[] showRecommendHeightArr = {showRecommendHeight, showRecommendHeight2, showRecommendHeight3};
        $VALUES = showRecommendHeightArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showRecommendHeightArr);
    }

    public static ShowRecommendHeight valueOf(String str) {
        return (ShowRecommendHeight) Enum.valueOf(ShowRecommendHeight.class, str);
    }

    public ShowRecommendHeight(String str, int i, long j) {
        this.value = j;
    }
}
