package com.bytedance.android.shopping.store.mall.follows;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ThemeStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ThemeStatus[] $VALUES;
    public static final ThemeStatus BIG_SALE_DARK;
    public static final ThemeStatus BIG_SALE_LIGHT;
    public static final ThemeStatus COMMON_DARK;
    public static final ThemeStatus COMMON_LIGHT;
    public final int value;

    public static EnumEntries<ThemeStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ThemeStatus[] values() {
        return (ThemeStatus[]) $VALUES.clone();
    }

    static {
        ThemeStatus themeStatus = new ThemeStatus("COMMON_LIGHT", 0, 0);
        COMMON_LIGHT = themeStatus;
        ThemeStatus themeStatus2 = new ThemeStatus("BIG_SALE_LIGHT", 1, 1);
        BIG_SALE_LIGHT = themeStatus2;
        ThemeStatus themeStatus3 = new ThemeStatus("BIG_SALE_DARK", 2, 2);
        BIG_SALE_DARK = themeStatus3;
        ThemeStatus themeStatus4 = new ThemeStatus("COMMON_DARK", 3, 3);
        COMMON_DARK = themeStatus4;
        ThemeStatus[] themeStatusArr = {themeStatus, themeStatus2, themeStatus3, themeStatus4};
        $VALUES = themeStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(themeStatusArr);
    }

    public static ThemeStatus valueOf(String str) {
        return (ThemeStatus) Enum.valueOf(ThemeStatus.class, str);
    }

    public ThemeStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
