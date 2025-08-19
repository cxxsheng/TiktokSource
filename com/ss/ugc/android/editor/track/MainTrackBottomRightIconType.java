package com.ss.ugc.android.editor.track;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class MainTrackBottomRightIconType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MainTrackBottomRightIconType[] $VALUES;
    public static final MainTrackBottomRightIconType ADJUST;
    public static final MainTrackBottomRightIconType FILTER;

    public static EnumEntries<MainTrackBottomRightIconType> getEntries() {
        return $ENTRIES;
    }

    public static MainTrackBottomRightIconType[] values() {
        return (MainTrackBottomRightIconType[]) $VALUES.clone();
    }

    static {
        MainTrackBottomRightIconType mainTrackBottomRightIconType = new MainTrackBottomRightIconType("FILTER", 0);
        FILTER = mainTrackBottomRightIconType;
        MainTrackBottomRightIconType mainTrackBottomRightIconType2 = new MainTrackBottomRightIconType("ADJUST", 1);
        ADJUST = mainTrackBottomRightIconType2;
        MainTrackBottomRightIconType[] mainTrackBottomRightIconTypeArr = {mainTrackBottomRightIconType, mainTrackBottomRightIconType2};
        $VALUES = mainTrackBottomRightIconTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mainTrackBottomRightIconTypeArr);
    }

    public static MainTrackBottomRightIconType valueOf(String str) {
        return (MainTrackBottomRightIconType) Enum.valueOf(MainTrackBottomRightIconType.class, str);
    }

    public MainTrackBottomRightIconType(String str, int i) {
    }
}
