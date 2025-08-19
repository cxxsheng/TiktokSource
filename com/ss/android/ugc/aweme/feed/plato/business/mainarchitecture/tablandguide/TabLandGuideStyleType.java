package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TabLandGuideStyleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabLandGuideStyleType[] $VALUES;
    public static final TabLandGuideStyleType Bubble;
    public static final TabLandGuideStyleType GuideMask;

    public static EnumEntries<TabLandGuideStyleType> getEntries() {
        return $ENTRIES;
    }

    public static TabLandGuideStyleType[] values() {
        return (TabLandGuideStyleType[]) $VALUES.clone();
    }

    static {
        TabLandGuideStyleType tabLandGuideStyleType = new TabLandGuideStyleType("GuideMask", 0);
        GuideMask = tabLandGuideStyleType;
        TabLandGuideStyleType tabLandGuideStyleType2 = new TabLandGuideStyleType("Bubble", 1);
        Bubble = tabLandGuideStyleType2;
        TabLandGuideStyleType[] tabLandGuideStyleTypeArr = {tabLandGuideStyleType, tabLandGuideStyleType2};
        $VALUES = tabLandGuideStyleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabLandGuideStyleTypeArr);
    }

    public static TabLandGuideStyleType valueOf(String str) {
        return (TabLandGuideStyleType) Enum.valueOf(TabLandGuideStyleType.class, str);
    }

    public TabLandGuideStyleType(String str, int i) {
    }
}
