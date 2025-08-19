package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class TabLandGuideDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabLandGuideDirection[] $VALUES;
    public static final TabLandGuideDirection Left;
    public static final TabLandGuideDirection Right;
    public static final TabLandGuideDirection UnKnow;

    public static EnumEntries<TabLandGuideDirection> getEntries() {
        return $ENTRIES;
    }

    public static TabLandGuideDirection[] values() {
        return (TabLandGuideDirection[]) $VALUES.clone();
    }

    static {
        TabLandGuideDirection tabLandGuideDirection = new TabLandGuideDirection("Left", 0);
        Left = tabLandGuideDirection;
        TabLandGuideDirection tabLandGuideDirection2 = new TabLandGuideDirection("Right", 1);
        Right = tabLandGuideDirection2;
        TabLandGuideDirection tabLandGuideDirection3 = new TabLandGuideDirection("UnKnow", 2);
        UnKnow = tabLandGuideDirection3;
        TabLandGuideDirection[] tabLandGuideDirectionArr = {tabLandGuideDirection, tabLandGuideDirection2, tabLandGuideDirection3};
        $VALUES = tabLandGuideDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabLandGuideDirectionArr);
    }

    public static TabLandGuideDirection valueOf(String str) {
        return (TabLandGuideDirection) Enum.valueOf(TabLandGuideDirection.class, str);
    }

    public TabLandGuideDirection(String str, int i) {
    }
}
