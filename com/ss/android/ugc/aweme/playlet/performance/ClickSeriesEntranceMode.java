package com.ss.android.ugc.aweme.playlet.performance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ClickSeriesEntranceMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClickSeriesEntranceMode[] $VALUES;
    public static final ClickSeriesEntranceMode NATIVE;
    public static final ClickSeriesEntranceMode NONE;
    public static final ClickSeriesEntranceMode SCHEMA;
    public final int value;

    public static EnumEntries<ClickSeriesEntranceMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ClickSeriesEntranceMode[] values() {
        return (ClickSeriesEntranceMode[]) $VALUES.clone();
    }

    static {
        ClickSeriesEntranceMode clickSeriesEntranceMode = new ClickSeriesEntranceMode("NONE", 0, 0);
        NONE = clickSeriesEntranceMode;
        ClickSeriesEntranceMode clickSeriesEntranceMode2 = new ClickSeriesEntranceMode("NATIVE", 1, 1);
        NATIVE = clickSeriesEntranceMode2;
        ClickSeriesEntranceMode clickSeriesEntranceMode3 = new ClickSeriesEntranceMode("SCHEMA", 2, 2);
        SCHEMA = clickSeriesEntranceMode3;
        ClickSeriesEntranceMode[] clickSeriesEntranceModeArr = {clickSeriesEntranceMode, clickSeriesEntranceMode2, clickSeriesEntranceMode3};
        $VALUES = clickSeriesEntranceModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clickSeriesEntranceModeArr);
    }

    public static ClickSeriesEntranceMode valueOf(String str) {
        return (ClickSeriesEntranceMode) Enum.valueOf(ClickSeriesEntranceMode.class, str);
    }

    public ClickSeriesEntranceMode(String str, int i, int i2) {
        this.value = i2;
    }
}
