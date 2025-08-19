package com.bytedance.android.livesdkapi.gamestickerv2.config;

import X.C903390ZPi;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class SizeMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SizeMode[] $VALUES;
    public static final SizeMode AUTO;
    public static final C903390ZPi Companion;
    public static final SizeMode FIXED;
    public static final SizeMode UNKNOWN;
    public final String mode;

    public static EnumEntries<SizeMode> getEntries() {
        return $ENTRIES;
    }

    public final String getMode() {
        return this.mode;
    }

    public static SizeMode[] values() {
        return (SizeMode[]) $VALUES.clone();
    }

    static {
        SizeMode sizeMode = new SizeMode("UNKNOWN", 0, "unknown");
        UNKNOWN = sizeMode;
        SizeMode sizeMode2 = new SizeMode("FIXED", 1, "fixed");
        FIXED = sizeMode2;
        SizeMode sizeMode3 = new SizeMode("AUTO", 2, "auto");
        AUTO = sizeMode3;
        SizeMode[] sizeModeArr = {sizeMode, sizeMode2, sizeMode3};
        $VALUES = sizeModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sizeModeArr);
        Companion = new C903390ZPi();
    }

    public static SizeMode valueOf(String str) {
        return (SizeMode) Enum.valueOf(SizeMode.class, str);
    }

    public SizeMode(String str, int i, String str2) {
        this.mode = str2;
    }
}
