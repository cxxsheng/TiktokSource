package com.ss.android.ugc.aweme.fund.transfer.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class UserRoleEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserRoleEnum[] $VALUES;
    public static final UserRoleEnum CREATOR;
    public static final UserRoleEnum PAYER;
    public static final UserRoleEnum THIRD;
    public final long value;

    public static EnumEntries<UserRoleEnum> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static UserRoleEnum[] values() {
        return (UserRoleEnum[]) $VALUES.clone();
    }

    static {
        UserRoleEnum userRoleEnum = new UserRoleEnum("CREATOR", 0, 1L);
        CREATOR = userRoleEnum;
        UserRoleEnum userRoleEnum2 = new UserRoleEnum("PAYER", 1, 2L);
        PAYER = userRoleEnum2;
        UserRoleEnum userRoleEnum3 = new UserRoleEnum("THIRD", 2, 3L);
        THIRD = userRoleEnum3;
        UserRoleEnum[] userRoleEnumArr = {userRoleEnum, userRoleEnum2, userRoleEnum3};
        $VALUES = userRoleEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userRoleEnumArr);
    }

    public static UserRoleEnum valueOf(String str) {
        return (UserRoleEnum) Enum.valueOf(UserRoleEnum.class, str);
    }

    public UserRoleEnum(String str, int i, long j) {
        this.value = j;
    }
}
