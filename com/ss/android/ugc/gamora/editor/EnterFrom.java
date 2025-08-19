package com.ss.android.ugc.gamora.editor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class EnterFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterFrom[] $VALUES;
    public static final EnterFrom FROM_IM;
    public static final EnterFrom FROM_OTHER_PLATFORM;
    public static final EnterFrom FROM_RECORD;
    public static final EnterFrom FROM_SYS_SHARE;

    public static EnumEntries<EnterFrom> getEntries() {
        return $ENTRIES;
    }

    public static EnterFrom[] values() {
        return (EnterFrom[]) $VALUES.clone();
    }

    static {
        EnterFrom enterFrom = new EnterFrom("FROM_SYS_SHARE", 0);
        FROM_SYS_SHARE = enterFrom;
        EnterFrom enterFrom2 = new EnterFrom("FROM_OTHER_PLATFORM", 1);
        FROM_OTHER_PLATFORM = enterFrom2;
        EnterFrom enterFrom3 = new EnterFrom("FROM_IM", 2);
        FROM_IM = enterFrom3;
        EnterFrom enterFrom4 = new EnterFrom("FROM_RECORD", 3);
        FROM_RECORD = enterFrom4;
        EnterFrom[] enterFromArr = {enterFrom, enterFrom2, enterFrom3, enterFrom4};
        $VALUES = enterFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterFromArr);
    }

    public static EnterFrom valueOf(String str) {
        return (EnterFrom) Enum.valueOf(EnterFrom.class, str);
    }

    public EnterFrom(String str, int i) {
    }
}
