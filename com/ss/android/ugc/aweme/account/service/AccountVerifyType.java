package com.ss.android.ugc.aweme.account.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class AccountVerifyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AccountVerifyType[] $VALUES;
    public static final AccountVerifyType BLUE_V;
    public static final AccountVerifyType YELLOW_V;

    public static EnumEntries<AccountVerifyType> getEntries() {
        return $ENTRIES;
    }

    public static AccountVerifyType[] values() {
        return (AccountVerifyType[]) $VALUES.clone();
    }

    static {
        AccountVerifyType accountVerifyType = new AccountVerifyType("YELLOW_V", 0);
        YELLOW_V = accountVerifyType;
        AccountVerifyType accountVerifyType2 = new AccountVerifyType("BLUE_V", 1);
        BLUE_V = accountVerifyType2;
        AccountVerifyType[] accountVerifyTypeArr = {accountVerifyType, accountVerifyType2};
        $VALUES = accountVerifyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(accountVerifyTypeArr);
    }

    public static AccountVerifyType valueOf(String str) {
        return (AccountVerifyType) Enum.valueOf(AccountVerifyType.class, str);
    }

    public AccountVerifyType(String str, int i) {
    }
}
