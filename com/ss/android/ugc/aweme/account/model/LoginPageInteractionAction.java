package com.ss.android.ugc.aweme.account.model;

import X.C0VH7;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LoginPageInteractionAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoginPageInteractionAction[] $VALUES;
    public static final LoginPageInteractionAction CLICK_OUTSIDE;
    public static final LoginPageInteractionAction CLOSE;
    public static final C0VH7 Companion;
    public static final LoginPageInteractionAction NONE;
    public static final LoginPageInteractionAction ON_BACK_PRESSED;
    public final String value;

    public static EnumEntries<LoginPageInteractionAction> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LoginPageInteractionAction[] values() {
        return (LoginPageInteractionAction[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0VH7] */
    static {
        LoginPageInteractionAction loginPageInteractionAction = new LoginPageInteractionAction("CLOSE", 0, "close");
        CLOSE = loginPageInteractionAction;
        LoginPageInteractionAction loginPageInteractionAction2 = new LoginPageInteractionAction("ON_BACK_PRESSED", 1, "on_back_pressed");
        ON_BACK_PRESSED = loginPageInteractionAction2;
        LoginPageInteractionAction loginPageInteractionAction3 = new LoginPageInteractionAction("CLICK_OUTSIDE", 2, "click_outside");
        CLICK_OUTSIDE = loginPageInteractionAction3;
        LoginPageInteractionAction loginPageInteractionAction4 = new LoginPageInteractionAction("NONE", 3, "none");
        NONE = loginPageInteractionAction4;
        LoginPageInteractionAction[] loginPageInteractionActionArr = {loginPageInteractionAction, loginPageInteractionAction2, loginPageInteractionAction3, loginPageInteractionAction4};
        $VALUES = loginPageInteractionActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loginPageInteractionActionArr);
        Companion = new Object() { // from class: X.0VH7
        };
    }

    public static LoginPageInteractionAction valueOf(String str) {
        return (LoginPageInteractionAction) Enum.valueOf(LoginPageInteractionAction.class, str);
    }

    public LoginPageInteractionAction(String str, int i, String str2) {
        this.value = str2;
    }
}
