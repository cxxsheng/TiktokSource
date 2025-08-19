package com.ss.android.ugc.aweme.poi.ocr.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Status {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Status[] $VALUES;
    public static final Status BACK_CLOSE;
    public static final Status ICON_CLOSE;
    public static final Status SUCCESS;
    public static final Status TIMEOUT_CLOSE;
    public final int value;

    public static EnumEntries<Status> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }

    static {
        Status status = new Status("SUCCESS", 0, 1);
        SUCCESS = status;
        Status status2 = new Status("ICON_CLOSE", 1, 2);
        ICON_CLOSE = status2;
        Status status3 = new Status("BACK_CLOSE", 2, 3);
        BACK_CLOSE = status3;
        Status status4 = new Status("TIMEOUT_CLOSE", 3, 4);
        TIMEOUT_CLOSE = status4;
        Status[] statusArr = {status, status2, status3, status4};
        $VALUES = statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public Status(String str, int i, int i2) {
        this.value = i2;
    }
}
