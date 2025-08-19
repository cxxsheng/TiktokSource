package com.bytedance.android.livesdkapi.gamestickerv2.config;

import X.C2179301AAr;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class LogEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LogEvent[] $VALUES;
    public static final LogEvent CG_INTERACTION;
    public static final C2179301AAr Companion;
    public static final LogEvent GAME_RECORD;
    public static final LogEvent UNKNOWN;
    public final String event;

    public static EnumEntries<LogEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getEvent() {
        return this.event;
    }

    public static LogEvent[] values() {
        return (LogEvent[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1AAr] */
    static {
        LogEvent logEvent = new LogEvent("UNKNOWN", 0, "unknown");
        UNKNOWN = logEvent;
        LogEvent logEvent2 = new LogEvent("CG_INTERACTION", 1, "cg_interaction");
        CG_INTERACTION = logEvent2;
        LogEvent logEvent3 = new LogEvent("GAME_RECORD", 2, "game_record");
        GAME_RECORD = logEvent3;
        LogEvent[] logEventArr = {logEvent, logEvent2, logEvent3};
        $VALUES = logEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(logEventArr);
        Companion = new Object() { // from class: X.1AAr
        };
    }

    public static LogEvent valueOf(String str) {
        return (LogEvent) Enum.valueOf(LogEvent.class, str);
    }

    public LogEvent(String str, int i, String str2) {
        this.event = str2;
    }
}
