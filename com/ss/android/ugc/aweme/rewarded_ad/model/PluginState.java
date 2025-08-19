package com.ss.android.ugc.aweme.rewarded_ad.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PluginState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PluginState[] $VALUES;
    public static final PluginState LOAD_FAILED;
    public static final PluginState LOAD_SUCCESS;

    public static EnumEntries<PluginState> getEntries() {
        return $ENTRIES;
    }

    public static PluginState[] values() {
        return (PluginState[]) $VALUES.clone();
    }

    static {
        PluginState pluginState = new PluginState("LOAD_SUCCESS", 0);
        LOAD_SUCCESS = pluginState;
        PluginState pluginState2 = new PluginState("LOAD_FAILED", 1);
        LOAD_FAILED = pluginState2;
        PluginState[] pluginStateArr = {pluginState, pluginState2};
        $VALUES = pluginStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pluginStateArr);
    }

    public static PluginState valueOf(String str) {
        return (PluginState) Enum.valueOf(PluginState.class, str);
    }

    public PluginState(String str, int i) {
    }
}
