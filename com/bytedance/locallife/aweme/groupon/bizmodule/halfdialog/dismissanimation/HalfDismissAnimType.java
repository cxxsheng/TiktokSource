package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class HalfDismissAnimType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HalfDismissAnimType[] $VALUES;
    public static final HalfDismissAnimType NORMAL;
    public static final HalfDismissAnimType TO_ENTRANCE;
    public static final HalfDismissAnimType TO_ENTRANCE_WITH_MASK;

    public static EnumEntries<HalfDismissAnimType> getEntries() {
        return $ENTRIES;
    }

    public static HalfDismissAnimType[] values() {
        return (HalfDismissAnimType[]) $VALUES.clone();
    }

    static {
        HalfDismissAnimType halfDismissAnimType = new HalfDismissAnimType("NORMAL", 0);
        NORMAL = halfDismissAnimType;
        HalfDismissAnimType halfDismissAnimType2 = new HalfDismissAnimType("TO_ENTRANCE", 1);
        TO_ENTRANCE = halfDismissAnimType2;
        HalfDismissAnimType halfDismissAnimType3 = new HalfDismissAnimType("TO_ENTRANCE_WITH_MASK", 2);
        TO_ENTRANCE_WITH_MASK = halfDismissAnimType3;
        HalfDismissAnimType[] halfDismissAnimTypeArr = {halfDismissAnimType, halfDismissAnimType2, halfDismissAnimType3};
        $VALUES = halfDismissAnimTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(halfDismissAnimTypeArr);
    }

    public static HalfDismissAnimType valueOf(String str) {
        return (HalfDismissAnimType) Enum.valueOf(HalfDismissAnimType.class, str);
    }

    public HalfDismissAnimType(String str, int i) {
    }
}
