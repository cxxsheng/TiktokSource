package com.bytedance.scx.recorder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class RecorderEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecorderEvent[] $VALUES;
    public final String value;
    public static final RecorderEvent ON_V1_RECORD_START = new RecorderEvent("ON_V1_RECORD_START", 0, "ON_V1_RECORD_START");
    public static final RecorderEvent ON_V1_RECORD_STOP = new RecorderEvent("ON_V1_RECORD_STOP", 1, "ON_V1_RECORD_STOP");
    public static final RecorderEvent ON_V1_RECORD_RESUME = new RecorderEvent("ON_V1_RECORD_RESUME", 2, "ON_V1_RECORD_RESUME");
    public static final RecorderEvent ON_V2_RECORD_EVENT = new RecorderEvent("ON_V2_RECORD_EVENT", 3, "ON_V2_RECORD_EVENT");
    public static final RecorderEvent ON_CLOUD_RECORD_START = new RecorderEvent("ON_CLOUD_RECORD_START", 4, "ON_CLOUD_RECORD_START");
    public static final RecorderEvent ON_CLOUD_RECORD_STOP = new RecorderEvent("ON_CLOUD_RECORD_STOP", 5, "ON_CLOUD_RECORD_STOP");
    public static final RecorderEvent ON_CLOUD_RECORD_REACHED_MAX_TIME = new RecorderEvent("ON_CLOUD_RECORD_REACHED_MAX_TIME", 6, "ON_CLOUD_RECORD_REACHED_MAX_TIME");
    public static final RecorderEvent ON_CLOUD_RECORD_COMPLETED = new RecorderEvent("ON_CLOUD_RECORD_COMPLETED", 7, "ON_CLOUD_RECORD_COMPLETED");
    public static final RecorderEvent ON_CLOUD_DOWNLOAD_PREPARE = new RecorderEvent("ON_CLOUD_DOWNLOAD_PREPARE", 8, "ON_CLOUD_DOWNLOAD_PREPARE");
    public static final RecorderEvent ON_CLOUD_DOWNLOAD_START = new RecorderEvent("ON_CLOUD_DOWNLOAD_START", 9, "ON_CLOUD_DOWNLOAD_START");
    public static final RecorderEvent ON_CLOUD_DOWNLOAD_PROGRESS = new RecorderEvent("ON_CLOUD_DOWNLOAD_PROGRESS", 10, "ON_CLOUD_DOWNLOAD_PROGRESS");
    public static final RecorderEvent ON_CLOUD_DOWNLOAD_PAUSE = new RecorderEvent("ON_CLOUD_DOWNLOAD_PAUSE", 11, "ON_CLOUD_DOWNLOAD_PAUSE");
    public static final RecorderEvent ON_CLOUD_DOWNLOAD_SUCCESS = new RecorderEvent("ON_CLOUD_DOWNLOAD_SUCCESS", 12, "ON_CLOUD_DOWNLOAD_SUCCESS");
    public static final RecorderEvent ON_CLOUD_DOWNLOAD_FAILED = new RecorderEvent("ON_CLOUD_DOWNLOAD_FAILED", 13, "ON_CLOUD_DOWNLOAD_FAILED");
    public static final RecorderEvent ON_CLOUD_DOWNLOAD_RETRY = new RecorderEvent("ON_CLOUD_DOWNLOAD_RETRY", 14, "ON_CLOUD_DOWNLOAD_RETRY");
    public static final RecorderEvent ON_CLOUD_DOWNLOAD_RETRY_DELAY = new RecorderEvent("ON_CLOUD_DOWNLOAD_RETRY_DELAY", 15, "ON_CLOUD_DOWNLOAD_RETRY_DELAY");
    public static final RecorderEvent ON_CLOUD_DOWNLOAD_CANCEL = new RecorderEvent("ON_CLOUD_DOWNLOAD_CANCEL", 16, "ON_CLOUD_DOWNLOAD_CANCEL");

    public static final /* synthetic */ RecorderEvent[] $values() {
        return new RecorderEvent[]{ON_V1_RECORD_START, ON_V1_RECORD_STOP, ON_V1_RECORD_RESUME, ON_V2_RECORD_EVENT, ON_CLOUD_RECORD_START, ON_CLOUD_RECORD_STOP, ON_CLOUD_RECORD_REACHED_MAX_TIME, ON_CLOUD_RECORD_COMPLETED, ON_CLOUD_DOWNLOAD_PREPARE, ON_CLOUD_DOWNLOAD_START, ON_CLOUD_DOWNLOAD_PROGRESS, ON_CLOUD_DOWNLOAD_PAUSE, ON_CLOUD_DOWNLOAD_SUCCESS, ON_CLOUD_DOWNLOAD_FAILED, ON_CLOUD_DOWNLOAD_RETRY, ON_CLOUD_DOWNLOAD_RETRY_DELAY, ON_CLOUD_DOWNLOAD_CANCEL};
    }

    public static EnumEntries<RecorderEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RecorderEvent[] values() {
        return (RecorderEvent[]) $VALUES.clone();
    }

    static {
        RecorderEvent[] recorderEventArr$values = $values();
        $VALUES = recorderEventArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(recorderEventArr$values);
    }

    public static RecorderEvent valueOf(String str) {
        return (RecorderEvent) Enum.valueOf(RecorderEvent.class, str);
    }

    public RecorderEvent(String str, int i, String str2) {
        this.value = str2;
    }
}
