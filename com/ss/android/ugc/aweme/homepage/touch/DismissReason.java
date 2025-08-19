package com.ss.android.ugc.aweme.homepage.touch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class DismissReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DismissReason[] $VALUES;
    public static final DismissReason Timeout;
    public static final DismissReason UserAction;
    public static final DismissReason UserClicked;

    public static EnumEntries<DismissReason> getEntries() {
        return $ENTRIES;
    }

    public static DismissReason[] values() {
        return (DismissReason[]) $VALUES.clone();
    }

    static {
        DismissReason dismissReason = new DismissReason("UserClicked", 0);
        UserClicked = dismissReason;
        DismissReason dismissReason2 = new DismissReason("UserAction", 1);
        UserAction = dismissReason2;
        DismissReason dismissReason3 = new DismissReason("Timeout", 2);
        Timeout = dismissReason3;
        DismissReason[] dismissReasonArr = {dismissReason, dismissReason2, dismissReason3};
        $VALUES = dismissReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dismissReasonArr);
    }

    public static DismissReason valueOf(String str) {
        return (DismissReason) Enum.valueOf(DismissReason.class, str);
    }

    public DismissReason(String str, int i) {
    }
}
