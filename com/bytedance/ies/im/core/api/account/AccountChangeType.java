package com.bytedance.ies.im.core.api.account;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class AccountChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AccountChangeType[] $VALUES;
    public static final AccountChangeType LOGIN;
    public static final AccountChangeType LOGOUT;
    public static final AccountChangeType SWITCH;
    public static final AccountChangeType UNKNOWN;
    public final int value;

    public static EnumEntries<AccountChangeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AccountChangeType[] values() {
        return (AccountChangeType[]) $VALUES.clone();
    }

    static {
        AccountChangeType accountChangeType = new AccountChangeType("UNKNOWN", 0, -1);
        UNKNOWN = accountChangeType;
        AccountChangeType accountChangeType2 = new AccountChangeType("LOGIN", 1, 0);
        LOGIN = accountChangeType2;
        AccountChangeType accountChangeType3 = new AccountChangeType("LOGOUT", 2, 1);
        LOGOUT = accountChangeType3;
        AccountChangeType accountChangeType4 = new AccountChangeType("SWITCH", 3, 2);
        SWITCH = accountChangeType4;
        AccountChangeType[] accountChangeTypeArr = {accountChangeType, accountChangeType2, accountChangeType3, accountChangeType4};
        $VALUES = accountChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(accountChangeTypeArr);
    }

    public static AccountChangeType valueOf(String str) {
        return (AccountChangeType) Enum.valueOf(AccountChangeType.class, str);
    }

    public AccountChangeType(String str, int i, int i2) {
        this.value = i2;
    }
}
