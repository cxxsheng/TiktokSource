package com.ss.android.ugc.aweme.api.mainframe;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class STATUS {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ STATUS[] $VALUES;
    public static final STATUS FAILED;
    public static final STATUS START;
    public static final STATUS SUCCESS;
    public final String status;

    public static EnumEntries<STATUS> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static STATUS[] values() {
        return (STATUS[]) $VALUES.clone();
    }

    static {
        STATUS status = new STATUS("START", 0, "start");
        START = status;
        STATUS status2 = new STATUS("SUCCESS", 1, "success");
        SUCCESS = status2;
        STATUS status3 = new STATUS("FAILED", 2, "failed");
        FAILED = status3;
        STATUS[] statusArr = {status, status2, status3};
        $VALUES = statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
    }

    public static STATUS valueOf(String str) {
        return (STATUS) Enum.valueOf(STATUS.class, str);
    }

    public STATUS(String str, int i, String str2) {
        this.status = str2;
    }
}
