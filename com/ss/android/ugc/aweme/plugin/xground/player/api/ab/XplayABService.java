package com.ss.android.ugc.aweme.plugin.xground.player.api.ab;

import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes35.dex */
public interface XplayABService {
    void LIZ(String str, String str2, String str3);

    Map<String, Object> LIZIZ(ConfigType configType, List<String> list, Map<String, String> map);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ConfigType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ConfigType[] $VALUES;
        public static final ConfigType MIDDLEWARE;
        public static final ConfigType RTC;

        public static EnumEntries<ConfigType> getEntries() {
            return $ENTRIES;
        }

        public static ConfigType[] values() {
            return (ConfigType[]) $VALUES.clone();
        }

        static {
            ConfigType configType = new ConfigType("RTC", 0);
            RTC = configType;
            ConfigType configType2 = new ConfigType("MIDDLEWARE", 1);
            MIDDLEWARE = configType2;
            ConfigType[] configTypeArr = {configType, configType2};
            $VALUES = configTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(configTypeArr);
        }

        public static ConfigType valueOf(String str) {
            return (ConfigType) Enum.valueOf(ConfigType.class, str);
        }

        public ConfigType(String str, int i) {
        }
    }
}
