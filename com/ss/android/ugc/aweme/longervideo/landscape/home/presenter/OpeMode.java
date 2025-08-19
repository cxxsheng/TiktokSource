package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class OpeMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpeMode[] $VALUES;
    public static final OpeMode ADD;
    public static final OpeMode NOTHING;
    public static final OpeMode SET;
    public final int value;

    public static EnumEntries<OpeMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OpeMode[] values() {
        return (OpeMode[]) $VALUES.clone();
    }

    static {
        OpeMode opeMode = new OpeMode("NOTHING", 0, 0);
        NOTHING = opeMode;
        OpeMode opeMode2 = new OpeMode("SET", 1, 1);
        SET = opeMode2;
        OpeMode opeMode3 = new OpeMode("ADD", 2, 2);
        ADD = opeMode3;
        OpeMode[] opeModeArr = {opeMode, opeMode2, opeMode3};
        $VALUES = opeModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(opeModeArr);
    }

    public static OpeMode valueOf(String str) {
        return (OpeMode) Enum.valueOf(OpeMode.class, str);
    }

    public OpeMode(String str, int i, int i2) {
        this.value = i2;
    }
}
