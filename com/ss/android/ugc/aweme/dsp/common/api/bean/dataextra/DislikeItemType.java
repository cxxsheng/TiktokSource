package com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class DislikeItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DislikeItemType[] $VALUES;
    public static final DislikeItemType MV;
    public static final DislikeItemType PLAYLIST;
    public static final DislikeItemType TRACK;
    public static final DislikeItemType UGC_CLIP;
    public static final DislikeItemType UGC_VIDEO;
    public final int value;

    public static EnumEntries<DislikeItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DislikeItemType[] values() {
        return (DislikeItemType[]) $VALUES.clone();
    }

    static {
        DislikeItemType dislikeItemType = new DislikeItemType("TRACK", 0, 1);
        TRACK = dislikeItemType;
        DislikeItemType dislikeItemType2 = new DislikeItemType("UGC_VIDEO", 1, 2);
        UGC_VIDEO = dislikeItemType2;
        DislikeItemType dislikeItemType3 = new DislikeItemType("MV", 2, 3);
        MV = dislikeItemType3;
        DislikeItemType dislikeItemType4 = new DislikeItemType("UGC_CLIP", 3, 4);
        UGC_CLIP = dislikeItemType4;
        DislikeItemType dislikeItemType5 = new DislikeItemType("PLAYLIST", 4, 5);
        PLAYLIST = dislikeItemType5;
        DislikeItemType[] dislikeItemTypeArr = {dislikeItemType, dislikeItemType2, dislikeItemType3, dislikeItemType4, dislikeItemType5};
        $VALUES = dislikeItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dislikeItemTypeArr);
    }

    public static DislikeItemType valueOf(String str) {
        return (DislikeItemType) Enum.valueOf(DislikeItemType.class, str);
    }

    public DislikeItemType(String str, int i, int i2) {
        this.value = i2;
    }
}
