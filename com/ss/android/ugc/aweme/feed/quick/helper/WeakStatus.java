package com.ss.android.ugc.aweme.feed.quick.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class WeakStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WeakStatus[] $VALUES;
    public static final WeakStatus AUTO_AND_FORCE_WEAK;
    public static final WeakStatus AUTO_WEAK;
    public static final WeakStatus FORCE_WEAK;
    public static final WeakStatus NORMAL;

    public static EnumEntries<WeakStatus> getEntries() {
        return $ENTRIES;
    }

    public static WeakStatus[] values() {
        return (WeakStatus[]) $VALUES.clone();
    }

    static {
        WeakStatus weakStatus = new WeakStatus("AUTO_WEAK", 0);
        AUTO_WEAK = weakStatus;
        WeakStatus weakStatus2 = new WeakStatus("FORCE_WEAK", 1);
        FORCE_WEAK = weakStatus2;
        WeakStatus weakStatus3 = new WeakStatus("AUTO_AND_FORCE_WEAK", 2);
        AUTO_AND_FORCE_WEAK = weakStatus3;
        WeakStatus weakStatus4 = new WeakStatus("NORMAL", 3);
        NORMAL = weakStatus4;
        WeakStatus[] weakStatusArr = {weakStatus, weakStatus2, weakStatus3, weakStatus4};
        $VALUES = weakStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(weakStatusArr);
    }

    public static WeakStatus valueOf(String str) {
        return (WeakStatus) Enum.valueOf(WeakStatus.class, str);
    }

    public WeakStatus(String str, int i) {
    }
}
