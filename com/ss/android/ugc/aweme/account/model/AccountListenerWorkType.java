package com.ss.android.ugc.aweme.account.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AccountListenerWorkType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AccountListenerWorkType[] $VALUES;
    public static final AccountListenerWorkType AFTER_LOGIN_WORKER_THREAD;
    public static final AccountListenerWorkType DURING_LOGIN_MAIN_THREAD;
    public final int value;

    public static EnumEntries<AccountListenerWorkType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AccountListenerWorkType[] values() {
        return (AccountListenerWorkType[]) $VALUES.clone();
    }

    static {
        AccountListenerWorkType accountListenerWorkType = new AccountListenerWorkType("DURING_LOGIN_MAIN_THREAD", 0, 1);
        DURING_LOGIN_MAIN_THREAD = accountListenerWorkType;
        AccountListenerWorkType accountListenerWorkType2 = new AccountListenerWorkType("AFTER_LOGIN_WORKER_THREAD", 1, 2);
        AFTER_LOGIN_WORKER_THREAD = accountListenerWorkType2;
        AccountListenerWorkType[] accountListenerWorkTypeArr = {accountListenerWorkType, accountListenerWorkType2};
        $VALUES = accountListenerWorkTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(accountListenerWorkTypeArr);
    }

    public static AccountListenerWorkType valueOf(String str) {
        return (AccountListenerWorkType) Enum.valueOf(AccountListenerWorkType.class, str);
    }

    public AccountListenerWorkType(String str, int i, int i2) {
        this.value = i2;
    }
}
