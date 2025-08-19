package com.bytedance.android.xferrari.livecore.log;

import X.C1814560xD9;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes31.dex */
public interface ILiveCoreLogger {
    public static final C1814560xD9 Companion = new Object() { // from class: X.0xD9
    };

    void debug(String str, String str2);

    void error(String str, String str2, Throwable th);

    void info(String str, String str2);

    boolean isDebugModel();

    void write(Level level, String str, String str2, Throwable th);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Level {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Level[] $VALUES;
        public static final Level DEBUG;
        public static final Level ERROR;
        public static final Level INFO;

        public static EnumEntries<Level> getEntries() {
            return $ENTRIES;
        }

        public static Level[] values() {
            return (Level[]) $VALUES.clone();
        }

        static {
            Level level = new Level("DEBUG", 0);
            DEBUG = level;
            Level level2 = new Level("ERROR", 1);
            ERROR = level2;
            Level level3 = new Level("INFO", 2);
            INFO = level3;
            Level[] levelArr = {level, level2, level3};
            $VALUES = levelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(levelArr);
        }

        public static Level valueOf(String str) {
            return (Level) Enum.valueOf(Level.class, str);
        }

        public Level(String str, int i) {
        }
    }
}
