package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UpdateJoinGroupGiftType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateJoinGroupGiftType[] $VALUES;
    public static final UpdateJoinGroupGiftType Cancel;
    public static final UpdateJoinGroupGiftType Set;
    public final int value;

    public static EnumEntries<UpdateJoinGroupGiftType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UpdateJoinGroupGiftType[] values() {
        return (UpdateJoinGroupGiftType[]) $VALUES.clone();
    }

    static {
        UpdateJoinGroupGiftType updateJoinGroupGiftType = new UpdateJoinGroupGiftType("Set", 0, 1);
        Set = updateJoinGroupGiftType;
        UpdateJoinGroupGiftType updateJoinGroupGiftType2 = new UpdateJoinGroupGiftType("Cancel", 1, 2);
        Cancel = updateJoinGroupGiftType2;
        UpdateJoinGroupGiftType[] updateJoinGroupGiftTypeArr = {updateJoinGroupGiftType, updateJoinGroupGiftType2};
        $VALUES = updateJoinGroupGiftTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateJoinGroupGiftTypeArr);
    }

    public static UpdateJoinGroupGiftType valueOf(String str) {
        return (UpdateJoinGroupGiftType) Enum.valueOf(UpdateJoinGroupGiftType.class, str);
    }

    public UpdateJoinGroupGiftType(String str, int i, int i2) {
        this.value = i2;
    }
}
