package com.ss.android.ugc.aweme.goldbooster.popup.activity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DismissReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DismissReason[] $VALUES;
    public static final DismissReason Callback;
    public static final DismissReason CloseAction;
    public static final DismissReason CountdownEnd;
    public static final DismissReason NoServerTime;
    public final int code;

    public static EnumEntries<DismissReason> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static DismissReason[] values() {
        return (DismissReason[]) $VALUES.clone();
    }

    static {
        DismissReason dismissReason = new DismissReason("CloseAction", 0, 0);
        CloseAction = dismissReason;
        DismissReason dismissReason2 = new DismissReason("NoServerTime", 1, 1);
        NoServerTime = dismissReason2;
        DismissReason dismissReason3 = new DismissReason("CountdownEnd", 2, 2);
        CountdownEnd = dismissReason3;
        DismissReason dismissReason4 = new DismissReason("Callback", 3, 3);
        Callback = dismissReason4;
        DismissReason[] dismissReasonArr = {dismissReason, dismissReason2, dismissReason3, dismissReason4};
        $VALUES = dismissReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dismissReasonArr);
    }

    public static DismissReason valueOf(String str) {
        return (DismissReason) Enum.valueOf(DismissReason.class, str);
    }

    public DismissReason(String str, int i, int i2) {
        this.code = i2;
    }
}
