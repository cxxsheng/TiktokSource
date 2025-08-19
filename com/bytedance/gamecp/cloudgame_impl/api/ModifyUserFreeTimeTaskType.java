package com.bytedance.gamecp.cloudgame_impl.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ModifyUserFreeTimeTaskType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ModifyUserFreeTimeTaskType[] $VALUES;
    public static final ModifyUserFreeTimeTaskType NEW_USER;
    public static final ModifyUserFreeTimeTaskType OLD_USER;
    public static final ModifyUserFreeTimeTaskType PLAY_AD;
    public static final ModifyUserFreeTimeTaskType TEST;
    public final int value;

    public static EnumEntries<ModifyUserFreeTimeTaskType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ModifyUserFreeTimeTaskType[] values() {
        return (ModifyUserFreeTimeTaskType[]) $VALUES.clone();
    }

    static {
        ModifyUserFreeTimeTaskType modifyUserFreeTimeTaskType = new ModifyUserFreeTimeTaskType("TEST", 0, 0);
        TEST = modifyUserFreeTimeTaskType;
        ModifyUserFreeTimeTaskType modifyUserFreeTimeTaskType2 = new ModifyUserFreeTimeTaskType("NEW_USER", 1, 1);
        NEW_USER = modifyUserFreeTimeTaskType2;
        ModifyUserFreeTimeTaskType modifyUserFreeTimeTaskType3 = new ModifyUserFreeTimeTaskType("OLD_USER", 2, 2);
        OLD_USER = modifyUserFreeTimeTaskType3;
        ModifyUserFreeTimeTaskType modifyUserFreeTimeTaskType4 = new ModifyUserFreeTimeTaskType("PLAY_AD", 3, 3);
        PLAY_AD = modifyUserFreeTimeTaskType4;
        ModifyUserFreeTimeTaskType[] modifyUserFreeTimeTaskTypeArr = {modifyUserFreeTimeTaskType, modifyUserFreeTimeTaskType2, modifyUserFreeTimeTaskType3, modifyUserFreeTimeTaskType4};
        $VALUES = modifyUserFreeTimeTaskTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(modifyUserFreeTimeTaskTypeArr);
    }

    public static ModifyUserFreeTimeTaskType valueOf(String str) {
        return (ModifyUserFreeTimeTaskType) Enum.valueOf(ModifyUserFreeTimeTaskType.class, str);
    }

    public ModifyUserFreeTimeTaskType(String str, int i, int i2) {
        this.value = i2;
    }
}
