package com.ss.android.ugc.aweme.profile.panda.titlebar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class MoleFloor {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MoleFloor[] $VALUES;
    public static final MoleFloor FIRST_FLOOR;
    public static final MoleFloor SECOND_FLOOR;
    public static final MoleFloor STABLE_FLOOR;

    public static EnumEntries<MoleFloor> getEntries() {
        return $ENTRIES;
    }

    public static MoleFloor[] values() {
        return (MoleFloor[]) $VALUES.clone();
    }

    static {
        MoleFloor moleFloor = new MoleFloor("STABLE_FLOOR", 0);
        STABLE_FLOOR = moleFloor;
        MoleFloor moleFloor2 = new MoleFloor("FIRST_FLOOR", 1);
        FIRST_FLOOR = moleFloor2;
        MoleFloor moleFloor3 = new MoleFloor("SECOND_FLOOR", 2);
        SECOND_FLOOR = moleFloor3;
        MoleFloor[] moleFloorArr = {moleFloor, moleFloor2, moleFloor3};
        $VALUES = moleFloorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(moleFloorArr);
    }

    public static MoleFloor valueOf(String str) {
        return (MoleFloor) Enum.valueOf(MoleFloor.class, str);
    }

    public MoleFloor(String str, int i) {
    }
}
