package com.ss.android.ugc.aweme.live.livehostimpl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class Status {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Status[] $VALUES;
    public static final Status CONNECTED;
    public static final Status CONNECTING;
    public static final Status DISCONNECTED;
    public static final Status FAILED;

    public static EnumEntries<Status> getEntries() {
        return $ENTRIES;
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }

    static {
        Status status = new Status("CONNECTING", 0);
        CONNECTING = status;
        Status status2 = new Status("CONNECTED", 1);
        CONNECTED = status2;
        Status status3 = new Status("DISCONNECTED", 2);
        DISCONNECTED = status3;
        Status status4 = new Status("FAILED", 3);
        FAILED = status4;
        Status[] statusArr = {status, status2, status3, status4};
        $VALUES = statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public Status(String str, int i) {
    }
}
