package com.ss.android.ugc.aweme.miniapp.entrance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class PluginType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PluginType[] $VALUES;
    public static final PluginType FULL;
    public static final PluginType START_UP;

    public static EnumEntries<PluginType> getEntries() {
        return $ENTRIES;
    }

    public static PluginType[] values() {
        return (PluginType[]) $VALUES.clone();
    }

    static {
        PluginType pluginType = new PluginType("START_UP", 0);
        START_UP = pluginType;
        PluginType pluginType2 = new PluginType("FULL", 1);
        FULL = pluginType2;
        PluginType[] pluginTypeArr = {pluginType, pluginType2};
        $VALUES = pluginTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pluginTypeArr);
    }

    public static PluginType valueOf(String str) {
        return (PluginType) Enum.valueOf(PluginType.class, str);
    }

    public PluginType(String str, int i) {
    }
}
