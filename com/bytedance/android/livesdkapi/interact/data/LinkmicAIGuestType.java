package com.bytedance.android.livesdkapi.interact.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class LinkmicAIGuestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkmicAIGuestType[] $VALUES;
    public static final LinkmicAIGuestType None;
    public static final LinkmicAIGuestType Normal;

    public static EnumEntries<LinkmicAIGuestType> getEntries() {
        return $ENTRIES;
    }

    public static LinkmicAIGuestType[] values() {
        return (LinkmicAIGuestType[]) $VALUES.clone();
    }

    static {
        LinkmicAIGuestType linkmicAIGuestType = new LinkmicAIGuestType("None", 0);
        None = linkmicAIGuestType;
        LinkmicAIGuestType linkmicAIGuestType2 = new LinkmicAIGuestType("Normal", 1);
        Normal = linkmicAIGuestType2;
        LinkmicAIGuestType[] linkmicAIGuestTypeArr = {linkmicAIGuestType, linkmicAIGuestType2};
        $VALUES = linkmicAIGuestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkmicAIGuestTypeArr);
    }

    public static LinkmicAIGuestType valueOf(String str) {
        return (LinkmicAIGuestType) Enum.valueOf(LinkmicAIGuestType.class, str);
    }

    public LinkmicAIGuestType(String str, int i) {
    }
}
