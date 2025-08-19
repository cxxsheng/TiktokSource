package com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DislikeActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DislikeActionType[] $VALUES;
    public static final DislikeActionType CANCEL_DISLIKE;
    public static final DislikeActionType DISLIKE;
    public final int value;

    public static EnumEntries<DislikeActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DislikeActionType[] values() {
        return (DislikeActionType[]) $VALUES.clone();
    }

    static {
        DislikeActionType dislikeActionType = new DislikeActionType("DISLIKE", 0, 0);
        DISLIKE = dislikeActionType;
        DislikeActionType dislikeActionType2 = new DislikeActionType("CANCEL_DISLIKE", 1, 1);
        CANCEL_DISLIKE = dislikeActionType2;
        DislikeActionType[] dislikeActionTypeArr = {dislikeActionType, dislikeActionType2};
        $VALUES = dislikeActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dislikeActionTypeArr);
    }

    public static DislikeActionType valueOf(String str) {
        return (DislikeActionType) Enum.valueOf(DislikeActionType.class, str);
    }

    public DislikeActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
