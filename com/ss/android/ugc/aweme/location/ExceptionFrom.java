package com.ss.android.ugc.aweme.location;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ExceptionFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExceptionFrom[] $VALUES;
    public static final ExceptionFrom AWEME_LOCATION;
    public static final ExceptionFrom LOCATION_SDK;
    public final String mobName;

    public static EnumEntries<ExceptionFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getMobName() {
        return this.mobName;
    }

    public static ExceptionFrom[] values() {
        return (ExceptionFrom[]) $VALUES.clone();
    }

    static {
        ExceptionFrom exceptionFrom = new ExceptionFrom("LOCATION_SDK", 0, "location_sdk");
        LOCATION_SDK = exceptionFrom;
        ExceptionFrom exceptionFrom2 = new ExceptionFrom("AWEME_LOCATION", 1, "aweme_location");
        AWEME_LOCATION = exceptionFrom2;
        ExceptionFrom[] exceptionFromArr = {exceptionFrom, exceptionFrom2};
        $VALUES = exceptionFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exceptionFromArr);
    }

    public static ExceptionFrom valueOf(String str) {
        return (ExceptionFrom) Enum.valueOf(ExceptionFrom.class, str);
    }

    public ExceptionFrom(String str, int i, String str2) {
        this.mobName = str2;
    }
}
