package com.bytedance.gamecp.cloudgame_impl.api;

import X.C12BV;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class LoginStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoginStatus[] $VALUES;
    public static final C12BV Companion;
    public static final LoginStatus LoginRestrictions;
    public static final LoginStatus NotLoggedIn;
    public static final LoginStatus NotRealName;
    public static final LoginStatus SuccessCloudGameLogin;
    public static final LoginStatus UNKNOWN;
    public final int status;

    public static EnumEntries<LoginStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static LoginStatus[] values() {
        return (LoginStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.12BV] */
    static {
        LoginStatus loginStatus = new LoginStatus("UNKNOWN", 0, 0);
        UNKNOWN = loginStatus;
        LoginStatus loginStatus2 = new LoginStatus("SuccessCloudGameLogin", 1, 1);
        SuccessCloudGameLogin = loginStatus2;
        LoginStatus loginStatus3 = new LoginStatus("NotLoggedIn", 2, 2);
        NotLoggedIn = loginStatus3;
        LoginStatus loginStatus4 = new LoginStatus("NotRealName", 3, 3);
        NotRealName = loginStatus4;
        LoginStatus loginStatus5 = new LoginStatus("LoginRestrictions", 4, 4);
        LoginRestrictions = loginStatus5;
        LoginStatus[] loginStatusArr = {loginStatus, loginStatus2, loginStatus3, loginStatus4, loginStatus5};
        $VALUES = loginStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loginStatusArr);
        Companion = new Object() { // from class: X.12BV
        };
    }

    public static LoginStatus valueOf(String str) {
        return (LoginStatus) Enum.valueOf(LoginStatus.class, str);
    }

    public LoginStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
