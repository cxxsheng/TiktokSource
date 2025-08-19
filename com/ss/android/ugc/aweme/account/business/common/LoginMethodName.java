package com.ss.android.ugc.aweme.account.business.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LoginMethodName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoginMethodName[] $VALUES;
    public static final LoginMethodName DEFAULT = new LoginMethodName("DEFAULT", 0);
    public static final LoginMethodName PHONE_NUMBER_PASS = new LoginMethodName("PHONE_NUMBER_PASS", 1);
    public static final LoginMethodName PHONE_ONE_KEY = new LoginMethodName("PHONE_ONE_KEY", 2);
    public static final LoginMethodName PHONE_SMS = new LoginMethodName("PHONE_SMS", 3);
    public static final LoginMethodName THIRD_PARTY = new LoginMethodName("THIRD_PARTY", 4);
    public static final LoginMethodName LARK_LOGIN = new LoginMethodName("LARK_LOGIN", 5);
    public static final LoginMethodName PHONE_ONE_KEY_DIALOG = new LoginMethodName("PHONE_ONE_KEY_DIALOG", 6);
    public static final LoginMethodName TRUSTED_ENV_DIALOG = new LoginMethodName("TRUSTED_ENV_DIALOG", 7);
    public static final LoginMethodName DOUYIN_OPEN_LOGIN_DIALOG = new LoginMethodName("DOUYIN_OPEN_LOGIN_DIALOG", 8);
    public static final LoginMethodName EMAIL_PASSWORD = new LoginMethodName("EMAIL_PASSWORD", 9);
    public static final LoginMethodName QR_SMS_DIALOG = new LoginMethodName("QR_SMS_DIALOG", 10);
    public static final LoginMethodName CREATE_SUB_ACCOUNT = new LoginMethodName("CREATE_SUB_ACCOUNT", 11);
    public static final LoginMethodName THIRD_PARTY_LOGIN = new LoginMethodName("THIRD_PARTY_LOGIN", 12);
    public static final LoginMethodName SWITCH_ACCOUNT = new LoginMethodName("SWITCH_ACCOUNT", 13);
    public static final LoginMethodName INTEGRATED_LOGIN = new LoginMethodName("INTEGRATED_LOGIN", 14);
    public static final LoginMethodName EMAIL_SMS = new LoginMethodName("EMAIL_SMS", 15);

    public static final /* synthetic */ LoginMethodName[] $values() {
        return new LoginMethodName[]{DEFAULT, PHONE_NUMBER_PASS, PHONE_ONE_KEY, PHONE_SMS, THIRD_PARTY, LARK_LOGIN, PHONE_ONE_KEY_DIALOG, TRUSTED_ENV_DIALOG, DOUYIN_OPEN_LOGIN_DIALOG, EMAIL_PASSWORD, QR_SMS_DIALOG, CREATE_SUB_ACCOUNT, THIRD_PARTY_LOGIN, SWITCH_ACCOUNT, INTEGRATED_LOGIN, EMAIL_SMS};
    }

    public static EnumEntries<LoginMethodName> getEntries() {
        return $ENTRIES;
    }

    public static LoginMethodName[] values() {
        return (LoginMethodName[]) $VALUES.clone();
    }

    static {
        LoginMethodName[] loginMethodNameArr$values = $values();
        $VALUES = loginMethodNameArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(loginMethodNameArr$values);
    }

    public static LoginMethodName valueOf(String str) {
        return (LoginMethodName) Enum.valueOf(LoginMethodName.class, str);
    }

    public LoginMethodName(String str, int i) {
    }
}
