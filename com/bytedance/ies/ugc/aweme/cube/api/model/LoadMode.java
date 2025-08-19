package com.bytedance.ies.ugc.aweme.cube.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LoadMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadMode[] $VALUES;
    public static final LoadMode LOAD = new LoadMode("LOAD", 0);
    public static final LoadMode PRELOAD = new LoadMode("PRELOAD", 1);

    public static final /* synthetic */ LoadMode[] $values() {
        return new LoadMode[]{LOAD, PRELOAD};
    }

    public static EnumEntries<LoadMode> getEntries() {
        return $ENTRIES;
    }

    public static LoadMode[] values() {
        return (LoadMode[]) $VALUES.clone();
    }

    static {
        LoadMode[] loadModeArr$values = $values();
        $VALUES = loadModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(loadModeArr$values);
    }

    public static LoadMode valueOf(String str) {
        return (LoadMode) Enum.valueOf(LoadMode.class, str);
    }

    public LoadMode(String str, int i) {
    }
}
