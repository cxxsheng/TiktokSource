package com.ss.android.ugc.aweme.discover.tab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class HotTabColorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HotTabColorType[] $VALUES;
    public static final HotTabColorType DARK;
    public static final HotTabColorType LIGHT;
    public static final HotTabColorType LIGHT_WITH_PIC;

    public static EnumEntries<HotTabColorType> getEntries() {
        return $ENTRIES;
    }

    public static HotTabColorType[] values() {
        return (HotTabColorType[]) $VALUES.clone();
    }

    static {
        HotTabColorType hotTabColorType = new HotTabColorType("LIGHT", 0);
        LIGHT = hotTabColorType;
        HotTabColorType hotTabColorType2 = new HotTabColorType("LIGHT_WITH_PIC", 1);
        LIGHT_WITH_PIC = hotTabColorType2;
        HotTabColorType hotTabColorType3 = new HotTabColorType("DARK", 2);
        DARK = hotTabColorType3;
        HotTabColorType[] hotTabColorTypeArr = {hotTabColorType, hotTabColorType2, hotTabColorType3};
        $VALUES = hotTabColorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hotTabColorTypeArr);
    }

    public static HotTabColorType valueOf(String str) {
        return (HotTabColorType) Enum.valueOf(HotTabColorType.class, str);
    }

    public HotTabColorType(String str, int i) {
    }
}
