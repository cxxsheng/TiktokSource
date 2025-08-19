package com.ss.android.ugc.aweme.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Error {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Error[] $VALUES;
    public static final Error MORE_THAN_ONCE;
    public static final Error NOT_REACH;

    public static EnumEntries<Error> getEntries() {
        return $ENTRIES;
    }

    public static Error[] values() {
        return (Error[]) $VALUES.clone();
    }

    static {
        Error error = new Error("MORE_THAN_ONCE", 0);
        MORE_THAN_ONCE = error;
        Error error2 = new Error("NOT_REACH", 1);
        NOT_REACH = error2;
        Error[] errorArr = {error, error2};
        $VALUES = errorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorArr);
    }

    public static Error valueOf(String str) {
        return (Error) Enum.valueOf(Error.class, str);
    }

    public Error(String str, int i) {
    }
}
