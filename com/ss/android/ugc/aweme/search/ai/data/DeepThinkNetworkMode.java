package com.ss.android.ugc.aweme.search.ai.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DeepThinkNetworkMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeepThinkNetworkMode[] $VALUES;
    public static final DeepThinkNetworkMode FORCE_ALWAYS_CONNECT;
    public static final DeepThinkNetworkMode FORCE_NOT_CONNECT;
    public static final DeepThinkNetworkMode FORCE_SMART_CONNECT;
    public static final DeepThinkNetworkMode LOCAL;
    public final int value;

    public static EnumEntries<DeepThinkNetworkMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DeepThinkNetworkMode[] values() {
        return (DeepThinkNetworkMode[]) $VALUES.clone();
    }

    static {
        DeepThinkNetworkMode deepThinkNetworkMode = new DeepThinkNetworkMode("LOCAL", 0, -1);
        LOCAL = deepThinkNetworkMode;
        DeepThinkNetworkMode deepThinkNetworkMode2 = new DeepThinkNetworkMode("FORCE_SMART_CONNECT", 1, 0);
        FORCE_SMART_CONNECT = deepThinkNetworkMode2;
        DeepThinkNetworkMode deepThinkNetworkMode3 = new DeepThinkNetworkMode("FORCE_ALWAYS_CONNECT", 2, 1);
        FORCE_ALWAYS_CONNECT = deepThinkNetworkMode3;
        DeepThinkNetworkMode deepThinkNetworkMode4 = new DeepThinkNetworkMode("FORCE_NOT_CONNECT", 3, 2);
        FORCE_NOT_CONNECT = deepThinkNetworkMode4;
        DeepThinkNetworkMode[] deepThinkNetworkModeArr = {deepThinkNetworkMode, deepThinkNetworkMode2, deepThinkNetworkMode3, deepThinkNetworkMode4};
        $VALUES = deepThinkNetworkModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deepThinkNetworkModeArr);
    }

    public static DeepThinkNetworkMode valueOf(String str) {
        return (DeepThinkNetworkMode) Enum.valueOf(DeepThinkNetworkMode.class, str);
    }

    public DeepThinkNetworkMode(String str, int i, int i2) {
        this.value = i2;
    }
}
