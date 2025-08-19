package com.ss.android.ugc.aweme.account.model;

import X.C0VH8;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LoginPageInteractionTiming {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoginPageInteractionTiming[] $VALUES;
    public static final C0VH8 Companion;
    public static final LoginPageInteractionTiming FIRST;
    public static final LoginPageInteractionTiming OTHER;
    public final String value;

    public static EnumEntries<LoginPageInteractionTiming> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LoginPageInteractionTiming[] values() {
        return (LoginPageInteractionTiming[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0VH8] */
    static {
        LoginPageInteractionTiming loginPageInteractionTiming = new LoginPageInteractionTiming("FIRST", 0, "first");
        FIRST = loginPageInteractionTiming;
        LoginPageInteractionTiming loginPageInteractionTiming2 = new LoginPageInteractionTiming("OTHER", 1, "other");
        OTHER = loginPageInteractionTiming2;
        LoginPageInteractionTiming[] loginPageInteractionTimingArr = {loginPageInteractionTiming, loginPageInteractionTiming2};
        $VALUES = loginPageInteractionTimingArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loginPageInteractionTimingArr);
        Companion = new Object() { // from class: X.0VH8
        };
    }

    public static LoginPageInteractionTiming valueOf(String str) {
        return (LoginPageInteractionTiming) Enum.valueOf(LoginPageInteractionTiming.class, str);
    }

    public LoginPageInteractionTiming(String str, int i, String str2) {
        this.value = str2;
    }
}
