package com.ss.android.ugc.aweme.following.reminder.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class UpdateSettingDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateSettingDataType[] $VALUES;
    public static final UpdateSettingDataType TITLE;
    public static final UpdateSettingDataType USER;
    public final int value;

    public static EnumEntries<UpdateSettingDataType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UpdateSettingDataType[] values() {
        return (UpdateSettingDataType[]) $VALUES.clone();
    }

    static {
        UpdateSettingDataType updateSettingDataType = new UpdateSettingDataType("TITLE", 0, 0);
        TITLE = updateSettingDataType;
        UpdateSettingDataType updateSettingDataType2 = new UpdateSettingDataType("USER", 1, 1);
        USER = updateSettingDataType2;
        UpdateSettingDataType[] updateSettingDataTypeArr = {updateSettingDataType, updateSettingDataType2};
        $VALUES = updateSettingDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateSettingDataTypeArr);
    }

    public static UpdateSettingDataType valueOf(String str) {
        return (UpdateSettingDataType) Enum.valueOf(UpdateSettingDataType.class, str);
    }

    public UpdateSettingDataType(String str, int i, int i2) {
        this.value = i2;
    }
}
