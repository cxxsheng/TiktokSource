package com.ss.android.ugc.campaign.coin.sidebar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EnterFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterFrom[] $VALUES;
    public static final EnterFrom APPRENTICE;
    public static final EnterFrom MASTER;

    public static EnumEntries<EnterFrom> getEntries() {
        return $ENTRIES;
    }

    public static EnterFrom[] values() {
        return (EnterFrom[]) $VALUES.clone();
    }

    static {
        EnterFrom enterFrom = new EnterFrom("APPRENTICE", 0);
        APPRENTICE = enterFrom;
        EnterFrom enterFrom2 = new EnterFrom("MASTER", 1);
        MASTER = enterFrom2;
        EnterFrom[] enterFromArr = {enterFrom, enterFrom2};
        $VALUES = enterFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterFromArr);
    }

    public static EnterFrom valueOf(String str) {
        return (EnterFrom) Enum.valueOf(EnterFrom.class, str);
    }

    public EnterFrom(String str, int i) {
    }
}
