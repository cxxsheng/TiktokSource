package com.ss.android.ugc.aweme.trade.goods.net.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class Status {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Status[] $VALUES;
    public static final Status FAILURE;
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
        Status status2 = new Status("FAILURE", 1);
        FAILURE = status2;
        Status[] statusArr = {status, status2};
        $VALUES = statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public Status(String str, int i) {
    }
}
