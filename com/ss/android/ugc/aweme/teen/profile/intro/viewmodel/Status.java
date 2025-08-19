package com.ss.android.ugc.aweme.teen.profile.intro.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Status {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Status[] $VALUES;
    public static final Status NETWORK_ERR;
    public static final Status READY;
    public static final Status REQUESTING;
    public static final Status RESP_ERR;
    public static final Status SUCCESS;

    public static EnumEntries<Status> getEntries() {
        return $ENTRIES;
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }

    static {
        Status status = new Status("SUCCESS", 0);
        SUCCESS = status;
        Status status2 = new Status("RESP_ERR", 1);
        RESP_ERR = status2;
        Status status3 = new Status("NETWORK_ERR", 2);
        NETWORK_ERR = status3;
        Status status4 = new Status("READY", 3);
        READY = status4;
        Status status5 = new Status("REQUESTING", 4);
        REQUESTING = status5;
        Status[] statusArr = {status, status2, status3, status4, status5};
        $VALUES = statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public Status(String str, int i) {
    }
}
