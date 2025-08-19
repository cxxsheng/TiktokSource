package com.bytedance.android.livesdkapi.distribution.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ShieldMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShieldMode[] $VALUES;
    public static final ShieldMode BLACK;
    public static final ShieldMode NONE;
    public static final ShieldMode WHITE;

    public static EnumEntries<ShieldMode> getEntries() {
        return $ENTRIES;
    }

    public static ShieldMode[] values() {
        return (ShieldMode[]) $VALUES.clone();
    }

    static {
        ShieldMode shieldMode = new ShieldMode("NONE", 0);
        NONE = shieldMode;
        ShieldMode shieldMode2 = new ShieldMode("BLACK", 1);
        BLACK = shieldMode2;
        ShieldMode shieldMode3 = new ShieldMode("WHITE", 2);
        WHITE = shieldMode3;
        ShieldMode[] shieldModeArr = {shieldMode, shieldMode2, shieldMode3};
        $VALUES = shieldModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shieldModeArr);
    }

    public static ShieldMode valueOf(String str) {
        return (ShieldMode) Enum.valueOf(ShieldMode.class, str);
    }

    public ShieldMode(String str, int i) {
    }
}
