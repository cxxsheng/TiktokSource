package com.bytedance.android.livesdkapi.depend.message;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class GetDressPageListMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GetDressPageListMode[] $VALUES;
    public static final GetDressPageListMode LIST_MODE_FULL;
    public static final GetDressPageListMode LIST_MODE_PREVIEW;
    public static final GetDressPageListMode LIST_MODE_UNKNOWN;
    public final int value;

    public static EnumEntries<GetDressPageListMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GetDressPageListMode[] values() {
        return (GetDressPageListMode[]) $VALUES.clone();
    }

    static {
        GetDressPageListMode getDressPageListMode = new GetDressPageListMode("LIST_MODE_UNKNOWN", 0, 0);
        LIST_MODE_UNKNOWN = getDressPageListMode;
        GetDressPageListMode getDressPageListMode2 = new GetDressPageListMode("LIST_MODE_PREVIEW", 1, 1);
        LIST_MODE_PREVIEW = getDressPageListMode2;
        GetDressPageListMode getDressPageListMode3 = new GetDressPageListMode("LIST_MODE_FULL", 2, 2);
        LIST_MODE_FULL = getDressPageListMode3;
        GetDressPageListMode[] getDressPageListModeArr = {getDressPageListMode, getDressPageListMode2, getDressPageListMode3};
        $VALUES = getDressPageListModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(getDressPageListModeArr);
    }

    public static GetDressPageListMode valueOf(String str) {
        return (GetDressPageListMode) Enum.valueOf(GetDressPageListMode.class, str);
    }

    public GetDressPageListMode(String str, int i, int i2) {
        this.value = i2;
    }
}
