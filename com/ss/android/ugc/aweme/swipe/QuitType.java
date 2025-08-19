package com.ss.android.ugc.aweme.swipe;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class QuitType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QuitType[] $VALUES;
    public static final QuitType CLICK;
    public static final QuitType SWIPE;
    public static final QuitType SYSTEM_BACK;

    public static EnumEntries<QuitType> getEntries() {
        return $ENTRIES;
    }

    public static QuitType[] values() {
        return (QuitType[]) $VALUES.clone();
    }

    static {
        QuitType quitType = new QuitType("SWIPE", 0);
        SWIPE = quitType;
        QuitType quitType2 = new QuitType("CLICK", 1);
        CLICK = quitType2;
        QuitType quitType3 = new QuitType("SYSTEM_BACK", 2);
        SYSTEM_BACK = quitType3;
        QuitType[] quitTypeArr = {quitType, quitType2, quitType3};
        $VALUES = quitTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(quitTypeArr);
    }

    public static QuitType valueOf(String str) {
        return (QuitType) Enum.valueOf(QuitType.class, str);
    }

    public QuitType(String str, int i) {
    }
}
