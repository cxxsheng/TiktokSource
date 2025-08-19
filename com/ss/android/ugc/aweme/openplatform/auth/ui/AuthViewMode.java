package com.ss.android.ugc.aweme.openplatform.auth.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class AuthViewMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AuthViewMode[] $VALUES;
    public static final AuthViewMode MODE_NEW_A;
    public static final AuthViewMode MODE_NEW_A_HALF;
    public static final AuthViewMode MODE_NEW_B;
    public static final AuthViewMode MODE_NEW_B_HALF;
    public static final AuthViewMode MODE_ORIGIN;
    public static final AuthViewMode MODE_ORIGIN_HALF;

    public static EnumEntries<AuthViewMode> getEntries() {
        return $ENTRIES;
    }

    public static AuthViewMode[] values() {
        return (AuthViewMode[]) $VALUES.clone();
    }

    static {
        AuthViewMode authViewMode = new AuthViewMode("MODE_ORIGIN", 0);
        MODE_ORIGIN = authViewMode;
        AuthViewMode authViewMode2 = new AuthViewMode("MODE_ORIGIN_HALF", 1);
        MODE_ORIGIN_HALF = authViewMode2;
        AuthViewMode authViewMode3 = new AuthViewMode("MODE_NEW_A", 2);
        MODE_NEW_A = authViewMode3;
        AuthViewMode authViewMode4 = new AuthViewMode("MODE_NEW_B", 3);
        MODE_NEW_B = authViewMode4;
        AuthViewMode authViewMode5 = new AuthViewMode("MODE_NEW_A_HALF", 4);
        MODE_NEW_A_HALF = authViewMode5;
        AuthViewMode authViewMode6 = new AuthViewMode("MODE_NEW_B_HALF", 5);
        MODE_NEW_B_HALF = authViewMode6;
        AuthViewMode[] authViewModeArr = {authViewMode, authViewMode2, authViewMode3, authViewMode4, authViewMode5, authViewMode6};
        $VALUES = authViewModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(authViewModeArr);
    }

    public static AuthViewMode valueOf(String str) {
        return (AuthViewMode) Enum.valueOf(AuthViewMode.class, str);
    }

    public AuthViewMode(String str, int i) {
    }
}
