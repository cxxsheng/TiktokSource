package com.ss.android.ugc.aweme.feed.panel.digg;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DoubleClickResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DoubleClickResult[] $VALUES;
    public static final DoubleClickResult BindFail;
    public static final DoubleClickResult GeckoFail;
    public static final DoubleClickResult Success;
    public final String result;

    public static EnumEntries<DoubleClickResult> getEntries() {
        return $ENTRIES;
    }

    public final String getResult() {
        return this.result;
    }

    public static DoubleClickResult[] values() {
        return (DoubleClickResult[]) $VALUES.clone();
    }

    static {
        DoubleClickResult doubleClickResult = new DoubleClickResult("Success", 0, "");
        Success = doubleClickResult;
        DoubleClickResult doubleClickResult2 = new DoubleClickResult("GeckoFail", 1, "gecko_fail");
        GeckoFail = doubleClickResult2;
        DoubleClickResult doubleClickResult3 = new DoubleClickResult("BindFail", 2, "bind_fail");
        BindFail = doubleClickResult3;
        DoubleClickResult[] doubleClickResultArr = {doubleClickResult, doubleClickResult2, doubleClickResult3};
        $VALUES = doubleClickResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(doubleClickResultArr);
    }

    public static DoubleClickResult valueOf(String str) {
        return (DoubleClickResult) Enum.valueOf(DoubleClickResult.class, str);
    }

    public DoubleClickResult(String str, int i, String str2) {
        this.result = str2;
    }
}
