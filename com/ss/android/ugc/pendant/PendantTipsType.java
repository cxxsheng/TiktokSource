package com.ss.android.ugc.pendant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PendantTipsType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PendantTipsType[] $VALUES;
    public static final PendantTipsType DEFAULT;
    public static final PendantTipsType PERMANENT;
    public static final PendantTipsType TOP_VIEW;

    public static EnumEntries<PendantTipsType> getEntries() {
        return $ENTRIES;
    }

    public static PendantTipsType[] values() {
        return (PendantTipsType[]) $VALUES.clone();
    }

    static {
        PendantTipsType pendantTipsType = new PendantTipsType("TOP_VIEW", 0);
        TOP_VIEW = pendantTipsType;
        PendantTipsType pendantTipsType2 = new PendantTipsType("DEFAULT", 1);
        DEFAULT = pendantTipsType2;
        PendantTipsType pendantTipsType3 = new PendantTipsType("PERMANENT", 2);
        PERMANENT = pendantTipsType3;
        PendantTipsType[] pendantTipsTypeArr = {pendantTipsType, pendantTipsType2, pendantTipsType3};
        $VALUES = pendantTipsTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pendantTipsTypeArr);
    }

    public static PendantTipsType valueOf(String str) {
        return (PendantTipsType) Enum.valueOf(PendantTipsType.class, str);
    }

    public PendantTipsType(String str, int i) {
    }
}
