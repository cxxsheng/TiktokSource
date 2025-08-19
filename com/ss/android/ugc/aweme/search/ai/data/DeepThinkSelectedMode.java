package com.ss.android.ugc.aweme.search.ai.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DeepThinkSelectedMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeepThinkSelectedMode[] $VALUES;
    public static final DeepThinkSelectedMode FORCE_CLOSE;
    public static final DeepThinkSelectedMode FORCE_OPEN;
    public static final DeepThinkSelectedMode LOCAL;
    public final int value;

    public static EnumEntries<DeepThinkSelectedMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DeepThinkSelectedMode[] values() {
        return (DeepThinkSelectedMode[]) $VALUES.clone();
    }

    static {
        DeepThinkSelectedMode deepThinkSelectedMode = new DeepThinkSelectedMode("LOCAL", 0, -1);
        LOCAL = deepThinkSelectedMode;
        DeepThinkSelectedMode deepThinkSelectedMode2 = new DeepThinkSelectedMode("FORCE_CLOSE", 1, 0);
        FORCE_CLOSE = deepThinkSelectedMode2;
        DeepThinkSelectedMode deepThinkSelectedMode3 = new DeepThinkSelectedMode("FORCE_OPEN", 2, 1);
        FORCE_OPEN = deepThinkSelectedMode3;
        DeepThinkSelectedMode[] deepThinkSelectedModeArr = {deepThinkSelectedMode, deepThinkSelectedMode2, deepThinkSelectedMode3};
        $VALUES = deepThinkSelectedModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deepThinkSelectedModeArr);
    }

    public static DeepThinkSelectedMode valueOf(String str) {
        return (DeepThinkSelectedMode) Enum.valueOf(DeepThinkSelectedMode.class, str);
    }

    public DeepThinkSelectedMode(String str, int i, int i2) {
        this.value = i2;
    }
}
