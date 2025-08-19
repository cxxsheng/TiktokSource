package com.ss.android.ugc.aweme.local_test.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes.dex */
public final class NearbyDebugLogConstant {
    public static final NearbyDebugLogConstant INSTANCE = new NearbyDebugLogConstant();

    public static final class Event {
        public static final Event INSTANCE = new Event();
    }

    public static final class Location {
        public static final Location INSTANCE = new Location();
    }

    public static final class LogTagOffline {
        public static final LogTagOffline INSTANCE = new LogTagOffline();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LogGroup {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LogGroup[] $VALUES;
        public static final LogGroup GROUP_OFFLINE = new LogGroup("GROUP_OFFLINE", 0, "nearby_life_service_offline");
        public final String group;

        public static final /* synthetic */ LogGroup[] $values() {
            return new LogGroup[]{GROUP_OFFLINE};
        }

        public static EnumEntries<LogGroup> getEntries() {
            return $ENTRIES;
        }

        public final String getGroup() {
            return this.group;
        }

        public static LogGroup[] values() {
            return (LogGroup[]) $VALUES.clone();
        }

        static {
            LogGroup[] logGroupArr$values = $values();
            $VALUES = logGroupArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(logGroupArr$values);
        }

        public static LogGroup valueOf(String str) {
            return (LogGroup) Enum.valueOf(LogGroup.class, str);
        }

        public LogGroup(String str, int i, String str2) {
            this.group = str2;
        }
    }
}
