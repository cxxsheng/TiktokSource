package com.ss.android.ugc.aweme.trade.goods.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class IconDisplayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconDisplayType[] $VALUES;
    public static final IconDisplayType NORMAL;
    public static final IconDisplayType SHOW_ALL_IN_X_SCREEN;
    public static final IconDisplayType SHOW_NOTHING_IN_X_SCREEN;
    public static final IconDisplayType SHOW_SHARE_IN_X_SCREEN;

    public static EnumEntries<IconDisplayType> getEntries() {
        return $ENTRIES;
    }

    public static IconDisplayType[] values() {
        return (IconDisplayType[]) $VALUES.clone();
    }

    static {
        IconDisplayType iconDisplayType = new IconDisplayType("NORMAL", 0);
        NORMAL = iconDisplayType;
        IconDisplayType iconDisplayType2 = new IconDisplayType("SHOW_NOTHING_IN_X_SCREEN", 1);
        SHOW_NOTHING_IN_X_SCREEN = iconDisplayType2;
        IconDisplayType iconDisplayType3 = new IconDisplayType("SHOW_SHARE_IN_X_SCREEN", 2);
        SHOW_SHARE_IN_X_SCREEN = iconDisplayType3;
        IconDisplayType iconDisplayType4 = new IconDisplayType("SHOW_ALL_IN_X_SCREEN", 3);
        SHOW_ALL_IN_X_SCREEN = iconDisplayType4;
        IconDisplayType[] iconDisplayTypeArr = {iconDisplayType, iconDisplayType2, iconDisplayType3, iconDisplayType4};
        $VALUES = iconDisplayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconDisplayTypeArr);
    }

    public static IconDisplayType valueOf(String str) {
        return (IconDisplayType) Enum.valueOf(IconDisplayType.class, str);
    }

    public IconDisplayType(String str, int i) {
    }
}
