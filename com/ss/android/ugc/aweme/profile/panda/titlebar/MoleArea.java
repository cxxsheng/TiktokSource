package com.ss.android.ugc.aweme.profile.panda.titlebar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MoleArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MoleArea[] $VALUES;
    public static final MoleArea LEFT;
    public static final MoleArea MIDDLE;
    public static final MoleArea RIGHT;

    public static EnumEntries<MoleArea> getEntries() {
        return $ENTRIES;
    }

    public static MoleArea[] values() {
        return (MoleArea[]) $VALUES.clone();
    }

    static {
        MoleArea moleArea = new MoleArea("LEFT", 0);
        LEFT = moleArea;
        MoleArea moleArea2 = new MoleArea("MIDDLE", 1);
        MIDDLE = moleArea2;
        MoleArea moleArea3 = new MoleArea("RIGHT", 2);
        RIGHT = moleArea3;
        MoleArea[] moleAreaArr = {moleArea, moleArea2, moleArea3};
        $VALUES = moleAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(moleAreaArr);
    }

    public static MoleArea valueOf(String str) {
        return (MoleArea) Enum.valueOf(MoleArea.class, str);
    }

    public MoleArea(String str, int i) {
    }
}
