package com.ss.android.ugc.aweme.lego.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BootState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BootState[] $VALUES;
    public static final BootState COLD_BOOT_BEGIN = new BootState("COLD_BOOT_BEGIN", 0);
    public static final BootState COLD_BOOT_END = new BootState("COLD_BOOT_END", 1);
    public static final BootState HOT_BOOT_BEGIN = new BootState("HOT_BOOT_BEGIN", 2);
    public static final BootState HOT_BOOT_END = new BootState("HOT_BOOT_END", 3);

    public static final /* synthetic */ BootState[] $values() {
        return new BootState[]{COLD_BOOT_BEGIN, COLD_BOOT_END, HOT_BOOT_BEGIN, HOT_BOOT_END};
    }

    public static EnumEntries<BootState> getEntries() {
        return $ENTRIES;
    }

    public static BootState[] values() {
        return (BootState[]) $VALUES.clone();
    }

    static {
        BootState[] bootStateArr$values = $values();
        $VALUES = bootStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bootStateArr$values);
    }

    public static BootState valueOf(String str) {
        return (BootState) Enum.valueOf(BootState.class, str);
    }

    public BootState(String str, int i) {
    }
}
