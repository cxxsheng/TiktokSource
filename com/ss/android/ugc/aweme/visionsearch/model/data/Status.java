package com.ss.android.ugc.aweme.visionsearch.model.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class Status {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Status[] $VALUES;
    public static final Status Failed;
    public static final Status Loading;
    public static final Status Success;

    public static EnumEntries<Status> getEntries() {
        return $ENTRIES;
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }

    static {
        Status status = new Status("Success", 0);
        Success = status;
        Status status2 = new Status("Failed", 1);
        Failed = status2;
        Status status3 = new Status("Loading", 2);
        Loading = status3;
        Status[] statusArr = {status, status2, status3};
        $VALUES = statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public Status(String str, int i) {
    }
}
