package com.ss.android.ugc.aweme.account.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AccountEventCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AccountEventCode[] $VALUES;
    public static final AccountEventCode GENERAL_NOTIFY_DISSMISS_AUTH_DIALOG;
    public static final AccountEventCode GENERAL_NOTIFY_FIND_ACCOUNT_BACK;
    public static final AccountEventCode GENERAL_NOTIFY_FINISH_QA_VERIFY;
    public static final AccountEventCode GENERAL_NOTIFY_FINISH_VERIFICATION;
    public static final AccountEventCode GENERAL_NOTIFY_RESET_PASSWORD;
    public final int code;

    public static EnumEntries<AccountEventCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static AccountEventCode[] values() {
        return (AccountEventCode[]) $VALUES.clone();
    }

    static {
        AccountEventCode accountEventCode = new AccountEventCode("GENERAL_NOTIFY_DISSMISS_AUTH_DIALOG", 0, 1);
        GENERAL_NOTIFY_DISSMISS_AUTH_DIALOG = accountEventCode;
        AccountEventCode accountEventCode2 = new AccountEventCode("GENERAL_NOTIFY_RESET_PASSWORD", 1, 2);
        GENERAL_NOTIFY_RESET_PASSWORD = accountEventCode2;
        AccountEventCode accountEventCode3 = new AccountEventCode("GENERAL_NOTIFY_FIND_ACCOUNT_BACK", 2, 4);
        GENERAL_NOTIFY_FIND_ACCOUNT_BACK = accountEventCode3;
        AccountEventCode accountEventCode4 = new AccountEventCode("GENERAL_NOTIFY_FINISH_VERIFICATION", 3, 8);
        GENERAL_NOTIFY_FINISH_VERIFICATION = accountEventCode4;
        AccountEventCode accountEventCode5 = new AccountEventCode("GENERAL_NOTIFY_FINISH_QA_VERIFY", 4, 16);
        GENERAL_NOTIFY_FINISH_QA_VERIFY = accountEventCode5;
        AccountEventCode[] accountEventCodeArr = {accountEventCode, accountEventCode2, accountEventCode3, accountEventCode4, accountEventCode5};
        $VALUES = accountEventCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(accountEventCodeArr);
    }

    public static AccountEventCode valueOf(String str) {
        return (AccountEventCode) Enum.valueOf(AccountEventCode.class, str);
    }

    public AccountEventCode(String str, int i, int i2) {
        this.code = i2;
    }
}
