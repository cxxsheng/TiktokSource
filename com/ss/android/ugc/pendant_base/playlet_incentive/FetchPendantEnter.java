package com.ss.android.ugc.pendant_base.playlet_incentive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FetchPendantEnter {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FetchPendantEnter[] $VALUES;
    public static final FetchPendantEnter FROM_ENTER_PLAYLET;
    public static final FetchPendantEnter FROM_SWITCH_SERIES;

    public static EnumEntries<FetchPendantEnter> getEntries() {
        return $ENTRIES;
    }

    public static FetchPendantEnter[] values() {
        return (FetchPendantEnter[]) $VALUES.clone();
    }

    static {
        FetchPendantEnter fetchPendantEnter = new FetchPendantEnter("FROM_SWITCH_SERIES", 0);
        FROM_SWITCH_SERIES = fetchPendantEnter;
        FetchPendantEnter fetchPendantEnter2 = new FetchPendantEnter("FROM_ENTER_PLAYLET", 1);
        FROM_ENTER_PLAYLET = fetchPendantEnter2;
        FetchPendantEnter[] fetchPendantEnterArr = {fetchPendantEnter, fetchPendantEnter2};
        $VALUES = fetchPendantEnterArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fetchPendantEnterArr);
    }

    public static FetchPendantEnter valueOf(String str) {
        return (FetchPendantEnter) Enum.valueOf(FetchPendantEnter.class, str);
    }

    public FetchPendantEnter(String str, int i) {
    }
}
