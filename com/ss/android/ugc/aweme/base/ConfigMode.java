package com.ss.android.ugc.aweme.base;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class ConfigMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConfigMode[] $VALUES;
    public static final ConfigMode BASIC_FUNCTION;
    public static final ConfigMode NORMAL;
    public static final ConfigMode TEEN;
    public final String value;

    public static EnumEntries<ConfigMode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ConfigMode[] values() {
        return (ConfigMode[]) $VALUES.clone();
    }

    static {
        ConfigMode configMode = new ConfigMode("NORMAL", 0, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = configMode;
        ConfigMode configMode2 = new ConfigMode("TEEN", 1, "teen");
        TEEN = configMode2;
        ConfigMode configMode3 = new ConfigMode("BASIC_FUNCTION", 2, "basic");
        BASIC_FUNCTION = configMode3;
        ConfigMode[] configModeArr = {configMode, configMode2, configMode3};
        $VALUES = configModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(configModeArr);
    }

    public static ConfigMode valueOf(String str) {
        return (ConfigMode) Enum.valueOf(ConfigMode.class, str);
    }

    public ConfigMode(String str, int i, String str2) {
        this.value = str2;
    }
}
