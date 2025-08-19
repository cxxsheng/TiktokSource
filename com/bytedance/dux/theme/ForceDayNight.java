package com.bytedance.dux.theme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ForceDayNight {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ForceDayNight[] $VALUES;
    public static final ForceDayNight DARK;
    public static final ForceDayNight LIGHT;
    public static final ForceDayNight NONE;
    public final int attrValue;

    public static EnumEntries<ForceDayNight> getEntries() {
        return $ENTRIES;
    }

    public final int getAttrValue() {
        return this.attrValue;
    }

    public static ForceDayNight[] values() {
        return (ForceDayNight[]) $VALUES.clone();
    }

    static {
        ForceDayNight forceDayNight = new ForceDayNight("NONE", 0, 0);
        NONE = forceDayNight;
        ForceDayNight forceDayNight2 = new ForceDayNight("LIGHT", 1, 1);
        LIGHT = forceDayNight2;
        ForceDayNight forceDayNight3 = new ForceDayNight("DARK", 2, 2);
        DARK = forceDayNight3;
        ForceDayNight[] forceDayNightArr = {forceDayNight, forceDayNight2, forceDayNight3};
        $VALUES = forceDayNightArr;
        $ENTRIES = EnumEntriesKt.enumEntries(forceDayNightArr);
    }

    public static ForceDayNight valueOf(String str) {
        return (ForceDayNight) Enum.valueOf(ForceDayNight.class, str);
    }

    public ForceDayNight(String str, int i, int i2) {
        this.attrValue = i2;
    }
}
