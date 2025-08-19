package com.ss.android.ugc.campaign.coin.sidebar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class EnterTo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterTo[] $VALUES;
    public static final EnterTo BLESSINGS;
    public static final EnterTo DAILY;

    public static EnumEntries<EnterTo> getEntries() {
        return $ENTRIES;
    }

    public static EnterTo[] values() {
        return (EnterTo[]) $VALUES.clone();
    }

    static {
        EnterTo enterTo = new EnterTo("DAILY", 0);
        DAILY = enterTo;
        EnterTo enterTo2 = new EnterTo("BLESSINGS", 1);
        BLESSINGS = enterTo2;
        EnterTo[] enterToArr = {enterTo, enterTo2};
        $VALUES = enterToArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterToArr);
    }

    public static EnterTo valueOf(String str) {
        return (EnterTo) Enum.valueOf(EnterTo.class, str);
    }

    public EnterTo(String str, int i) {
    }
}
