package com.ss.android.ugc.aweme.tools.infini.core.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class PermanentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermanentType[] $VALUES;
    public static final PermanentType DISABLE;
    public static final PermanentType ENABLE;

    public static EnumEntries<PermanentType> getEntries() {
        return $ENTRIES;
    }

    public static PermanentType[] values() {
        return (PermanentType[]) $VALUES.clone();
    }

    static {
        PermanentType permanentType = new PermanentType("ENABLE", 0);
        ENABLE = permanentType;
        PermanentType permanentType2 = new PermanentType("DISABLE", 1);
        DISABLE = permanentType2;
        PermanentType[] permanentTypeArr = {permanentType, permanentType2};
        $VALUES = permanentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permanentTypeArr);
    }

    public static PermanentType valueOf(String str) {
        return (PermanentType) Enum.valueOf(PermanentType.class, str);
    }

    public PermanentType(String str, int i) {
    }
}
