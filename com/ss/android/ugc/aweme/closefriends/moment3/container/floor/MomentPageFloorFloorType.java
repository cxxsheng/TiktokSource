package com.ss.android.ugc.aweme.closefriends.moment3.container.floor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class MomentPageFloorFloorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentPageFloorFloorType[] $VALUES;
    public static final MomentPageFloorFloorType AGGREGATION;
    public static final MomentPageFloorFloorType CAMERA;
    public static final MomentPageFloorFloorType FEED;

    public static EnumEntries<MomentPageFloorFloorType> getEntries() {
        return $ENTRIES;
    }

    public static MomentPageFloorFloorType[] values() {
        return (MomentPageFloorFloorType[]) $VALUES.clone();
    }

    static {
        MomentPageFloorFloorType momentPageFloorFloorType = new MomentPageFloorFloorType("CAMERA", 0);
        CAMERA = momentPageFloorFloorType;
        MomentPageFloorFloorType momentPageFloorFloorType2 = new MomentPageFloorFloorType("FEED", 1);
        FEED = momentPageFloorFloorType2;
        MomentPageFloorFloorType momentPageFloorFloorType3 = new MomentPageFloorFloorType("AGGREGATION", 2);
        AGGREGATION = momentPageFloorFloorType3;
        MomentPageFloorFloorType[] momentPageFloorFloorTypeArr = {momentPageFloorFloorType, momentPageFloorFloorType2, momentPageFloorFloorType3};
        $VALUES = momentPageFloorFloorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(momentPageFloorFloorTypeArr);
    }

    public static MomentPageFloorFloorType valueOf(String str) {
        return (MomentPageFloorFloorType) Enum.valueOf(MomentPageFloorFloorType.class, str);
    }

    public MomentPageFloorFloorType(String str, int i) {
    }
}
