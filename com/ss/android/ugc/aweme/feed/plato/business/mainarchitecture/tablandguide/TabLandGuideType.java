package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TabLandGuideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabLandGuideType[] $VALUES;
    public static final TabLandGuideType OtherTab2RecommendTab;
    public static final TabLandGuideType Recomment2OtherTab;
    public static final TabLandGuideType Unknown;

    public static EnumEntries<TabLandGuideType> getEntries() {
        return $ENTRIES;
    }

    public static TabLandGuideType[] values() {
        return (TabLandGuideType[]) $VALUES.clone();
    }

    static {
        TabLandGuideType tabLandGuideType = new TabLandGuideType("Unknown", 0);
        Unknown = tabLandGuideType;
        TabLandGuideType tabLandGuideType2 = new TabLandGuideType("Recomment2OtherTab", 1);
        Recomment2OtherTab = tabLandGuideType2;
        TabLandGuideType tabLandGuideType3 = new TabLandGuideType("OtherTab2RecommendTab", 2);
        OtherTab2RecommendTab = tabLandGuideType3;
        TabLandGuideType[] tabLandGuideTypeArr = {tabLandGuideType, tabLandGuideType2, tabLandGuideType3};
        $VALUES = tabLandGuideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabLandGuideTypeArr);
    }

    public static TabLandGuideType valueOf(String str) {
        return (TabLandGuideType) Enum.valueOf(TabLandGuideType.class, str);
    }

    public TabLandGuideType(String str, int i) {
    }
}
