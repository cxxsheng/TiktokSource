package com.ss.android.ugc.aweme.friends.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class MateRelationBtn {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MateRelationBtn[] $VALUES;
    public static final MateRelationBtn DRGA;
    public static final MateRelationBtn FOLLOWER;
    public static final MateRelationBtn FOLLOWING;
    public static final MateRelationBtn FRIENDS;
    public static final MateRelationBtn MUTUAL;

    public static EnumEntries<MateRelationBtn> getEntries() {
        return $ENTRIES;
    }

    public static MateRelationBtn[] values() {
        return (MateRelationBtn[]) $VALUES.clone();
    }

    static {
        MateRelationBtn mateRelationBtn = new MateRelationBtn("DRGA", 0);
        DRGA = mateRelationBtn;
        MateRelationBtn mateRelationBtn2 = new MateRelationBtn("FOLLOWING", 1);
        FOLLOWING = mateRelationBtn2;
        MateRelationBtn mateRelationBtn3 = new MateRelationBtn("FOLLOWER", 2);
        FOLLOWER = mateRelationBtn3;
        MateRelationBtn mateRelationBtn4 = new MateRelationBtn("FRIENDS", 3);
        FRIENDS = mateRelationBtn4;
        MateRelationBtn mateRelationBtn5 = new MateRelationBtn("MUTUAL", 4);
        MUTUAL = mateRelationBtn5;
        MateRelationBtn[] mateRelationBtnArr = {mateRelationBtn, mateRelationBtn2, mateRelationBtn3, mateRelationBtn4, mateRelationBtn5};
        $VALUES = mateRelationBtnArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mateRelationBtnArr);
    }

    public static MateRelationBtn valueOf(String str) {
        return (MateRelationBtn) Enum.valueOf(MateRelationBtn.class, str);
    }

    public MateRelationBtn(String str, int i) {
    }
}
