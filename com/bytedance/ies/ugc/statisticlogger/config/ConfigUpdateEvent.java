package com.bytedance.ies.ugc.statisticlogger.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ConfigUpdateEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConfigUpdateEvent[] $VALUES;
    public static final ConfigUpdateEvent Local;
    public static final ConfigUpdateEvent Remote;

    public static EnumEntries<ConfigUpdateEvent> getEntries() {
        return $ENTRIES;
    }

    public static ConfigUpdateEvent[] values() {
        return (ConfigUpdateEvent[]) $VALUES.clone();
    }

    static {
        ConfigUpdateEvent configUpdateEvent = new ConfigUpdateEvent("Local", 0);
        Local = configUpdateEvent;
        ConfigUpdateEvent configUpdateEvent2 = new ConfigUpdateEvent("Remote", 1);
        Remote = configUpdateEvent2;
        ConfigUpdateEvent[] configUpdateEventArr = {configUpdateEvent, configUpdateEvent2};
        $VALUES = configUpdateEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(configUpdateEventArr);
    }

    public static ConfigUpdateEvent valueOf(String str) {
        return (ConfigUpdateEvent) Enum.valueOf(ConfigUpdateEvent.class, str);
    }

    public ConfigUpdateEvent(String str, int i) {
    }
}
