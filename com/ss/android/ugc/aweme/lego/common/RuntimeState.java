package com.ss.android.ugc.aweme.lego.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RuntimeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RuntimeState[] $VALUES;
    public static final RuntimeState COLD_BOOT_BEGIN = new RuntimeState("COLD_BOOT_BEGIN", 0);
    public static final RuntimeState COLD_BOOT_END = new RuntimeState("COLD_BOOT_END", 1);
    public static final RuntimeState COLD_BOOT_END_SHORT = new RuntimeState("COLD_BOOT_END_SHORT", 2);
    public static final RuntimeState COLD_BOOT_END_LONG = new RuntimeState("COLD_BOOT_END_LONG", 3);

    public static final /* synthetic */ RuntimeState[] $values() {
        return new RuntimeState[]{COLD_BOOT_BEGIN, COLD_BOOT_END, COLD_BOOT_END_SHORT, COLD_BOOT_END_LONG};
    }

    public static EnumEntries<RuntimeState> getEntries() {
        return $ENTRIES;
    }

    public static RuntimeState[] values() {
        return (RuntimeState[]) $VALUES.clone();
    }

    static {
        RuntimeState[] runtimeStateArr$values = $values();
        $VALUES = runtimeStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(runtimeStateArr$values);
    }

    public static RuntimeState valueOf(String str) {
        return (RuntimeState) Enum.valueOf(RuntimeState.class, str);
    }

    public RuntimeState(String str, int i) {
    }
}
