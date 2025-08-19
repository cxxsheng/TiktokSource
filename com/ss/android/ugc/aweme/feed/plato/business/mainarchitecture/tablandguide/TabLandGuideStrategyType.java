package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class TabLandGuideStrategyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabLandGuideStrategyType[] $VALUES;
    public static final TabLandGuideStrategyType Insert;
    public static final TabLandGuideStrategyType None;
    public static final TabLandGuideStrategyType Refresh;

    public static EnumEntries<TabLandGuideStrategyType> getEntries() {
        return $ENTRIES;
    }

    public static TabLandGuideStrategyType[] values() {
        return (TabLandGuideStrategyType[]) $VALUES.clone();
    }

    static {
        TabLandGuideStrategyType tabLandGuideStrategyType = new TabLandGuideStrategyType("None", 0);
        None = tabLandGuideStrategyType;
        TabLandGuideStrategyType tabLandGuideStrategyType2 = new TabLandGuideStrategyType("Insert", 1);
        Insert = tabLandGuideStrategyType2;
        TabLandGuideStrategyType tabLandGuideStrategyType3 = new TabLandGuideStrategyType("Refresh", 2);
        Refresh = tabLandGuideStrategyType3;
        TabLandGuideStrategyType[] tabLandGuideStrategyTypeArr = {tabLandGuideStrategyType, tabLandGuideStrategyType2, tabLandGuideStrategyType3};
        $VALUES = tabLandGuideStrategyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabLandGuideStrategyTypeArr);
    }

    public static TabLandGuideStrategyType valueOf(String str) {
        return (TabLandGuideStrategyType) Enum.valueOf(TabLandGuideStrategyType.class, str);
    }

    public TabLandGuideStrategyType(String str, int i) {
    }
}
