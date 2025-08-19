package com.ss.android.ugc.aweme.resize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class MinResizeMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MinResizeMode[] $VALUES;
    public static final MinResizeMode NONE;
    public static final MinResizeMode SCALE_UP_MINSIZE;
    public static final MinResizeMode SCALE_UP_TARGETSIZE;
    public final int value;

    public static EnumEntries<MinResizeMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MinResizeMode[] values() {
        return (MinResizeMode[]) $VALUES.clone();
    }

    static {
        MinResizeMode minResizeMode = new MinResizeMode("NONE", 0, 1);
        NONE = minResizeMode;
        MinResizeMode minResizeMode2 = new MinResizeMode("SCALE_UP_MINSIZE", 1, 2);
        SCALE_UP_MINSIZE = minResizeMode2;
        MinResizeMode minResizeMode3 = new MinResizeMode("SCALE_UP_TARGETSIZE", 2, 3);
        SCALE_UP_TARGETSIZE = minResizeMode3;
        MinResizeMode[] minResizeModeArr = {minResizeMode, minResizeMode2, minResizeMode3};
        $VALUES = minResizeModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(minResizeModeArr);
    }

    public static MinResizeMode valueOf(String str) {
        return (MinResizeMode) Enum.valueOf(MinResizeMode.class, str);
    }

    public MinResizeMode(String str, int i, int i2) {
        this.value = i2;
    }
}
