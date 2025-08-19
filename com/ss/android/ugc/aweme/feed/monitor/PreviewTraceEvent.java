package com.ss.android.ugc.aweme.feed.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class PreviewTraceEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewTraceEvent[] $VALUES;
    public static final PreviewTraceEvent ENTER_ROOM;
    public static final PreviewTraceEvent FOLLOW_EVENT;
    public static final PreviewTraceEvent INVALID_ROOM;
    public static final PreviewTraceEvent JSON_PARSE_ERROR;
    public static final PreviewTraceEvent OTHER_EXCEPTION;
    public static final PreviewTraceEvent PLAYER_SIZE_ERROR;
    public static final PreviewTraceEvent VIEWHOLDER_NOT_MATCH;
    public final String type;

    public static EnumEntries<PreviewTraceEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static PreviewTraceEvent[] values() {
        return (PreviewTraceEvent[]) $VALUES.clone();
    }

    static {
        PreviewTraceEvent previewTraceEvent = new PreviewTraceEvent("INVALID_ROOM", 0, "invalid_room");
        INVALID_ROOM = previewTraceEvent;
        PreviewTraceEvent previewTraceEvent2 = new PreviewTraceEvent("ENTER_ROOM", 1, "enter_room");
        ENTER_ROOM = previewTraceEvent2;
        PreviewTraceEvent previewTraceEvent3 = new PreviewTraceEvent("PLAYER_SIZE_ERROR", 2, "player_size_error");
        PLAYER_SIZE_ERROR = previewTraceEvent3;
        PreviewTraceEvent previewTraceEvent4 = new PreviewTraceEvent("VIEWHOLDER_NOT_MATCH", 3, "viewholder_not_match");
        VIEWHOLDER_NOT_MATCH = previewTraceEvent4;
        PreviewTraceEvent previewTraceEvent5 = new PreviewTraceEvent("FOLLOW_EVENT", 4, "follow_event");
        FOLLOW_EVENT = previewTraceEvent5;
        PreviewTraceEvent previewTraceEvent6 = new PreviewTraceEvent("JSON_PARSE_ERROR", 5, "json_parse_error");
        JSON_PARSE_ERROR = previewTraceEvent6;
        PreviewTraceEvent previewTraceEvent7 = new PreviewTraceEvent("OTHER_EXCEPTION", 6, "other_exception");
        OTHER_EXCEPTION = previewTraceEvent7;
        PreviewTraceEvent[] previewTraceEventArr = {previewTraceEvent, previewTraceEvent2, previewTraceEvent3, previewTraceEvent4, previewTraceEvent5, previewTraceEvent6, previewTraceEvent7};
        $VALUES = previewTraceEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewTraceEventArr);
    }

    public static PreviewTraceEvent valueOf(String str) {
        return (PreviewTraceEvent) Enum.valueOf(PreviewTraceEvent.class, str);
    }

    public PreviewTraceEvent(String str, int i, String str2) {
        this.type = str2;
    }
}
