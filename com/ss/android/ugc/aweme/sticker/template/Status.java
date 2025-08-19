package com.ss.android.ugc.aweme.sticker.template;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class Status {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Status[] $VALUES;
    public static final Status APPLY_FAIL;
    public static final Status APPLY_START;
    public static final Status APPLY_SUCCESS;
    public static final Status CLIENT_APPLY_SUCCESS;
    public static final Status CLIENT_REMOVE_SUCCESS;
    public static final Status PREPROCESS_CANCEL;
    public static final Status PREPROCESS_FAIL;
    public static final Status PREPROCESS_START;
    public static final Status PREPROCESS_SUCCESS;
    public static final Status PREPROCESS_TIMEOUT;
    public static final Status REMOVE_START;
    public static final Status REMOVE_SUCCESS;
    public static final Status TASK_AIGC_FAIL;
    public static final Status TASK_AIGC_START;
    public static final Status TASK_AIGC_SUCCESS;
    public static final Status TASK_START;

    public static EnumEntries<Status> getEntries() {
        return $ENTRIES;
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }

    static {
        Status status = new Status("TASK_START", 0);
        TASK_START = status;
        Status status2 = new Status("TASK_AIGC_START", 1);
        TASK_AIGC_START = status2;
        Status status3 = new Status("TASK_AIGC_SUCCESS", 2);
        TASK_AIGC_SUCCESS = status3;
        Status status4 = new Status("TASK_AIGC_FAIL", 3);
        TASK_AIGC_FAIL = status4;
        Status status5 = new Status("PREPROCESS_START", 4);
        PREPROCESS_START = status5;
        Status status6 = new Status("PREPROCESS_TIMEOUT", 5);
        PREPROCESS_TIMEOUT = status6;
        Status status7 = new Status("PREPROCESS_SUCCESS", 6);
        PREPROCESS_SUCCESS = status7;
        Status status8 = new Status("PREPROCESS_FAIL", 7);
        PREPROCESS_FAIL = status8;
        Status status9 = new Status("PREPROCESS_CANCEL", 8);
        PREPROCESS_CANCEL = status9;
        Status status10 = new Status("APPLY_START", 9);
        APPLY_START = status10;
        Status status11 = new Status("APPLY_SUCCESS", 10);
        APPLY_SUCCESS = status11;
        Status status12 = new Status("APPLY_FAIL", 11);
        APPLY_FAIL = status12;
        Status status13 = new Status("REMOVE_START", 12);
        REMOVE_START = status13;
        Status status14 = new Status("REMOVE_SUCCESS", 13);
        REMOVE_SUCCESS = status14;
        Status status15 = new Status("CLIENT_APPLY_SUCCESS", 14);
        CLIENT_APPLY_SUCCESS = status15;
        Status status16 = new Status("CLIENT_REMOVE_SUCCESS", 15);
        CLIENT_REMOVE_SUCCESS = status16;
        Status[] statusArr = {status, status2, status3, status4, status5, status6, status7, status8, status9, status10, status11, status12, status13, status14, status15, status16};
        $VALUES = statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public Status(String str, int i) {
    }
}
