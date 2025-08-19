package com.ss.android.ugc.aweme.openplatform.listener;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class LOADINGTYPE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LOADINGTYPE[] $VALUES;
    public static final LOADINGTYPE DOUBLE_BALL;
    public static final LOADINGTYPE SPINNER_PROGRESS;

    public static EnumEntries<LOADINGTYPE> getEntries() {
        return $ENTRIES;
    }

    public static LOADINGTYPE[] values() {
        return (LOADINGTYPE[]) $VALUES.clone();
    }

    static {
        LOADINGTYPE loadingtype = new LOADINGTYPE("DOUBLE_BALL", 0);
        DOUBLE_BALL = loadingtype;
        LOADINGTYPE loadingtype2 = new LOADINGTYPE("SPINNER_PROGRESS", 1);
        SPINNER_PROGRESS = loadingtype2;
        LOADINGTYPE[] loadingtypeArr = {loadingtype, loadingtype2};
        $VALUES = loadingtypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadingtypeArr);
    }

    public static LOADINGTYPE valueOf(String str) {
        return (LOADINGTYPE) Enum.valueOf(LOADINGTYPE.class, str);
    }

    public LOADINGTYPE(String str, int i) {
    }
}
