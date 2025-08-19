package com.ss.android.ugc.awemepushapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class UserQuitReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserQuitReason[] $VALUES;
    public static final UserQuitReason BACK;
    public static final UserQuitReason HOME;

    public static EnumEntries<UserQuitReason> getEntries() {
        return $ENTRIES;
    }

    public static UserQuitReason[] values() {
        return (UserQuitReason[]) $VALUES.clone();
    }

    static {
        UserQuitReason userQuitReason = new UserQuitReason("BACK", 0);
        BACK = userQuitReason;
        UserQuitReason userQuitReason2 = new UserQuitReason("HOME", 1);
        HOME = userQuitReason2;
        UserQuitReason[] userQuitReasonArr = {userQuitReason, userQuitReason2};
        $VALUES = userQuitReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userQuitReasonArr);
    }

    public static UserQuitReason valueOf(String str) {
        return (UserQuitReason) Enum.valueOf(UserQuitReason.class, str);
    }

    public UserQuitReason(String str, int i) {
    }
}
