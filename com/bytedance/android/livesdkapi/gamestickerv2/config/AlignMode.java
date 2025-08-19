package com.bytedance.android.livesdkapi.gamestickerv2.config;

import X.C2179831ACs;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class AlignMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlignMode[] $VALUES;
    public static final C2179831ACs Companion;
    public static final AlignMode IM;
    public static final AlignMode SEI;
    public static final AlignMode UNKNOWN;
    public final String mode;

    public static EnumEntries<AlignMode> getEntries() {
        return $ENTRIES;
    }

    public final String getMode() {
        return this.mode;
    }

    public static AlignMode[] values() {
        return (AlignMode[]) $VALUES.clone();
    }

    static {
        AlignMode alignMode = new AlignMode("UNKNOWN", 0, "unknown");
        UNKNOWN = alignMode;
        AlignMode alignMode2 = new AlignMode("IM", 1, "im");
        IM = alignMode2;
        AlignMode alignMode3 = new AlignMode("SEI", 2, "sei");
        SEI = alignMode3;
        AlignMode[] alignModeArr = {alignMode, alignMode2, alignMode3};
        $VALUES = alignModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(alignModeArr);
        Companion = new C2179831ACs();
    }

    public static AlignMode valueOf(String str) {
        return (AlignMode) Enum.valueOf(AlignMode.class, str);
    }

    public AlignMode(String str, int i, String str2) {
        this.mode = str2;
    }
}
