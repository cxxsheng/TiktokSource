package com.ss.android.ugc.aweme.xtab.newtab.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Status {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Status[] $VALUES;
    public static final Status DATA_ERROR;
    public static final Status DATA_FINISH;
    public static final Status DEFAULT_STATUS;
    public static final Status REVISIT_ERROR;
    public static final Status REVISIT_FINISH;
    public final String des;

    public static EnumEntries<Status> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }

    static {
        Status status = new Status("DEFAULT_STATUS", 0, "default");
        DEFAULT_STATUS = status;
        Status status2 = new Status("DATA_FINISH", 1, "data_finish");
        DATA_FINISH = status2;
        Status status3 = new Status("REVISIT_FINISH", 2, "revisit_finish");
        REVISIT_FINISH = status3;
        Status status4 = new Status("DATA_ERROR", 3, "data_error");
        DATA_ERROR = status4;
        Status status5 = new Status("REVISIT_ERROR", 4, "revisit_error");
        REVISIT_ERROR = status5;
        Status[] statusArr = {status, status2, status3, status4, status5};
        $VALUES = statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public Status(String str, int i, String str2) {
        this.des = str2;
    }
}
