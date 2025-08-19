package com.ss.android.ugc.aweme.ml.video.channel.component;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LoginRefreshMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoginRefreshMode[] $VALUES;
    public static final LoginRefreshMode MODE_COMPARE_UID;
    public static final LoginRefreshMode MODE_NOT_REFRESH;
    public static final LoginRefreshMode MODE_REFRESH;
    public final int value;

    public static EnumEntries<LoginRefreshMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LoginRefreshMode[] values() {
        return (LoginRefreshMode[]) $VALUES.clone();
    }

    static {
        LoginRefreshMode loginRefreshMode = new LoginRefreshMode("MODE_REFRESH", 0, 0);
        MODE_REFRESH = loginRefreshMode;
        LoginRefreshMode loginRefreshMode2 = new LoginRefreshMode("MODE_COMPARE_UID", 1, 1);
        MODE_COMPARE_UID = loginRefreshMode2;
        LoginRefreshMode loginRefreshMode3 = new LoginRefreshMode("MODE_NOT_REFRESH", 2, 2);
        MODE_NOT_REFRESH = loginRefreshMode3;
        LoginRefreshMode[] loginRefreshModeArr = {loginRefreshMode, loginRefreshMode2, loginRefreshMode3};
        $VALUES = loginRefreshModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loginRefreshModeArr);
    }

    public static LoginRefreshMode valueOf(String str) {
        return (LoginRefreshMode) Enum.valueOf(LoginRefreshMode.class, str);
    }

    public LoginRefreshMode(String str, int i, int i2) {
        this.value = i2;
    }
}
