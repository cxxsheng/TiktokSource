package com.ss.android.ugc.aweme.juggle.ability.pile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PileActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PileActionType[] $VALUES;
    public static final PileActionType CONFLICT_TYPE_VIDEO_SCALE;
    public static final PileActionType DEFAULT_TYPE;

    public static EnumEntries<PileActionType> getEntries() {
        return $ENTRIES;
    }

    public static PileActionType[] values() {
        return (PileActionType[]) $VALUES.clone();
    }

    static {
        PileActionType pileActionType = new PileActionType("DEFAULT_TYPE", 0);
        DEFAULT_TYPE = pileActionType;
        PileActionType pileActionType2 = new PileActionType("CONFLICT_TYPE_VIDEO_SCALE", 1);
        CONFLICT_TYPE_VIDEO_SCALE = pileActionType2;
        PileActionType[] pileActionTypeArr = {pileActionType, pileActionType2};
        $VALUES = pileActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pileActionTypeArr);
    }

    public static PileActionType valueOf(String str) {
        return (PileActionType) Enum.valueOf(PileActionType.class, str);
    }

    public PileActionType(String str, int i) {
    }
}
